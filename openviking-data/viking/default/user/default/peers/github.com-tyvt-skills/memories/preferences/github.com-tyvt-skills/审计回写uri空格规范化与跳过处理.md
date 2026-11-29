- `ov write` 会把 URI leaf 名中的空格规范化为下划线（例：`contractRequest 请求体格式.md` → `contractRequest_请求体格式.md`）：正文写到规范化后的节点，回读原 URI 校验失败，记为 `write_failed_or_unverified` 并跳过。
- 因而含空格 URI 的记忆会在审计回写时成批被跳过；这是工具 URI 规范化问题，不是并发改动，也不是真正的写入失败。
- 遇到 `write_failed_or_unverified` 先检查跳过项 URI 是否含空格并核对规范化结果，再判断是否需要处理，避免误判为并发冲突或写入异常。
- 按任务规则，skipped 项本轮跳过即可；不改记忆正文语义、不删除、不提交 git，并在简报中说明跳过数量与规范化原因。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "审计回写URI空格规范化与跳过处理",
  "source_extraction_id": "0670ce3f106b41fe8de4cf3b0b00cdb2",
  "version": 1,
  "memory_type": "preferences"
}
-->