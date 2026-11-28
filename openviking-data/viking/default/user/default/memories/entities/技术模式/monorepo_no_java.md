---
audit_status: valid
last_checked: 2026-11-28T10:29:18+08:00
verdict_note: zhi2-web-admin 无 .java 文件（0命中），saveLegalPersonInfo 仅在前端/E2E，符合描述。
---
# 前端Monorepo无Java后端代码
仓库 苏州市房地产监测V3 是一个前端Monorepo；子模块 zhi2-web-admin 不包含Java后端代码。

## 特性
- 仓库是前端Monorepo；zhi2-web-admin 没有Java后端源码
- saveLegalPersonInfo 和错误文本仅存在于前端调用层和E2E报告

## 验证与归属
- 所属项目：苏州市房地产监测V3
- 验证证据：extracted source=cursor project=苏州市房地产监测V3
- 来源会话：da1f55b0-ae33-4080-aba0-5b657c8f820e
- 验证证据: src=苏州市房地产监测V3/179.md
- 涉及文件: package.json, auth-helpers.js, idCard.js, Step2LegalPerson.vue, register-helpers.js, companyRegister.js, src/patterns/index.js, Step4Shareholders.vue
- 会话: da1f55b0-ae33-4080-aba0-5b657c8f820e; baseline: none

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "monorepo_no_java",
  "source_extraction_id": "637076c2ee6643d5b35f55f28e70f356",
  "version": 1,
  "memory_type": "entities"
}
-->