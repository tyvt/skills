---
audit_status: valid
last_checked: 2026-11-28T09:16:29+08:00
verdict_note: company-register.spec.js 引用 ../assets/test-files/sample.png，该目录含 sample.png，e2e 中 uploadAnonymous 与 busCode 040100 均存在。
---
- `sample.png` 是 `zhi2-web-admin/e2e/assets/test-files/` 中的 Playwright E2E 测试文件；`company-register.spec.js` 使用 `uploadAnonymous` 仅带 `busCode: '040100'`（无 `busId`），匿名上传。
- 当本地/E2E 环境共享文件服务时，后端 `listAppendixPackage` 将历史文件插入 `packages[].appendices` 中，导致页面回显；隔离文件服务，或清理 `CompanyRegisterSingleForm` 中由 `initAppendix` 加载的项。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->