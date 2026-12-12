---
decision_id: -2-0/zhi2-web-admin-81541198-bug_fix
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 81541198c4b59fbbe1e2487639a89768a81239bd
created: 2026-08-10
dedup_key: bug_fix:7b7f1055f8d4f1b5
memory_type: bug_fix
---

# fix(筹备组征集): 非业主身份不再强制填写户室号



仅在身份标识为业主时显示并校验户室号，切换为非业主身份时自动清空相关字段。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->