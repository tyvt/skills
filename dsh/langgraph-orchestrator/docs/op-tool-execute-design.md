# op:"tool" 真实执行的安全设计（评估稿，未实现）

## 背景与结论
`op:"tool"` 当前只做一次文本补全（`api.run_tool → router.run_tool → _call_once`），
不执行任何命令。若要让它在需要时"真执行"，**必须复用 `op:"full"` 已存在的同一条
`generate_command → security_guard_fast → (escalate) security_guard → _run_pwsh` 审查+执行链**，
绝不能新增一条绕过 security_guard 的执行旁路。否则等于开了一个"跳过审查直接跑 pwsh"的后门。

## 复用点（现有代码，不重写）
- 生成命令：`graph.py:590` `router.run_tool("pwsh", ...)` + `_extract_command`（仅取一行）。
- 一审：`graph.py:451` `security_guard_fast`（workbuddy/deepseek-v4.1-flash）只输出
  `{"allow":bool,"reason":str}`；低风险命令一键放行，写入命令才走到终审。
- 终审：`graph.py:618` `security_guard`（workbuddy/deepseek-v4.1-flash 双模型池），非 `_safe_write_command`
  且 flash 未放行时升级判定，拒绝则 `command=""`。
- 本地规则：`_whitelist_bypass` + `_apply_env_delta`。
- 执行：`graph.py:229` `_run_pwsh`（subprocess.run，timeout=`execution.pwsh_timeout`，
  回传 `$ cmd / exit / stdout / stderr`）。

## 建议实现（最小改动，二选一）

### 方案 A（推荐）：op:"tool" + tool=="pwsh" 内部改走 full 的"单步执行子图"
在 `api.run_tool` 里，当 `tool == "pwsh"`（或任一 guarded_tool）时，不要走
`router.run_tool` 的纯文本路径，而是构造一个单步 plan（`[{tool:"pwsh", instruction: request}]`），
复用 `build_graph` 里的 `node_security_guard` + `node_execute` 两个节点跑一遍。等价于
`op:"full"` 只跑一步。审查链、mock 开关、超时、环境上下文全部与 full 一致，零重复代码。

- 优点：审查链 100% 复用，一处维护；`mock_execution`/`security` 配置天然生效。
- 代价：`api.run_tool` 需要能拿到 `cfg`/`router`/`build_graph`（已在同模块），改动集中在 `api.py`。
- 安全边界：guarded_tool 列表（pwsh/db_write）沿用；非 guarded 的 tool 仍走纯文本。

### 方案 B：run_tool 内联审查 + 执行
在 `router.run_tool` 生成命令后，追加与 full 相同的 fast-guard→escalate 判定，再 `_run_pwsh`。
缺点：审查逻辑在 graph 和 router 两处重复，未来易漂移，不推荐。

## 必须守住的红线
1. **不可绕过 security_guard**：任何 `op:"tool"` 执行都必须先过 fast/终审，与 full 同源。
2. **mock 开关一致**：`execution.mock_execution=true` 时只回显不执行，与 full 相同。
3. **guarded_tools 一致**：只对 `security.guarded_tools` 内的工具开放执行；其余保持纯文本。
4. **deny_regex / 白名单**：复用 `deny_regex` 与 `_whitelist_bypass`，不另设更低门槛。
5. **超时**：用 `execution.pwsh_timeout`，不放开。
6. **审计**：执行产生的 model_calls 必须写入 `.costs.jsonl`（复用 `_append_costs`），
   否则 token 面板/账单又会缺这一段（参见 audit_link_fix 经验）。

## 是否值得做
- 收益：让"只想跑一条命令"的场景走 op:"tool" 也能真执行，避免像本次会话那样误投后失败、
  活全推回主模型。
- 但 P0（AGENTS.md 明确"执行类一律 op:full"）已能止血；op:"tool" 真执行属于"降低误用代价"
  的增强，不是必须。**建议：先用 P0 观察一段时间，若仍频发误投再实施方案 A。**

## 验证（实现后）
- 单测：op:"tool",tool:"pwsh" 跑 `echo hi` → 回执含 `$ echo hi / exit=0 / hi`；
  跑一条 deny_regex 命中命令 → 被 security_guard 拦截、未执行。
- 回归：同一 build 任务 op:"full" 与 op:"tool" 回执都含 `$ / exit= / stdout`。
