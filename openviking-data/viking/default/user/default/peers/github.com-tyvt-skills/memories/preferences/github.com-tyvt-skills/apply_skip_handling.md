
- 当 select.json 中的候选 URI 出现乱码时，推断预期的 URI，但在 apply 前要根据实际 OpenViking 记录核对逐字 URI 和 SHA，以避免 apply 跳过。
- URI 空格转下划线的归一化会使回读校验失败并产生 apply“skipped”结果；应将其视为非并发变更，保留原判断，并报告该跳过及其确切原因。
- 在因 URI 空格转下划线路径归一化导致 apply 跳过后，核验被跳过项的副作用：检查写入是否落在归一化后的路径上，以及原文件是否确实被改动，然后再报告没有任何记忆内容被修改。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "apply_skip_handling",
  "source_extraction_id": "5d5beebf78c24e34bcdd7b93a68d7afe",
  "version": 1,
  "memory_type": "preferences"
}
-->