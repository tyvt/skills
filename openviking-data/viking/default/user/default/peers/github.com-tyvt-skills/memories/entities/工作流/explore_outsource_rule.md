# Explore-outsource 规则
github.com-tyvt-skills 找信息时须先派只读 dsh-explore 子代理的探索外包规则（P0-2）。

## 触发与豁免
- 本会话首次探索、未知根目录、跨模块、同类批量≥3、预估连续试错≥2 一律先派只读子代理；已派则忽略门控。agent-guard·exploration 会拦主会话第 3 次同 pattern。
- 精确路径的 read/PowerShell 探测豁免；子代理会话（header.parentSession 存在）整体豁免 agent-guard·exploration，代理内可放开试错。
- 已知坑：已知绝对路径文件在会话内首次 `read` 会被 explore-outsource 门拦截，须先派只读子代理再用 `read offset/limit` 分段读才拿到正文（2026-12-11 验证）。
- 已知坑（2026-12-12 验证）：对单个明确文件路径执行 `grep` 也会触发 `ORCHESTRATION_REQUIRED`、禁止宿主直跑，须改用 `orchestrate {op:"full"}`；"缩到单文件/单模块直跑"豁免只覆盖精确 read/pwsh，不覆盖 grep/检索。
- 已知坑：orchestrator 子代理用 `pwsh Get-Content -Raw -Encoding UTF8` 读交接文档会乱码且只显开头、拒绝逐字转述，勿依赖其输出；2026-12-11 orchestrator 也可能直接报“编排失败”，此时已知绝对路径可改由主控精确 read/pwsh 局部读取。

## 派发方式
- Team Lead 用 `spawn_teammate`（context: fresh）派只读代理，prompt 只用 read/grep/glob/pwsh，写明业务目标与具体绝对根目录。多对象并行用 workflow 或多个 teammate，主控不串行。
- 编排器场景用 `orchestrate {op:"full"}`，request 写明只检索定位、返回文件:行号与摘要、不修改文件。
- 触发 `ORCHESTRATION_REQUIRED` 时宿主不得直跑；`op:"full"` 走 generate_command→security_guard→_run_pwsh 真实执行并回传 exit/stdout/stderr，`op:"tool"` 只做纯文本加工。
- 编排器结构化执行需绝对 workdir、安全 program/args，shell 元字符须走已有授权流程，否则报 `INVALID_EXECUTION`；勿用结构化执行或「确定性快路径」绕过 op:full 读盘（2026-12-11 验证）。

## 主控限制
- 产出 ≤30 行（超长即新污染）：命中文件:行号 + 每条约一句说明 + 推荐下一步窄命令；找不到写“未命中+已排除关键词”，不盲搜。拿到行号后 offset/limit 局部读、不整读（>300 行被 agent-guard·exploration 规则1 拦）。
- `grep` 指定具体 path、不用工作区根、include 只一个 glob；`glob` 填具体子目录和扩展名、不指向受保护容器或其上层；未知目录先用 `mcp__openviking__search(mode=context, detail=abstract)` 定位文件。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "explore_outsource_rule",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "e75139a8cc6247a4b8c57e60e489f9a0",
  "version": 17,
  "memory_type": "entities"
}
-->