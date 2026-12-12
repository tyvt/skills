---
decision_id: -V3/zhi2-web-admin-a8501cb3-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: a8501cb306a4a2cf78210d9d41546ef398c3ed79
created: 2026-09-24
dedup_key: bug_fix:55fa5e9920a29cea
memory_type: bug_fix
---

# fix(houseLimit): 提交接口携带路由业务编码



限制审核详情自定义提交对齐 ZsSubmit，从路由 meta 解析 busCode 并附带 path；E2E 校验 submit 请求体。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->