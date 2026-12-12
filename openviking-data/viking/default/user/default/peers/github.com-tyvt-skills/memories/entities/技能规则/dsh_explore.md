# dsh-explore（探索外包技能）
dsh-explore 是 DSH 的只读探索外包技能，用于把未知根或批量检索交给子代理，控制主会话上下文污染。

## 触发场景
- 按 P0-2，找东西的探索应先派 dsh-explore 只读子代理；未知根/跨模块/批量≥3 一律先派。
- 预估要连续试错≥2 次的查找也应派子代理；确需主控直探的精确 read/pwsh 已豁免。
- 同类批量对象检索强制扇出，主控不串行。

## 编排方式
- Team Lead 场景用 `spawn_teammate`（context: fresh）派只读探索代理，prompt 模板写明只读约束。
- prompt 包含目标（业务语义）、根目录（具体绝对路径，不全仓）、产出要求（≤30 行：命中文件:行号 + 每条一句话说明 + 推荐下一步窄命令）。
- 找不到时写「未命中+已排除的关键词」，不要继续盲搜。
- 多对象并行用 `workflow` 或多个 teammate 同时派发。
- 无 Team 编排器场景用 `orchestrate {op:"full"}`，request 写明只检索定位并返回文件:行号与摘要、不修改文件。

## 约束
- 子代理产出必须≤30 行，避免上下文污染。
- 主会话拿到行号后用局部 read（带 offset/limit），不要再整读；agent-guard·exploration 规则 1 会拦 >300 行整读。
- agent-guard 的 exploration 规则对子代理会话（header.parentSession 存在）整体豁免，代理内可放开试错。
- 只读探索禁止写操作与命令执行类工具，允许 read/grep/glob/pwsh 只读。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技能规则",
  "name": "dsh_explore",
  "source_extraction_id": "6f199277f1164dcaa3e80cbd77a4db83",
  "version": 1,
  "memory_type": "entities"
}
-->