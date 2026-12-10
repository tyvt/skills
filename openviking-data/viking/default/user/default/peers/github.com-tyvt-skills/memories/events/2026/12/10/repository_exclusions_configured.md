# 摘要
On 2026-12-10, github.com-tyvt-skills configured repository import exclusions in scripts/memory-pipeline/config.yaml: the directories `.task-state`, `OpenViking`, `skills`, `all`, `fund`, and `homeland-android` were excluded; `*-wt-*` was excluded as a worktree pattern; `node_modules`, `dist`, `build`, `target`, and `__pycache__` were ignored; and include_ext was set to null to include all file extensions.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...+  resource_parent: viking://~/resources/repos
+  submodule_first: true
+  exclude_dirs: [.task-state, OpenViking, skills, all, fund, homeland-android]
+  exclude_patterns: ["*-wt-*"]
+  import_no_submodule_repo: true
+  include_ext: null          # null=全部；...


<!-- MEMORY_FIELDS
{
  "event_name": "repository_exclusions_configured",
  "goal": "Record repository import exclusions",
  "summary": "On 2026-12-10, github.com-tyvt-skills configured repository import exclusions in scripts/memory-pipeline/config.yaml: the directories `.task-state`, `OpenViking`, `skills`, `all`, `fund`, and `homeland-android` were excluded; `*-wt-*` was excluded as a worktree pattern; `node_modules`, `dist`, `build`, `target`, and `__pycache__` were ignored; and include_ext was set to null to include all file extensions.",
  "ranges": "9-10",
  "source_extraction_id": "bc3861dda13345fa850760910a3fcec7",
  "version": 1,
  "memory_type": "events"
}
-->