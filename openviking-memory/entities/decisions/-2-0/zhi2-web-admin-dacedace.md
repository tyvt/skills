---
decision_id: -2-0/zhi2-web-admin-dacedace
source_repo: 产品2.0/zhi2-web-admin
commit_sha: dacedacefd56f5d78a177f1107ebef16e57b03aa
created: 2025-12-18
dedup_key: 3f3c6469e0b15bac
---

# refactor(layout): 使用dispatch替代直接访问store修改设置



将直接访问settingsStore改为通过dispatch调用actions来修改设置，保持状态修改的一致性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->