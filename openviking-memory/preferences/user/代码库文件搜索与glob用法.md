- 不要用 glob 扫描工作区根目录 D:\repository（受保护容器本身或其上层）
- 使用 glob 时 path 填具体子目录，pattern 填扩展名（如 **/*.vue）以缩小范围
- 尚未确定目录时，先用 mcp__openviking__search 定位文件，再对具体目录执行 glob

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "代码库文件搜索与glob用法",
  "source_extraction_id": "467d984a48044037a94b850bdf4b6d16",
  "version": 1,
  "memory_type": "preferences"
}
-->