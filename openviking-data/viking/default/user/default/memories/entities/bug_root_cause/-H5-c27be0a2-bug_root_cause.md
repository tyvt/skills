---
decision_id: -H5-c27be0a2-bug_root_cause
source_repo: 太仓一网通办H5
commit_sha: c27be0a2923148a36d4e05f9476e09c1e787e835
created: 2026-08-31
dedup_key: bug_root_cause:d34fe498fda311b8
memory_type: bug_root_cause
changed_files: src/views/decision/ParticipateIn.vue,src/views/decision/components/FaceStep.vue,src/views/owner-decision/ParticipateIn.vue,.../components/GeneralStepChoose.vue,.../owner-decision/components/OptionStepChoose.vue
---

# 重构决策参与组件 participation components for 改进查询与错误处理 and error management



- Simplified active state initialization in ParticipateIn.vue to directly use route query.
- Enhanced option list parsing in ParticipateIn.vue and owner-decision components to handle URL-encoded data and improve error resilience.
- Updated FaceStep.vue to ensure proper encoding of option lists in callback URLs.
- Added user feedback for vote submission in owner-decision components to handle empty selections and submission errors gracefully.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->