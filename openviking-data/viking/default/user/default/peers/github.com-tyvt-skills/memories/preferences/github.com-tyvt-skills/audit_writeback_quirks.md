
- 通过 ov CLI 应用审计裁定时，含空格的 URI 在文件名中被规范化为下划线；回读校验随后无法匹配这些候选，因此它们被报告为跳过而非已校验。
- 当 OpenViking 写回的回读校验因写入时含空格的文件名被规范化为下划线而失败时，应视为已知的路径规范化特性而非并发改动，本轮跳过这些条目，并检查被跳过条目的 valid/invalid 分布是否与总体裁定分布一致。
- 对含空格的 URI，一个已确认的副作用是生成带 frontmatter 的下划线重复记忆，而原始含空格 URI 保持不变；应记录并跳过这些条目，不要在本轮强行修复或删除。
- OpenViking 还会把 URI 中的特殊字符（如葡萄牙语重音符号）规范化为下划线；即使写入成功，原始 URI 的回读也可能失败。


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_writeback_quirks",
  "source_extraction_id": "1b853206ca4848d58bac20ed0fd1f35b",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->