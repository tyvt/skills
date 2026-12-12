---
decision_id: estate-manage/data-property-3c9a95eb-bug_fix
source_repo: estate-manage/data-property
commit_sha: 3c9a95eb20c1f74a32598fc3a618b920c30a7339
created: 2026-02-01
dedup_key: bug_fix:9e3c37d72f029672
memory_type: bug_fix
---

# ``` fix(allocation): 修复账户冻结金额校验逻辑



- 移除shareScopeList变量减少内存占用
- 将冻结操作移到循环内部确保实时处理
- 删除过时的冻结金额与余额比较校验
- 添加预留金额计算机制
- 实现最大允许冻结金额限制（账户余额-预留金额）
- 更新可用余额计算注释
```

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->