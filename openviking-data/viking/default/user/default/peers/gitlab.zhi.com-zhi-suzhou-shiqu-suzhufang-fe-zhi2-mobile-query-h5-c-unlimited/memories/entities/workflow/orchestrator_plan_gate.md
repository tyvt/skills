# Orchestrator Plan Gate（记录）


# Orchestrator Plan Gate
orchestrator 门禁要求在任何代码或样式改动写入磁盘前先有 todo 列表。

## 要求
- 在任何项目、任何 cwd 下，首次落地代码或样式改动都需要事先有计划。
- 在重试编辑前，agent 必须调用 todo_write，给出包含 content 以及 in_progress、pending 等 status 值的待办项。

## 范围
- 该规则适用于所有项目，不限于当前工作目录。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "workflow",
  "name": "orchestrator_plan_gate",
  "source_extraction_id": "0986387b88864528bc28e564b91679e1",
  "version": 1,
  "memory_type": "entities"
}
-->