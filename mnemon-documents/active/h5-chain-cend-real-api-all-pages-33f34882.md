---
id: "33f34882-1396-4c7e-a2e7-8b34a822c817"
title: "苏州租赁 H5：备案全流程真实接口对接进度（chain cend-real-api-all-pages）"
description: "Story1546 全页面对接后端备案接口的已落地项、待接续项、交接文档与关键 payload/DTO 对齐要点。"
status: "active"
created_at: "2026-12-11T05:07:24.344Z"
updated_at: "2026-12-11T05:07:24.344Z"
content_hash: "644330b5c3afaebb69bfc4c90ee4c5a476998f70a9fd228fc69ad02e9fe60196"
source_paths:
  - "src/pages/leaseContract/stepHouseInfo.vue"
  - "src/utils/leaseContractForm.js"
  - "src/pages/leaseContract/certificate.vue"
  - "src/pages/leaseContract/detailLeaser.vue"
  - "src/pages/leaseContract/detailTenantry.vue"
session_ids:
  - "mnemon-review-v1-f35e1f75-1262-48cb-a998-431383540dde"
memory_body_ids:
  []
---

# 备案全流程真实接口对接（进行中）

## 原始目标（会话摘要）
落实已批准的全链路真实接口对接：补全各填报步骤、附件提交与当事人页；成本达档位后按 session-handoff 交接 hop1。

## 已落地（含路径）
- **详情页**：`detailLeaser.vue` / `detailTenantry.vue` 走 `useLeaseContractDetail`；申请信息与驳回/证明按钮绑定接口字段。
- **房源步**：`src/pages/leaseContract/stepHouseInfo.vue` 接入 `verificationInfo` 与 `coOwner.list` / `coOwner.save`；核验展示区绑真实字段；`next` 保存共有人；`confirmSave` 暂存流程已接线（与 `buildPropertyDraftSavePayload` 等工具配合）。
- **工具层**：`src/utils/leaseContractForm.js` 扩展映射；字段名 `applicantType` 与后端 `LeaseContractSaveDto` 对齐（`buildPropertyDraftSavePayload` / `buildLeaseSavePayload` 使用 `applicantIdentity` / `applicantType`）。
- **产权核验参考**：`propertyVerify.vue` 已用 `buildPropertyDraftSavePayload`。
- **证明页 script**：`certificate.vue` 的 script 已接 `detail` + `certificate` API；`previewUrl` / `recordCode` 等来自接口。

## 路由与步骤映射（静态页 HTML → 小程序路径）
多处页面共用 `__routes` 表，例如：`stepHouseInfo` ↔ `PropertyInfoStep1.html`，`stepLeaser` ↔ `LeaseInfoStep2.html`，`stepTenantry` ↔ `PartiesInfoStep3.html`，`stepAnnex` ↔ `AttachmentStep4.html`。

## 后端 DTO 锚点（承租人）
`zhi3-presale/.../LeaseContractLesseeSaveDto.java`：个人/单位必填差异、`leaseContractId`、`lesseeType`、`name`、`idType`、`idNumber`、`phone` 等；单位需联系人/营业执照等，个人需学历/婚姻/身份证正反面等。

## 未完成（下一跳接续）
- `certificate.vue` **模板**仍为 base64 占位图（script 已接 API）。
- `stepLeaser` / `stepTenantry` / `stepAnnex` / `addPersonInfo` / `repeatRecord`：统一暂存、`submit` / `t_appendix` 等待接。
- **未跑** `npm run build:h5` 与 **agent-browser** 前端验证门。

## 交接与链式接续
- 交接文档：`D:\plan\苏州市区租赁一件事H5\HANDOFF-CHAIN-cend-real-api-all-pages-hop1-20261211-1305.md`
- `chain_id=cend-real-api-all-pages`，hop1；已 `schedule_create`（`new_once`）排程接续。
- 工作区：`D:\repository\苏州市区租赁一件事H5`；后端参考仓路径会话中曾用 `zhi3-presale`（worktree 须遵守用户指定，勿越界改他人 worktree）。

## 环境约束（会话内）
- 大范围 `grep` 路径失败时需走 `orchestrate {op:"full"}`，勿宿主直跑全仓检索（`ORCHESTRATION_REQUIRED`）。
- 相关既有文档：备案首页 mine 分页见 document id `6741d890-2ecd-40fc-a4b0-f21e2c5b0760`。
