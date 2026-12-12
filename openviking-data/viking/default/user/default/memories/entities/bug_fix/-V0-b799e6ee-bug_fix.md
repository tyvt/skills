---
decision_id: -V0-b799e6ee-bug_fix
source_repo: 园区V0
commit_sha: b799e6ee96f5c3e30b5cbcc0f25516c1efe4477f
created: 2025-12-18
dedup_key: bug_fix:0fd510a478c4f836
memory_type: bug_fix
---

# 修复：国补专户新增后查询tableId解析错误的问题



问题：新增成功后跳转到详情页时，tab ID中的tableId被错误解析为'account'，导致无法查询到数据

原因：getId()方法使用split('_')分割tab ID时，将文件名acc_specific_account_detail中的所有下划线都分割了，错误地取了id[2]='account'作为tableId

修复：改用lastIndexOf('_')和substring()从最后一个下划线后获取真正的tableId

Co-authored-by: factory-droid[bot] <138933559+factory-droid[bot]@users.noreply.github.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->