# 摘要
On 2026-12-10, github.com-tyvt-skills changed scripts/memory-pipeline/config.yaml from a placeholder single-repository list to discovery-based configuration, retaining pipeline_root D:/repository/skills, setting discovery.root to D:/repository and resource_parent to viking://~/resources/repos, treating repositories as an optional name whitelist, and leaving it empty to include all 85 discovered repositories after the user selected all.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...yaml
@@ -2,13 +2,19 @@
 version: 0.1
 pipeline_root: D:/repository/skills

-# 目标仓库清单（Phase0 试点先填 1 个；platform 决定 Phase3 webhook 形态）
-repositories:
-  - name: <repo-name>
-    url: <git-url>
-    platform: gitlab        # gitlab | github | gitcode | gitee
-    branch: main
-    enabled: false          # 试点时改 true
+# 目标仓库范围：discover.root 下自动发现（85 仓，用户选全部）；repositories 为可选 name 白名单。
+# 导入策略：子模块优先（用户原话：实际代码都在子模块）；无子模块仓导主仓；排除 worktree 与非业务目录。
+discovery:
+  root: D:/repository
+  resource_parent: viking://~/resources/repos
+  submodule_first: true
+  exclude_dirs: [.task-state, OpenViking, skills, all, fund, homeland-android]
+  exclude_patterns: ["*-wt-*"]
+  import_no_submodule_repo: true
+  include_ext: null          # null=全部；可填 "*.java,*.vue,*.py,*.md"
+  ignore_dirs: node_modules,dist,build,target,__pycache__
+
+repositories: []              # 空=发现全部；填 name 白名单则只导列出的仓

 # 关键词初筛：中英双语；仅做候选召回，不做硬门槛（审核意见 P1-3）
 keywords:


<!-- MEMORY_FIELDS
{
  "event_name": "repository_discovery_configured",
  "goal": "Record repository discovery setup",
  "summary": "On 2026-12-10, github.com-tyvt-skills changed scripts/memory-pipeline/config.yaml from a placeholder single-repository list to discovery-based configuration, retaining pipeline_root D:/repository/skills, setting discovery.root to D:/repository and resource_parent to viking://~/resources/repos, treating repositories as an optional name whitelist, and leaving it empty to include all 85 discovered repositories after the user selected all.",
  "ranges": "5-11",
  "source_extraction_id": "bc3861dda13345fa850760910a3fcec7",
  "version": 1,
  "memory_type": "events"
}
-->