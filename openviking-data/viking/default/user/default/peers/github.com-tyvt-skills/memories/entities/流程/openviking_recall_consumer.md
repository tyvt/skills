# openviking-recall-consumer
openviking-recall-consumer 是 github.com/tyvt/skills 的 recall 消费技能与插件下沉计划。

## 技能
- 新增 skill openviking-recall-consumer/SKILL.md，包含触发条件与流程。
- Agent 使用该 skill 加 CLI 进行召回消费，不再堆离线 A/B。
- 二期计划在 @openviking/dsh-memory-plugin 的 recall-core.mjs 对 auto-recall 结果做同类后处理；前提是确认问题层级，索引层问题无法通过后处理绕过缺失 find 结果。

## 门控与待办
- JSON 路径可召回后，插件二期前提重新成立，但仍放回待办且不急。
- 先让 agent_recall_rerank.py 的 JSON 路径在真实 Agent 调用中稳定数日，再决定是否下沉 recall-core.mjs。
- 日检实现见实体 recall_consumer_monitor。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "流程",
  "name": "openviking_recall_consumer",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "version": 1,
  "memory_type": "entities"
}
-->