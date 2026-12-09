# fund-tooltip-dedup 交接链
记录 fund 仓库 2026-12-09 fund-tooltip-dedup 任务的交接文档、完成状态与链路终止。

## 链路与状态
- chain_id=fund-tooltip-dedup，hop=1。
- 交接文档 `D:\plan\fund\HANDOFF-CHAIN-fund-tooltip-dedup-hop1-20261209-1033.md` 于 2026-12-09 10:33 新建，含 9 节固定载荷。
- 任务已完全完成：已验证、已提交（commit `d4823b1`）、已推送。
- 第4节未完成项为空，按 skill 第9节上报链路终止，不排下一跳。

## 交接规则应用
- 加载 session-handoff skill 时 token-guard 截断正文，仅保留前 2500 字，按已给步骤执行，不整篇重读补全。
- 写完 9 节交接载荷后，仅当第4节非空且 hop<maxHops 才排下一跳；本次第4节为空故终止。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "category": "tech_doc",
  "name": "fund_tooltip_dedup",
  "source_extraction_id": "f7946aecd1be4c11819a7ed5d8ed9977",
  "version": 1,
  "memory_type": "entities"
}
-->