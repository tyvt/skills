# 记忆开关可行性：能否按会话开关 OpenViking 记忆注入

- 地图：[#1 量化 OpenViking 记忆对 agent 工作的实际助力](https://github.com/tyvt/skills/issues/1)
- 票：[#5 记忆开关可行性](https://github.com/tyvt/skills/issues/5)（wayfinder:research）
- 基线时间：2026-12-18（Asia/Shanghai）
- 范围：本机 DSH Web profile（`C:\Users\Administrator\.dsh\profiles\web`）、官方插件 `@openviking/dsh-memory-plugin@1.0.8`、`dsh-openviking-manager@0.9.1`、`dsh-mcp-gateway` 配置
- 口径：只认一手来源（本机配置文件、插件源码、README、package.json 实际读取）；「生效」＝当前 profile 配置下该开关确实会改变记忆读写行为

## 结论

**可行。** 同一 DSH agent（同一会话中途切换，或开两个同任务会话对照）可以在「记忆开 / 记忆关」两态运行。

- 当前 profile 已安装并启用 `dsh-openviking-manager@0.9.1`，提供**会话级** OpenViking 记忆开关（`full` / `off`），入口是输入框左侧「OpenViking」胶囊（UI）或同源 HTTP API；底层通过给官方 flow 注入 `read.skip` 实现，覆盖 start / prompt / capture / compaction 全部阶段。
- 另有进程级（环境变量 / `cordis.patch.yml`）、工作区级（`.openviking/config.json`）、程序级（`openvikingMemory.setSessionPolicy`）开关，但都不是 per-session 通用开关。
- 限制：会话级关闭只影响此后阶段；已发出在途/排队请求不撤回；MCP 工具另有独立四档策略，不随会话开关自动变化（会话 off 时 manager 会拒绝 OpenViking MCP 工具）。

## 「开 / 关」两态定义

- **记忆开（full）**：官方 flow 正常执行——`agent/created` 注入 profile（`<openviking-context source="session-start">`），`agent/pre-step` 做语义召回注入，`session/event` 触发捕获与提交，`compaction/start` 走压缩钩子；MCP 工具按 manager 的 `mcpTools` 策略可用。
- **记忆关（off）**：manager 的 session gate 给上述所有阶段的 `read` 追加 `skip: "openviking-manager-disabled"`，官方 flow 整段跳过（不发 HTTP 请求、不写 hook-state）；`agent/pre-step` 还会剥离已注入的 `<openviking-context>` 消息；OpenViking MCP 工具调用被拒。

## 开关位置与操作方式

### 方式 A（推荐，会话级，UI）

1. DSH Web → 插件/设置里的 OpenViking Manager 页面 →「输入框胶囊」卡片点「显示」。
   - 该动作写 `~/.dsh/plugin-data/dsh-openviking-manager/preferences.json` 的 `showInputToggle: true`（`lib/ui-preferences.js:11-18`、`lib/client.js:1638-1645`；当前该文件不存在，默认 `showInputToggle: false`，故胶囊默认隐藏）。
2. 输入框左侧出现「OpenViking」胶囊（实心圆＝读写、灰色短横＝关闭、虚线环＝未知）。
3. 点开选「关闭」或「读写」，按会话持久化到 `preferences.json` 的 `sessionModes`（`full` / `off`；显式选择持久保存；`read-only` 迁移为 `full`；最多 2048 条）。
4. 当前会话后续步骤立即生效；已发出在途/排队请求不撤回。

### 方式 B（会话级，直接 HTTP，不必显示胶囊）

对 DSH Web 服务同源调用（`lib/manager-api.js:26` 前缀 `/plugins/dsh-openviking-manager/api`）：

```powershell
# 查询
GET /plugins/dsh-openviking-manager/api/session-toggle?sessionId=<sessionId>
# 关闭
PUT /plugins/dsh-openviking-manager/api/session-toggle
{"sessionId":"<sessionId>","mode":"off"}
# 打开
PUT /plugins/dsh-openviking-manager/api/session-toggle
{"sessionId":"<sessionId>","mode":"full"}
# 也支持 {"sessionId":"<sessionId>","enabled":false|true}（与 mode 二选一）
```

- 路由见 `lib/manager-api.js:420-484`；失败码 `409 session-gate-unavailable` / `session-mode-unconfirmed`。
- 有跨源校验 `rejectCrossOrigin`（`lib/manager-api.js:422`），须同源或允许的 Host。
- `PUT` 先落盘 `sessionModes` 再重载内存表（`lib/index.js:222-241`）。

### 方式 C（整进程级，需重启 DSH）

环境变量优先级最高（`shared/config-schema.mjs:401-406`）：

| 环境变量 | 作用 |
|---|---|
| `OPENVIKING_MEMORY_ENABLED=false` | 全关（整个插件短路） |
| `OPENVIKING_AUTO_RECALL=false` | 只关语义召回 |
| `OPENVIKING_NO_AUTO_INJECT=1` | 关 profile 自动注入（session-start） |
| `OPENVIKING_BYPASS_SESSION=1` | 所有会话 bypass |
| `OPENVIKING_BYPASS_SESSION_PATTERNS=<glob>` | 按 sessionId 或 cwd glob bypass（支持 `*`、`**`） |

也可改 `C:\Users\Administrator\.dsh\profiles\web\cordis.patch.yml` 中 `@openviking/dsh-memory-plugin` 的 config，或 `ovcli.conf` 的 `plugin` 段。

### 方式 D（工作区级）

在会话 cwd 根写 `.openviking/config.local.json`（私有）或 `config.json`（团队），可设 `recall.enabled:false`、`capture.enabled:false`、`bypass.session_patterns:["..."]`（`shared/workspace-config.mjs:5-7`、`shared/config-schema.mjs:77,137,215`）。

- 注意：插件按 cwd 解析配置并缓存一次/进程（`index.mjs:28-32`；README:174），改后需重启 DSH 或让 manager 重载官方插件（`manager/lib/index.js:197-201` `restartOfficialOpenViking`）。
- `bypassSessionPatterns` 匹配 sessionId，但 DSH session id 是随机 UUID，靠工作区文件按 session 关只适用于预先知道 id 或按 cwd 匹配（专用目录），不是通用每会话开关。

### 方式 E（程序级）

官方插件暴露 Cordis service `openvikingMemory`（`index.mjs:125-147`）：`setSessionPolicy(sessionId, mode)`，mode = `normal | read-only | off`（`policy.mjs:7,51-68,114-199`）；`off` 短路 hooks、剥离注入消息、拒绝全部 `mcp__openviking__*` 与 bundled skills（README:176-188）。当前已装插件里只有官方自身调用它；`dsh-openviking-enhance` 仅读取状态（`lib/index.js:2662-2669`），无现成 UI/命令调用；manager 走自己的 session gate，不依赖该 service。

## 插件配置与优先级（票里行号有偏差）

`C:\Users\Administrator\.dsh\profiles\web\cordis.patch.yml`（实测 38–58 行，票里写 42–53 行）：

- 38–39：`- id: openviking-memory-runtime` / `name: "@openviking/dsh-memory-plugin"`
- 41：`endpoint: http://127.0.0.1:1933`
- 42：`commitTokenThreshold: 8000`
- 43：`captureToolResults: true`
- 44：`skipSubagentSessions: true`
- 47–51：`recallLimit: 3`、`recallMaxTokens: 700`、`scoreThreshold: 0.40`、`recallDedupTurns: 8`、`recallPeerScope: actor`
- 53：`profileTokenBudget: 800`
- 54：`mcpToolCallTimeoutMs: 90000`
- 55–58：`toolSurface: "off"`（注释：MCP 工具面关闭，改由 `dsh-mcp-gateway` 的 openviking server 按需提供；记忆 capture/recall/commit/skills 不受影响）

配置优先级（`shared/plugin-config.mjs:19-20,84-87,105-112`、`shared/config-schema.mjs:387-408`、`config.mjs:29-33`）：env（最高）→ ovcli.conf `plugin` 段（含工作区 `.openviking/config.json` / `config.local.json` 合并覆盖）→ cordis host input（本 profile `cordis.patch.yml`，作为 legacy 传入）→ ov.conf `dsh` 段 → 默认值。

插件配置按 cwd 缓存一次/进程（`index.mjs:28-32`、README:174）→ 改配置/工作区文件需重启 DSH 或让 manager 重载官方插件。

## session-start 注入钩子

- DSH 事件映射（`host.mjs:56-64`）：`agent/created`→`start`、`agent/pre-step`→`prompt`、`session/event`→`turnEnd`、`compaction/start`→`compactSoon`、`session/dispose`→`end`、`tools/pre-execute`→`toolCall`。
- `agent/created`（`index.mjs:182-201`）：`run("agent/created", ...)` → flow `stage==="start"` → `sessionStart(ctx)`（`shared/flow/index.mjs:140`），成功后 `agent.inject(message)`（`index.mjs:198`），`host.emit` 给 `form:"instructions"`（`host.mjs:104`）。
- `sessionStart`（`shared/flow/start.mjs:76-108`）：重放 pending 队列（受 `isCaptureEnabled` 控制，96–99）、`opening()` 生成 profile + 可选 archive 块（65–74），包裹 `<openviking-context source="session-start">`（23–25）；若 `noAutoInject` 则 `buildAgentProfile` 返回 null（`shared/agent-hook-runtime.mjs:399-404`）。
- `agent/pre-step`（`index.mjs:206-222`）：取本步 prompt → `run("agent/pre-step", ...)` → `promptSubmit`（`shared/flow/prompt.mjs:21-107`）并发做 profile（首 prompt / compaction 后）、archive、recall（77–86）；recall 由 `recallDetailsForPrompt` 检查 `isRecallEnabled(cfg)`（`shared/agent-hook-runtime.mjs:375-376`），开关见 `shared/recall-core.mjs:45-47`：`isSwitchOn([cfg.enabled, cfg.autoRecall, cfg.recall, cfg.syncRecall])`，任一为 false 即关。
- 开关分层：`enabled:false` 关整个插件（`shared/flow/index.mjs:132`）；`autoRecall:false` 只关语义召回（profile 注入仍在，除非 `noAutoInject:true`）；`noAutoInject:true` 只关 profile 自动注入（`config-schema.mjs:166`）。
- 跳过条件（`shared/flow/index.mjs:131-135`）：`read.skip` || `cfg.enabled===false`("disabled") || `cfg.configured===false`("unconfigured") || `isBypassed(...)`("bypass") || `child && cfg.skipSubagentSessions`("subagent")；skip 时 start / prompt / capture / compaction 全跳过。
- 官方插件配置项（`shared/config-schema.mjs`）：45 `enabled`（默认 true，env `OPENVIKING_MEMORY_ENABLED`）；63 `mcpEnabled`（默认 true）；73–79 `autoRecall`（默认 true，env `OPENVIKING_AUTO_RECALL`，workspace `recall.enabled`）；132 `autoCapture`（默认 true，workspace `capture.enabled`，137 行有映射）；166 `noAutoInject`（默认 false，env `OPENVIKING_NO_AUTO_INJECT`）；192 `skipSubagentSessions`（默认 false，env `OPENVIKING_SKIP_SUBAGENT_SESSIONS`）；207 `bypassSession`（默认 false，env `OPENVIKING_BYPASS_SESSION`）；209–217 `bypassSessionPatterns`（默认 []，env `OPENVIKING_BYPASS_SESSION_PATTERNS`，workspace `bypass.session_patterns`）。
- `shared/session-model.mjs:26-42`：`isBypassed(cfg,{sessionId,cwd})`，`bypassSession` 为 true 直接 bypass；patterns 用 glob 匹配 sessionId 或 cwd（Windows cwd 不区分大小写）。

## per-session 开关（关键发现：dsh-openviking-manager 0.9.1）

- Profile 已安装并启用：`C:\Users\Administrator\.dsh\profiles\web\package.json`（dependencies 含 `"dsh-openviking-manager": "0.9.1"`；`dsh.profile.bundles` 含 `"dsh-openviking-manager"`）；插件自带 `cordis.patch.yml` insert `id: openviking-manager`。
- README（`node_modules\dsh-openviking-manager\README.md`）：7 提供会话级读写/关闭开关；51「会话记忆模式」胶囊与默认值（普通会话/子代理/自动化默认读写，显式关闭持久保存，选择读写恢复自动规则）；52 关闭边界（`read.skip`、旧 runtime 短路、在途请求不撤回、MCP 工具不随会话开关自动改变）；53 MCP 工具四档（全开 / 摘除 remember（默认）/ 只读 / 全关）。
- 代码证据：
  - `lib\session-toggle.js:1-46`：in-memory per-session disabled set + activeStepPolicies（重启回到默认 enabled）。
  - `lib\session-mode-preferences.js:1-60`：显式选择持久化到 `sessionModes`（full/off；read-only 迁移为 full；最多 2048 条；full 删除 override）。
  - `lib\ui-preferences.js:11-18`：偏好文件路径 `~/.dsh/plugin-data/dsh-openviking-manager/preferences.json`（`DSH_HOME` 可改）；默认 `showInputToggle: false`、`mcpTools: "no-remember"`（`lib\mcp-tool-policy.js:8-9`）、`subagentMode: "full"`、`automationMode: "full"`（`lib\session-admission.js:4-6`）。当前该文件不存在（已确认），故输入框胶囊默认隐藏。
  - `lib\client.js:2902-2905`：`OpenVikingInputSlot` 仅在 `useShowInputToggle` 为 true 时渲染胶囊；`lib\client.js:191-212`（英文）/ `494-515`（中文）标签：toggleLabel "OpenViking"、toggleModeFull "读写"/"Read and write"、toggleModeOff "关闭"/"Off"；`InputPillCard`（`client.js:1638-1645`）为 manager 设置页「输入框胶囊」卡片。
  - `lib\manager-api.js:420-484`：`GET/PUT .../session-toggle`；490 起 `/ui-preferences`。
  - `lib\index.js:97-108`：`SessionAdmissionRegistry` 结合持久化 sessionModes 与 restricted（subagent/automation）默认值；222–241 `setMode` 先 `saveSessionMode` 落盘再重载内存表；257–264 监听 `session/created`、`agent/created`；300–317 `agent/pre-step` prepend：off 时 `stripOpenVikingInjectedMessages` 剥离已注入 `<openviking-context>`；330–345 `host.tools.guard`：会话 off 时拒绝 OpenViking MCP 工具，否则按 `mcpTools` 四档。
  - `lib\openviking-flow-gate.js:19-44`：包装官方 host.read，对 `agent/created`、`agent/pre-step`、`session/event`、`compaction/start`、`session/dispose` 在 off 时返回 `{...read, skip: read.skip || "openviking-manager-disabled"}`；官方 `shared/flow/index.mjs:131-139` 据此跳过整个 stage。
  - `lib\openviking-gate.js:135-157`：`installOpenVikingSessionGate` 通过 `wrapOpenVikingFlow(adapter.host, ...)` 安装；29–53 解析官方包（1.0.8 走 shared-flow contract 分支）。

## MCP 工具（`mcp__openviking__*`）

- 官方插件 `mcpEnabled` 默认 true（`config-schema.mjs:63`）；`index.mjs:249-252` 若 `mcpEnabled===false` 不挂 MCP 桥与 bundled skills。
- 本机 `cordis.patch.yml:55-58` 设 `toolSurface:"off"`（MCP 工具面关闭）；MCP 工具改由 `mcp_gateway` 按需提供：`C:\Users\Administrator\.dsh\mcp-gateway\cordis.patch.yml:9-36`，其中 31–36 定义 `openviking` server，命令 `node C:/Users/Administrator/.dsh/profiles/web/node_modules/@openviking/dsh-memory-plugin/servers/mcp-proxy.mjs`。
- 会话级 off 时 manager 的 tool guard 拒绝 OpenViking MCP 工具（`manager\lib\index.js:330-345`）；manager 另有独立 `mcpTools` 四档（默认 `no-remember`，只从模型可见工具列表移除，不改长期记忆 HTTP 捕获/召回/提交）。
- 官方插件 MCP 工具名由 `config.mjs:6-11` 固定：`mcp__openviking__<rawName>`（`MCP_SERVER_NAME="openviking"`）；gateway 模式下经 `mcp_gateway` 调用，但 manager guard 仍按 `mcp__openviking__` 前缀/名称判定（`manager\lib\mcp-tool-policy.js:2-5`）。

## 证据表

| 需求点 | 来源 | 是否生效（当前 profile） | 依据 |
|---|---|---|---|
| 插件配置参数 | `~/.dsh/profiles/web/cordis.patch.yml:38-58` | 生效 | 实测行号 38–58（票里 42–53 有偏差）；recallMaxTokens 实测 700（线索里的 2200 非当前值） |
| 配置优先级 | `@openviking/dsh-memory-plugin\shared\plugin-config.mjs:19-20,84-87,105-112`；`shared\config-schema.mjs:387-408`；`config.mjs:29-33` | 生效 | env > ovcli.conf plugin/工作区 > cordis host input > ov.conf > 默认值 |
| 按 cwd 缓存配置 | `index.mjs:28-32`；README:174；`dsh-openviking-manager\lib\index.js:197-201` | 生效 | 每 cwd 只 resolve 一次；需重启或 manager 重载 |
| session-start 注入 | `host.mjs:56-64,104`；`index.mjs:182-201`；`shared/flow/index.mjs:140`；`shared/flow/start.mjs:23-25,65-74,76-108` | 生效 | `agent/created` → `sessionStart` → `agent.inject` |
| pre-step 召回 | `index.mjs:206-222`；`shared/flow/prompt.mjs:21-107`；`shared/agent-hook-runtime.mjs:375-376`；`shared/recall-core.mjs:45-47` | 生效 | 任一 `enabled/autoRecall/recall/syncRecall` 为 false 即关召回 |
| 自动注入/召回独立开关 | `shared/config-schema.mjs:45,73-79,166` | 生效 | `autoRecall:false` 只关召回；`noAutoInject:true` 只关 profile 注入；`enabled:false` 全关 |
| 跳过条件 | `shared/flow/index.mjs:131-135` | 生效 | `read.skip` / disabled / unconfigured / bypass / subagent 任一命中即跳过整个 stage |
| 工作区级配置 | `shared/workspace-config.mjs:5-7`；`shared/config-schema.mjs:77,137,215`；`shared/workspace-identity.mjs:27-29` | 生效（非严格 per-session） | `.openviking/config.local.json` / `config.json`；按 cwd 缓存 |
| 会话级开关（manager） | `dsh-openviking-manager` 0.9.1：README:7,51-53；`lib/session-toggle.js:1-46`；`lib/session-mode-preferences.js:1-60`；`lib/manager-api.js:420-484`；`lib/index.js:97-108,222-241,257-264,300-317,330-345`；`lib/openviking-flow-gate.js:19-44` | 已安装并启用（静态确认；未实机调 API/点 UI） | profile package.json dependencies + bundles；`read.skip="openviking-manager-disabled"` |
| UI 胶囊默认隐藏 | `lib/ui-preferences.js:11-18`；`lib/client.js:2902-2905,1638-1645`；preferences.json 不存在 | 生效（需先开启显示） | 默认 `showInputToggle:false`；可在 manager 设置页点「显示」 |
| MCP 工具面 | `cordis.patch.yml:55-58`；`~/.dsh/mcp-gateway/cordis.patch.yml:9-36`；`config-schema.mjs:63`；`index.mjs:249-252` | gateway 按需提供 | `toolSurface:"off"`；`mcp_gateway` 的 openviking server 走 `servers/mcp-proxy.mjs` |
| 会话 off 拒 MCP 工具 | `manager/lib/index.js:330-345`；`manager/lib/mcp-tool-policy.js:2-5`；`config.mjs:6-11` | 生效 | off 时按 `mcp__openviking__` 前缀/名称拒绝 |
| 程序级 service | 官方 `index.mjs:125-147`；`policy.mjs:7,51-68,114-199`；README:176-188 | 可用但无现成 UI | `openvikingMemory.setSessionPolicy(sessionId, "normal"|"read-only"|"off")` |

## 限制与注意事项

- **不追溯**：会话关闭只影响此后阶段；已发出在途/排队的请求不撤回（README:52）。
- **重启回落**：manager 的 in-memory disabled set 重启后回到默认 enabled；显式选择靠 `sessionModes` 持久化恢复（`lib/session-toggle.js:1-46`、`lib/session-mode-preferences.js:1-60`）。
- **MCP 工具独立**：会话开关不自动改变 manager 的 `mcpTools` 四档；但会话 off 时 tool guard 会拒绝 OpenViking MCP 工具（`manager/lib/index.js:330-345`）。
- **子代理/自动化**：manager 默认 `subagentMode`/`automationMode` 均为 `full`；父会话关闭则子代理一并关闭（README:51）。
- **改配置要重启**：环境变量/`cordis.patch.yml`/工作区 `.openviking` 文件改动均需重启 DSH 或 manager 重载官方插件；per-session UI/API 不需要重启。
- **会话 id 随机**：`bypassSessionPatterns` 按 sessionId 匹配时无法预先获知 UUID，仅适合按 cwd（专用目录）或已知 id。
- **无 A/B 随机化**：开关只提供状态控制，实验设计里的随机分配、双盲与样本量仍需另做。

## 口径变化

- 票正文说 `cordis.patch.yml` 第 42–53 行，实测为 38–58 行（配置项位置有偏移）。
- 线索记忆写 `recallMaxTokens 2200`，当前 profile 实测 `recallMaxTokens: 700`（以当前配置为准）。
- 票正文未提到 `dsh-openviking-manager`，本次核查发现这是当前唯一现成的 per-session 开关。

## 验证状态

- 已做：静态一手取证（读配置文件、插件源码、README、package.json，检查 `preferences.json` 路径）。
- 未做：未实际调用 DSH Web API 或点击 UI 验证开关；未验证运行中 DSH 进程是否已加载 manager；未验证胶囊渲染与 PUT 成功回包。需要时可按方式 B 做只读 `GET session-toggle` 或看 DSH 日志确认。
