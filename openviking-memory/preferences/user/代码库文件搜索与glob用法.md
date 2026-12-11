- 不要用 glob 扫描工作区根目录 D:\repository、git 仓库根（如 D:\repository\苏州市区租赁一件事H5）或受保护容器本身及其上层；agent-guard 会拒绝
- 使用 glob 时 path 填具体子目录，pattern 填扩展名（如 **/*.vue）以缩小范围
- 尚未确定目录时，先用 mcp__openviking__search（mode=context, detail=abstract）定位文件，再对具体目录执行 glob 或 grep，别全仓 grep
- grep 的 path 未指定或指向工作区根时也会被 agent-guard 拒绝
- grep 改窄写法：path 填具体子目录（如 src/views/<模块>），pattern 填关键词，include 只写一个 glob（如 *.{ts,vue}）

<!-- MEMORY_FIELDS
{
  "user": "user",
  "topic": "代码库文件搜索与glob用法",
  "source_extraction_id": "511b128f4cfe45baae620caaeee57198",
  "version": 3,
  "memory_type": "preferences"
}
-->