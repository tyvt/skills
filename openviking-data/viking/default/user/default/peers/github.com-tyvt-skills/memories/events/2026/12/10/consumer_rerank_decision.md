# 摘要
于 2026-12-10, the user explicitly decided to merge consumption-layer reranking into main and described it as a bypass around layered retrieval; reindex-driven L1 refresh was tracked as the direction for making native `find` usable.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...用户后续明确：**消费侧重排进 main**；**20–30 条 bug_root_cause 小批 + 每批后子树 reindex（后台，不 --wait）**；**--fallback-grep 默认开**；...
...
**user [peer=github.com-tyvt-skills]**: ...py` top5」；目标：reindex 后原生 find 新 URI 进 top5；重排稳定抬高正确锚点。
HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop1-20261210-1726.md: - 消费层绕行分层检索；reindex 刷 L1 是「原生 find 可用」方向，与小批绑定。
HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop1-20261210-1726.md: - **未执行**：小批 20–30、reindex 批处理、find top5 正式验收表。...


<!-- MEMORY_FIELDS
{
  "event_name": "consumer_rerank_decision",
  "goal": "Adopt consumer reranking",
  "summary": "On 2026-12-10, the user explicitly decided to merge consumption-layer reranking into main and described it as a bypass around layered retrieval; reindex-driven L1 refresh was tracked as the direction for making native `find` usable.",
  "ranges": "63,66-67",
  "source_extraction_id": "c4fd3e5143f14fa09de87bb9e94f95a1",
  "version": 1,
  "memory_type": "events"
}
-->