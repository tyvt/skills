---
decision_id: -G/zhi2-web-admin-5d7ef892-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: 5d7ef8921f616ec41afbeb2cf57a0326f6925077
created: 2026-11-10
dedup_key: bug_fix:fbb37eee81613bdb
memory_type: bug_fix
source_issue: 6402
---

# fix(flood): 积水原因复盘新增保存校验复盘内容必填 (bug 6402)



- cause/detail.vue 的 validateFloodPayload 增加每行 reviewContent 非空校验
- 模板行与自定义行都要求填写复盘内容，避免积水原因复盘整片留空提交成功
- 同步沉淀常见错误台账 E22

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->