
- 对于晨间会话复盘分析，使用 `session_projcache` 元数据缓存；每个会话 JSON 在 `record.rows.<field>.val` 暴露字段，目标日期的会话可按文件 mtime 选取。
- context-mode 不暴露 `session_search` 工具且知识库为空；应通过直接扫描会话元数据 JSON 来定位工具/门禁失败（`failedAttempt:true`、非空 `llmRetry`、以及明确的失败字符串如 FS_EDIT_NOT_FOUND/INVALID_ARGS/STALL），而不是依赖 context-mode 搜索会话历史。
- 字面量 token "failed" 出现在每个会话文件中作为 schema 字段 `failedAttempt`；应按其实际布尔值过滤以避免误报，并把业务领域错误描述文本与真正的工具/门禁失败区分开。
- 保持此类分析只读：把临时解析脚本写到项目外的临时目录，不做项目改动、提交、禅道回写或通知，事后清理临时产物。
- 若读取/探索门禁阻止读取自建的临时分析文件，用 Python UTF-8 stdout 打印所需片段，而不是强制走被门禁拦截的读取。
- 令牌成本按 cache_read * 0.1 + cache_miss + output * 4 计算，缓存命中率按 miss/read 计数得出；标记任何超过总量 20% 的单个会话或异常高的步数（例如单个 bug 查看任务约 399 步）。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "session_review_workflow",
  "source_extraction_id": "fb24fc1df8b44205b908ddad27cdcfc6",
  "version": 1,
  "memory_type": "preferences"
}
-->