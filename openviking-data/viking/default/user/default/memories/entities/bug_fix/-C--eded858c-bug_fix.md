---
decision_id: -C--eded858c-bug_fix
source_repo: 苏住房防汛C端
commit_sha: eded858ce0a228e95470a94de22f6c91a2b396c7
created: 2026-11-06
dedup_key: bug_fix:bf0722ab18a9f86a
memory_type: bug_fix
---

# fix(ref8443): 汛前/汛中/汛后暂存草稿与字数统计



- 存草稿/暂存草稿绑定 saveDraft，调用 store.saveDraft 并 toast
- 挂载时 loadDraft 恢复 ref8443 表单
- 大文本区 v-model + 右下角 n/200 计数
- 汛中补充存草稿按钮（与同页样式一致）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->