---
decision_id: -G/zhi2-web-admin-84b4fd64-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 84b4fd64589f97a14b994204024e0d6c659a6678
created: 2026-11-11
dedup_key: bug_fix:56f7d687ff7280a5
memory_type: bug_fix
---

# fix(system/workBank): 开户网点弹窗按 bankCode 查询并修正列错位



- detail 透传承办银行 bankCode 到网点子表
- 弹窗 filterParams 改用 bankCode 查询 /system/unionBank/page（禅道评论：使用bankCode来查）
- 修正列错位：网点名称取 unionBankName、地址取 address（原 bankName 为总行名导致每行相同、网点名错跑到地址列）

task #2415

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->