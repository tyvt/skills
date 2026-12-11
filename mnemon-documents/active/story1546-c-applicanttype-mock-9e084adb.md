---
id: "9e084adb-766d-47c6-a8b3-fc48eade8680"
title: "Story1546 C端 applicantType 为空：根因、修复与 mock 洗库"
description: "C 端租赁备案列表 applicantType/applyDate 异常；H5 核验入参、后端 save 落库、cend worktree 与手工 backfill SQL。"
status: "active"
created_at: "2026-12-11T06:25:15.249Z"
updated_at: "2026-12-11T06:25:15.249Z"
content_hash: "6ab964db2d7c8db53dc1b48f3260f3bdd8d2f9bcd36662b179b8eb7371f7365a"
source_paths:
  - "src/utils/leaseContractForm.js"
  - "src/pages/leaseContract/propertyVerify.vue"
  - "zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/service/impl/LeaseContractServiceImpl.java"
  - "zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/domain/cend/CendMineItemVo.java"
  - "zhi3-presale/src/main/resources/liquibase/presale/dm/sql/changelog/V3.0.0-20261209-001.sql"
session_ids:
  - "mnemon-review-v1-66e4af6d-754b-4f70-b470-04829dcaab92"
memory_body_ids:
  []
---

# Story1546：C 端 `applicantType` 长期为 null

## 结论
用户已选出租人/承租人后，库表 **`APPLICANT_TYPE`** 应为 `1`/`2`，不应长期 `null`。大量 `null` 来自：**产权核验未带身份** + **C 端 `save()` 未写 `dto.applicantType`** + **历史 mock 建档** 叠加。

完整 C 端后端在独立 worktree：**`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`**（主仓 `dev` 无 `LeaseContractCendController`）。

## 库表
- 列：`ZHISHU_PRESALE.T_LEASE_CONTRACT.APPLICANT_TYPE`（`VARCHAR(2)`）
- Liquibase：`zhi3-presale/.../changelog/V3.0.0-20261209-001.sql`
- 实体字段：`applicantType`（`1` 出租人 / `2` 承租人）

## 根因（证据链）
1. **H5 核验**：`buildVerificationPayload` 原先只传三要素，`propertyRightVerification` 建档时无 `applicantType`。
2. **后端 save**：`LeaseContractServiceImpl.save`（cend）只更新租赁字段，**忽略** `dto.getApplicantType()`，前端 `buildApplicantTypePatch` 补写也落不进去。
3. **历史数据**：mock 核验、`HOUSE_ADDRESS LIKE '%(mock)%'` 等测试行未洗库前列表仍显示「—」。

## 已修复（会话 2026-12-11）
### H5（`苏州市区租赁一件事H5`）
- `src/utils/leaseContractForm.js`：`buildVerificationPayload(form, applicantType)` 非空时带 `applicantType`；`buildApplicantTypePatch` / `buildPropertyDraftSavePayload` 对齐 store 身份。
- `src/pages/leaseContract/propertyVerify.vue`：下一步与暂存走带身份的 payload；核验后 `persistApplicantTypeIfNeeded`。
- `npm run build`：**exit 0**。

### 后端 cend worktree
- `LeaseContractServiceImpl.save`：`dto.applicantType` 非空时 `updateById` 写入。
- `CendMineItemVo.applyDate`：`@JsonFormat("yyyy-MM-dd")`（列表日期，映射 `createTime`）。
- 手工洗库（**仅测试库**）：`liquibase/presale/dm/sql/manual/V3.0.0-20261211-backfill-applicant-type-mock.sql`（条件含 `%(mock)%`）。

## 部署与验证
1. 网关（会话提及 **9213**）须指向 **已部署 story1546-cend**（含 DDL + 新 jar）。
2. 重走：**选身份 → 产权核验下一步** → Network 查 `propertyRightVerification` / `save` 是否带 `applicantType`。
3. `/leaseContract/c/mine` 列表：`applicantType` 为 1/2，`applyDate` 为 `YYYY-MM-DD`。
4. Maven：cend 仓若 `common-utils/target` 路径编码报错，清 `target` 后重编（非本次 Java 语法问题）。

## 相关文档
- 全链路接口对接进度：`document id` **33f34882-1396-4c7e-a2e7-8b34a822c817**
- 备案首页 mine 分页：`document id` **6741d890-2ecd-40fc-a4b0-f21e2c5b0760**
