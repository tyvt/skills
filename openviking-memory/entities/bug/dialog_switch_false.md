# 记录 Project Dialog Switch Disabled（记录）

---
status: suspect
needs_review: true
confidence: 0.3
gov_checked_at: 2026-11-25
gov_note: 高频 bug 实体·batch3·仅标记
audit_status: valid
last_checked: 2026-11-27T07:12:16+08:00
verdict_note: 榆林G utils/projectContext.js 源码 ENABLE_B_TERMINAL_PROJECT_DIALOG_ON_LOGIN=true，与「改回 true 恢复弹窗」一致。
---
# Project Dialog Switch Disabled
The B-terminal login project selection popup was actively disabled by setting a constant to false.
## Root Cause
- In zhi2-web-admin/src/utils/projectContext.js, ENABLE_B_TERMINAL_PROJECT_DIALOG_ON_LOGIN was set to false (commit bf2512af8).
- This actively turned off the enterprise login project selection popup.
## Fix
- Restore popup by changing the constant to true.
## Affected Files
- d:/repository/榆林G/zhi2-web-admin/src/permission.js
- d:/repository/榆林G/zhi2-web-admin/src/layout/index.vue
- d:/repository/榆林G/zhi2-web-admin/src/views/home/bProjectDialog.vue
- d:/repository/榆林G/zhi2-web-admin/src/utils/projectContext.js
- d:/repository/榆林G/zhi2-web-admin/src/utils/terminalUser.js
- d:/repository/榆林G/zhi2-web-admin/src/store/getters.js
- d:/repository/榆林G/zhi2-web-admin/src/store/modules/user.js
- d:/repository/榆林G/zhi2-web-admin/src/layout/components/Navbar.vue
## References
- Verification: src=榆林G/003.md
- Source session: 1aa5a58c-4093-4786-81ac-e958b287e260

## 验证与归属
- 所属项目：榆林G
- 验证证据：extracted source=cursor project=榆林G
- 来源会话：1aa5a58c-4093-4786-81ac-e958b287e260

<!-- MEMORY_FIELDS
{
  "category": "bug",
  "name": "dialog_switch_false",
  "source_extraction_id": "e1c3fbfa59ed434c814aef9091c76c5a",
  "version": 1,
  "memory_type": "entities"
}
-->