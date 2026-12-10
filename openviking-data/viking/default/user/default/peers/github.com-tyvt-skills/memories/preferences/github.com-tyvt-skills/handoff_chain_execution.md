
- 当 P0 交接在原子写任务仍在进行中时触发（例如 `ov write --wait` apply 任务），先等写操作完成再写交接文档；不要在写一半时交接。
- 对记忆审计链，在声明链路终止或排下一跳之前，先按规定的九节格式写交接文档。
- 当交接文档的未完成项节为空时，声明链路终止且不再排下一跳；在审计简报的开场与收尾都写明链路状态。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "handoff_chain_execution",
  "source_extraction_id": "3b37df95bed74039a82257439f5f2382",
  "version": 1,
  "memory_type": "preferences"
}
-->