---
decision_id: -C--8f93cbaa-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 8f93cbaa1543d51f079b66d0e5eb358d753731e9
created: 2026-12-03
dedup_key: bug_fix:544bbda42e8e2e09
memory_type: bug_fix
---

# fix(禅道6774): 汛前检查标签对齐G端权威身份字段



- 物业判定改用 getInfo 的 terminalType/isCompanyAdmin（对齐 G端 terminalUser）
- 缓存权威字段优先、旧 roleKey 回退；onLoad 拉一次 getInfo 刷新判定
- 新增 src/utils/terminalUser.ts；仅展示文案，载荷字段不变

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->