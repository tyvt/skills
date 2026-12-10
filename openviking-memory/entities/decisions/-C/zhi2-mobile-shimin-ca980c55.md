---
decision_id: -C/zhi2-mobile-shimin-ca980c55
source_repo: 苏住房C/zhi2-mobile-shimin
commit_sha: ca980c55807c7759459f7dacb875102e09f306b1
created: 2026-07-15
dedup_key: abb85771859c1737
---


# refactor: 移除敏感数据脱敏并简化用户信息展示

- 从物业 API 中移除了不再需要的 noDesensitize 函数。
- 更新多个组件直接显示用户身份证号码而非脱敏版本，提升用户信息展示的清晰度。
- 从格式化工具中移除未使用的 blurIdNumber 函数，简化代码库。
- 调整相关组件，确保应用内对用户身份证号码的处理一致。


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->