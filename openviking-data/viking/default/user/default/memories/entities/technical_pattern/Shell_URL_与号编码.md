# Shell URL 与号编码
通过 shell 传递的 URL 中未转义的 `&` 会被当作 shell 分隔符，并破坏打开浏览器的命令。

## 根因
- shell 会在 `&` 处拆分命令参数，因此包含 `&kind=rescue` 的详情 URL 查询字符串被截断，其余部分作为单独命令运行。

## 变通方案与结果
- 2026-12-08，助手使用编码形式 `%26` 重试（`http://localhost:8152/#/pages/detail/index?id=2129891230389207042%26kind=rescue`）。
- 编码后的页面打开了，但没有显示交互元素，agent-browser open/snapshot 命令挂起，并在取消前被移至后台任务。
- 脚本文件加引号的变通方案被 orchestrator-gate 的 plan-before-write 规则阻止，因此浏览器复现只能尽力而为，调查继续通过代码和 API 检查进行。

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "shell_url_ampersand",
  "source_extraction_id": "75c47ab555fd4bdb9394e44a5b6d9c77",
  "version": 1,
  "memory_type": "entities"
}
-->