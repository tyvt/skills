# 摘要
- When creating Python fix scripts in Windows PowerShell, do not place Python control-flow statements directly into PowerShell expressions; a line such as `for a,b in R:` triggers ParserError with "Unexpected token 'for' in expression or statement".
- Write Python script files with a PowerShell here-string, Set-Content, or Python's own file I/O instead of assembling Python source lines in PowerShell arrays.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "powershell_script_creation",
  "source_extraction_id": "7fbeb0f68fc44ba98ab169210aa6414c",
  "version": 1,
  "memory_type": "preferences"
}
-->