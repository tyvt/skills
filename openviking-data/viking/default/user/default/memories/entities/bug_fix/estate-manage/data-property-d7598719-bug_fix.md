---
decision_id: estate-manage/data-property-d7598719-bug_fix
source_repo: estate-manage/data-property
commit_sha: d7598719d9239062caf3cbfa2d231c0728a9d57c
created: 2026-02-02
dedup_key: bug_fix:547645800941c774
memory_type: bug_fix
---

# feat(feeCustomTypeGrp): 添加自定义分摊维修对象验证



- 在自定义分摊逻辑中增加维修对象列表为空的校验
- 当维修对象列表为空时抛出服务异常提示用户至少选择一个维修对象
- 防止因缺少维修对象导致的后续计算错误

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->