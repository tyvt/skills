# 摘要
# Summary
On 2026-11-14, github.com-tyvt-skills found that a relative .task-state\... path resolved under the wrong cwd when the runner launched from dsh/langgraph-orchestrator, and the rerun needed the repo-root workdir or an absolute path.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...==212==
# Summary
github.com-tyvt-skills found on 2026-11-14 that a relative path `.task-state\...` resolved under the wrong cwd when the runner launched from `dsh/langgraph-orchestrator`; the rerun must use the repo-root workdir so the relative path resolves correctly.
# 2026-11-14 (Saturday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: Note: I ran from `dsh/langgraph-orchestrator` (cwd), but the runner script uses absolute paths so it's fine. Let me wait.
...
**assistant [peer=github.com-tyvt-skills]**: The relative path `.task-state\...` resolved under the wrong cwd. Let me rerun with the correct workdir (repo root) so relative path resolves, or use absolute path.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "task_state_rerun",
  "goal": "Fix relative path cwd",
  "summary": "On 2026-11-14, github.com-tyvt-skills found that a relative .task-state\\... path resolved under the wrong cwd when the runner launched from dsh/langgraph-orchestrator, and the rerun needed the repo-root workdir or an absolute path.",
  "ranges": "75-78",
  "source_extraction_id": "fc2a4516bbdd4beebb4baefe9428e670",
  "version": 1,
  "memory_type": "events"
}
-->