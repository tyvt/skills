---
decision_id: -G/zhi2-web-admin-b31aa910
source_repo: 榆林G/zhi2-web-admin
commit_sha: b31aa91028b57a1919efca62b7dff9550be3a7f8
created: 2026-11-24
dedup_key: 06f1a165300e5284
---

# style(user-profile): 修改密码规则提示样式避免被覆盖



- 将密码规则错误提示从绝对定位改为静态定位
- 解决窄栏情况下提示文案折行被“确认密码”输入框遮挡问题
- 调整padding和行高保证提示信息完整显示
- 使用word-break断字规则提升提示文本可读性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->