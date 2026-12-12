---
decision_id: -/data-property-39b62083-bug_fix
source_repo: 苏住房后端/data-property
commit_sha: 39b62083ae248f9313fcfe06e854334127b90aba
created: 2026-04-21
dedup_key: bug_fix:874b6892f549fe94
memory_type: bug_fix
---

# chore(build): 降级项目版本并完善构建配置



- 将项目版本从 2.6.1-SNAPSHOT 降级至 2.5-SNAPSHOT
- 在父模块 pom.xml 中添加 dependencyManagement 配置
- 管理 zhi2-property-api、zhi2-autonomy-api 和 zhi2-external-api 依赖版本
- 添加 zhi2-common-mybatis 依赖版本管理
- 修复 data-property-server 中的 apm-toolkit-logback-1.x artifactId
- 移除 .vscode/settings.json 配置文件
- 添加完整的 .gitignore 文件配置

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->