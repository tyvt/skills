- 盘上文件常为 CRLF；编辑时多行 old_string 匹配会失败，单行 edit 可用。
- 编辑前先用 grep -n 定位关键片段取行号，再用 read offset/limit 局部读取真实内容，用盘上真实文本作 old_string。
- 脱敏行须取盘上真值，勿按掩码猜测。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "CRLF 文件编辑",
  "source_extraction_id": "ed29ea573b7c4ec59d79088c2c2e324a",
  "version": 1,
  "memory_type": "preferences"
}
-->