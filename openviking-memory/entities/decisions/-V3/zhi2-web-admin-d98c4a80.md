---
decision_id: -V3/zhi2-web-admin-d98c4a80
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d98c4a8014538e748082c157d386d7ad6b64c620
created: 2026-11-10
dedup_key: 690dcdf175710f7a
---

# fix(项目管理): 车位比详情显示为比率文本，修复保存后不显示



- detail.vue / changeDetail.vue 车位比展示由 type:'amount' 改为 type:'text'
- 表单输入为自由文本 zs-input（支持 1:1.3 等比率），原 amount 格式化非数字回落空值导致详情显示 '-'
- 关联禅道 bug #6427

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->