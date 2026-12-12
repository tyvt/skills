- 在代码库中列举目录时，优先用窄范围 `Get-ChildItem -Path $d -Filter *.<扩展名>` 做单层查询；需要按扩展名递归时用 `Get-ChildItem -Path $d -Recurse -Filter *.<扩展名>` 或 glob `{ path: "$d", pattern: "**/*.<扩展名>" }`。
- 不使用裸 `-Recurse`、`-r`、`/s` 做全树扫描。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "user": "D--repository----------H5",
  "topic": "PowerShell目录列举方式",
  "source_extraction_id": "a44a39afad344478ae89d52664194464",
  "version": 1,
  "memory_type": "preferences"
}
-->