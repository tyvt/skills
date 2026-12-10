---
decision_id: -/zhi2-web-admin-acc1dda7
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: acc1dda7ed7d1a3c74739433994a2063a307f7a8
created: 2026-08-11
dedup_key: 1855b4fad406b4f6
---

# fix(contract/detail): 调整表单字段校验规则



适配临时合同场景，将部分必填项改为非必填，同时根据isTemporary状态控制首次接管时间和签订日期的必填校验

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->