- 不要用 glob 扫描工作区根目录 D:\repository、git 仓库根（如 D:\repository\苏州市区租赁一件事H5）或受保护容器本身及其上层；agent-guard 会拒绝
- 使用 glob 时 path 填具体子目录，pattern 填扩展名（如 **/*.vue）以缩小范围
- 尚未确定目录时，先用 mcp__openviking__search 定位文件，再对具体目录执行 glob

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "代码库文件搜索与glob用法",
  "source_extraction_id": "f30f3a0d84ea4bc3b25a538e2df4e084",
  "version": 2,
  "memory_type": "preferences"
}
-->