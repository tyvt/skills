
- 触发强制 P0 交接时，先加载 handoff skill 并遵循其规定格式.
- 写交接前，先捕获完整当前状态、取得当前时间，并写一份含精确路径与状态的 9 节文档.
- 保留具体的交接标识：chain ID、跳数、max hops、下一跳排程 ID、投递时间，以及任务是否已创建.
- 用规定的四要素 prompt 排定下一跳；若算出的时间已过，重新计算一个未来的新时间.
- 若首次建任务失败且并未建出任务，用新的未来时间重试创建，而不要假定排程已成功.
- 达到成本上限时，在强制 P0 交接后停止当前审计会话，把未解决的验证与简报输出留给下一会话.
- 在最终交接回复中，分开列出已完成的实质工作、关键未决项、交接文档路径与下一跳指示.
- 待办交接项一清空就终止审计链，即使当前跳数低于上限；完成标准已满足时不要再排下一跳.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_handoff",
  "source_extraction_id": "45607c3696cb42cebf8db0fb857cd4b4",
  "version": 1,
  "memory_type": "preferences"
}
-->