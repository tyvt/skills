
# 摘要
github.com-tyvt-skills 于 2026-11-14 发现，当 runner 从 `dsh/langgraph-orchestrator` 启动时，相对路径 `.task-state\...` 解析到了错误的 cwd 下；重跑时必须使用仓库根目录作为 workdir，相对路径才能正确解析。
# 2026-11-14（星期六）ChatLog：
**assistant [peer=github.com-tyvt-skills]**：注意：我是从 `dsh/langgraph-orchestrator`（cwd）运行的，但 runner 脚本用的是绝对路径，所以没问题。等着。
...
**assistant [peer=github.com-tyvt-skills]**：相对路径 `.task-state\...` 解析到了错误的 cwd。我用正确的 workdir（仓库根目录）重跑，让相对路径正确解析，或者改用绝对路径。


<!-- MEMORY_FIELDS
{
  "event_name": "taskstate_cwd_bug",
  "goal": "Fix relative path cwd error",
  "summary": "github.com-tyvt-skills found on 2026-11-14 that a relative path `.task-state\\...` resolved under the wrong cwd when the runner launched from `dsh/langgraph-orchestrator`; the rerun must use the repo-root workdir so the relative path resolves correctly.",
  "ranges": "15,17",
  "source_extraction_id": "02aeabaeb34741a4afdef7ba6f873d05",
  "version": 1,
  "memory_type": "events"
}
-->