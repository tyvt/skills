# Explore-outsource 规则
这是 github.com-tyvt-skills 在需要发现信息时、主控探索前必须先派只读 dsh-explore 子代理的规则。

## 何时使用
- 按 P0-2，本会话首次探索前先派只读 `dsh-explore` 子代理；已派子代理时忽略该门控错误。
- 未知根目录、跨模块搜索、同类批量至少 3 项一律先派子代理。
- 预估要连续试错至少 2 次的查找也先派子代理；agent-guard·exploration 会拦主会话第 3 次同 pattern。

## 派发方式
- Team Lead 场景用 `spawn_teammate`（context: fresh）派只读探索代理，prompt 要求只用只读工具（read/grep/glob/pwsh），写明业务目标与具体绝对路径根目录，产出不超过 30 行的命中文件:行号 + 每条约一句说明 + 推荐下一步窄命令；找不到就写未命中与已排除关键词，不要盲搜。
- 多对象并行时用 workflow 或多个 teammate 同时派发，主控不串行；收到结论后再回主会话做局部 read（带 offset/limit）。
- 无 Team 的编排器场景用 `orchestrate {op:"full"}`，request 写明只检索定位并返回文件:行号与摘要、不修改文件。

## 主控限制
- 主控只收不超过 30 行结论，并用 offset/limit 做局部读取；子代理产出超过 30 行本身就是新一轮上下文污染。
- 主会话拿到行号后做局部读，不要再整读；agent-guard·exploration 规则1 会拦 >300 行整读。
- 精确 read 或 PowerShell 探测在路径或命令明确时豁免。
- `grep` 必须指定具体 path，不能使用工作区根；include 只写一个 glob。
- `glob` 不得指向受保护容器本身或其上层；改填具体子目录和扩展名，未知目录先用 `mcp__openviking__search(mode=context, detail=abstract)` 定位文件。
- agent-guard 的 exploration 规则对子代理会话（header.parentSession 存在）整体豁免，代理内可放开试错。
- 已知坑：对交接文档等已知绝对路径文件，`read` 会被探索门误判拦截；改用 `pwsh`（Get-Content）读取，路径明确时属豁免范围。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "explore_outsource_rule",
  "source_extraction_id": "321d1b32b2b948af979c6ffc1910f0cd",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->