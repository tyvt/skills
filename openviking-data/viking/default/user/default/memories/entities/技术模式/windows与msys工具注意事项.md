# Windows/MSYS 与 PowerShell 工具注意事项
这是本地 Windows/MSYS 评估环境中 shell、路径、编码和脚本传参的可复用注意事项。

## 路径与日志
- Windows 临时路径不能与 MSYS `/tmp` 或 Windows Python 路径互换；使用 `$env:TEMP` 路径。
- `.dsh-ops` sidecar 目录被 file tool 阻止；通过 bash 读取此类日志。

## 编码与传参
- PowerShell `Set-Content -Encoding UTF8` 会添加 BOM，可能破坏 config JSON。
- batch tokenizer 会去掉单引号；使用 `String.fromCharCode` 保留它们。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "Windows与MSYS工具注意事项",
  "source_extraction_id": "6da9d2dbbfb445eba19e449acb23228e",
  "version": 1,
  "memory_type": "entities"
}
-->