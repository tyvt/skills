
- `ov write` 会把 URI 中的空格或 `~` 等特殊字符规范为下划线; 写在规范化 URI 上时原带空格 URI 读回失败，应将此类 apply 记为 skip 而非 fail。
- 带空格与下划线 URI 变体可并存为重复节点 can coexist as duplicate nodes; writes targeting a spaced URI may land on a pre-existing underscore-named duplicate, which explains readback misses.
- 用脚本批量核验全部 skip URI in one script that reuses the audit tool helpers `read_full` and `parse_frontmatter`, normalizes spaces to underscores, checks whether `audit_status` matches the expected verdict, and also reads the original space URI directly when the normalized read is null.
- 大量 skip 时一次 `ov grep` pass to map frontmatter statuses and one full `ov ls` pass to enumerate stored URI forms instead of issuing slow per-URI reads; write compact UTF-8 results for reliable inspection.
- 已测写路径均在服务端规范化空格 spaces server-side: CLI `ov write`, HTTP `/api/v1/content/write`, and MCP `write` through JSON-RPC. None can target the original spaced URI directly.
- 普通 MCP write 10 秒超时 after 10 seconds and did not land; after a timeout, check service health and read back before deciding whether to retry or switch paths.
- 长超时直连 MCP JSON-RPC JSON-RPC call can bypass the MCP client's 10-second timeout, but its write still normalizes spaces.
- HTTP 原始读含 `` 尾缀 a `` trailer; an original spaced memory and its underscore copy may carry different metadata. Compare bodies with that trailer excluded.
- 勿用下划线副本整篇覆盖原空格记忆 with the whole underscore copy when the copy has minimal MEMORY_FIELDS; preserve the original MEMORY_FIELDS and prepend only the frontmatter to the original full content.
- 可靠两步修复 is to write the corrected content (frontmatter plus original full content) to the underscore URI, then use `fs/mv` from the underscore URI to the original spaced URI; `fs/mv` preserves exact spaces and removes the duplicate node.
- 逐条修复 URI 读回验证 by reading back the original spaced URI, confirming frontmatter is present, `audit_status` equals the expected verdict, MEMORY_FIELDS is preserved, body equality holds excluding the trailer, and no underscore duplicate remains.


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->