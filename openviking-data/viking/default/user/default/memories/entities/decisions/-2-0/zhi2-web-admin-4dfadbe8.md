---
decision_id: -2-0/zhi2-web-admin-4dfadbe8
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 4dfadbe83245dbb6603ecefdc49186b8a5041210
created: 2026-01-07
dedup_key: 0613ad6817c9ec83
---

# refactor(components): 重构操作按钮为动态配置方式



统一将多个组件中的静态操作按钮改为通过operationButtons动态配置，提升代码复用性和可维护性。同时修复AmountInput组件的样式对齐问题，并替换partyOrganization组件中的amount-input为zs-input组件。

重构涉及多个视图组件，主要改动包括：
1. 将静态的新增、删除按钮替换为动态配置的operationButtons
2. 修复AmountInput组件样式对齐问题
3. 替换partyOrganization组件中的输入组件
4. 优化部分组件的代码格式和布局

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->