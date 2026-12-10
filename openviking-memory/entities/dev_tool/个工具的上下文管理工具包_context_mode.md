# Context-Mode（实体记录）
Context-mode 是一个包含 11 个工具的上下文管理工具包，用于执行代码、索引/搜索内容以及诊断安装情况；通过传入 tool=<name> 和 arguments=<object> 来调用工具。

## 执行工具
- ctx_execute 在沙箱子进程中运行代码（检测到 Bun，JS/TS 快 3-5 倍），支持 javascript、shell、typescript 或 python；省略 tool 参数会列出工具目录。
- ctx_execute_file 将文件读入沙箱中的 FILE_CONTENT 变量并对该文件运行代码，只返回由 console 记录的内容。
- ctx_batch_execute 在一次调用中运行多个命令，输出会自动建立索引；传入 queries 会返回匹配的部分。

## 索引与搜索工具
- ctx_index 使用基于 FTS5 的 BM25 将内容存储到可搜索的知识库中，按标题拆分 markdown，保持代码块完整，并持久化原始分块。
- ctx_search 使用多策略排序和两个并行匹配器（包括 Porter stemming）查询已索引内容；它是后续工具，要求先对内容建立索引。
- ctx_fetch_and_index 获取 URL，将 HTML 转换为 markdown（JSON 按 key paths 分块，纯文本直接建立索引），将其持久化到知识库中并进行搜索。

## 诊断与管理工具
- ctx_stats 返回上下文消耗统计，包括总字节数、按工具细分、调用次数和估算 token 使用量。
- ctx_doctor 通过服务端检查和纯文本 [OK]/[FAIL]/[WARN] 前缀诊断安装情况。
- ctx_upgrade 通过返回必须使用 shell tool 执行的 shell command 来升级到最新版本。
- ctx_purge 会永久删除已索引内容；它具有破坏性，要求 confirm:true 且恰好指定一个 scope。
- ctx_insight 在默认浏览器中打开位于 https://context-mode.com/insight 的 context-mode Insight 仪表板。

## 使用说明
- 要让 ctx_search 可用，请先使用 ctx_batch_execute(commands, queries)、ctx_fetch_and_index(url) 或 ctx_index(content, source) 收集并建立内容索引。
- 在 2026-12-08，知识库为空，context-mode v1.0.169 被报告为过时，已有 v2.2.9 可用，升级命令为 /ctx-upgrade。

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "context_mode",
  "source_extraction_id": "aefe91f12cd54674b79c76a1da943211",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "context_mode",
  "source_extraction_id": "aefe91f12cd54674b79c76a1da943211",
  "version": 1,
  "memory_type": "entities"
}
-->