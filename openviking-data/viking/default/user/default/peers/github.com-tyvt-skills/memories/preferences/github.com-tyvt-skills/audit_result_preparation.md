
- 通过直接从 `select.json` 匹配 URI 和哈希来生成 `result.json`，而不是手动抄录。
- 在写入判定之前，先通过批量 read 确认所有选中的 URI 都能解析出当前内容；单独记录任何 `NOT_FOUND` 的 URI。
- 在 `result.json` 中为每条判定附上基于证据的备注。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "audit_result_preparation",
  "source_extraction_id": "9ce121b2a5dc4ab9a0e617ec8a66685a",
  "version": 1,
  "memory_type": "preferences"
}
-->