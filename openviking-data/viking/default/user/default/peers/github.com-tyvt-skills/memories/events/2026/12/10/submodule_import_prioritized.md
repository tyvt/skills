# 摘要
On 2026-12-10, github.com-tyvt-skills configured repository import to prefer submodules because the user stated that the actual code is in submodules, and to import the main repository only when no submodule exists.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...repositories 为可选 name 白名单。
+# 导入策略：子模块优先（用户原话：实际代码都在子模块）；无子模块仓导主仓；排除 worktree 与非业务目录。
+discovery:
+  root: D:/repository
+  resource_parent: viking://~/resources/repos
+  submodule_first: true
+  exclude_dirs: [.task-state, OpenViking, skills, all, fund, homeland-android]
+  exclude_patterns: ["*-wt-*"]
+  import_no_submodule_repo: true
+  include_ext: null          # null=全部；...


<!-- MEMORY_FIELDS
{
  "event_name": "submodule_import_prioritized",
  "goal": "Record submodule import choice",
  "summary": "On 2026-12-10, github.com-tyvt-skills configured repository import to prefer submodules because the user stated that the actual code is in submodules, and to import the main repository only when no submodule exists.",
  "ranges": "8-10",
  "source_extraction_id": "bc3861dda13345fa850760910a3fcec7",
  "version": 1,
  "memory_type": "events"
}
-->