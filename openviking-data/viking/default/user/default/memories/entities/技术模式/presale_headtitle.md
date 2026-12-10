# presale headtitle（实体记录）

---
audit_status: valid
last_checked: 2026-11-28T04:17:55+08:00
verdict_note: 苏州市房地产监测V3 有 HeadTitle 组件文档及 CashsaleDetail/PermitInfoPanel 引用，与 HeadTitle 集成描述一致
---
# presale_headtitle
预售详情页集成了 `HeadTitle`，统一了样式并去除了 苏州市房地产监测V3 项目中的重复内容。
## 变更
- `CashsaleDetail.vue` 和 `permit/components/detail.vue` 通过 `HeadTitle` 显示申请编号/状态/创建时间
- `CashsaleInfoPanel.vue` 和 `PermitInfoPanel.vue` 在查看模式下添加了 `Headline`
- `DetailTemplate` 移除了顶栏中的重复字段；标题行对齐到 56px
## 文件
- HeadTitle/index.vue, CashsaleDetail.vue, permit/components/detail.vue, CashsaleInfoPanel.vue, DeveloperBasicInfoDetail.vue, pubVerificationReceipts/detail.vue, autonomy/record/components/detail.vue, PermitPlanPanel.vue
## 验证
- 来源: 苏州市房地产监测V3/053.md; 会话: 36af5c21-311a-4501-8279-0576fa11d22e

## 验证与归属
- 所属项目：苏州市房地产监测V3
- 验证证据：extracted source=cursor project=苏州市房地产监测V3
- 来源会话：36af5c21-311a-4501-8279-0576fa11d22e

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "presale_headtitle",
  "source_extraction_id": "ecf2b490657f45b9bed88b23d9e2450a",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "presale_headtitle",
  "source_extraction_id": "ecf2b490657f45b9bed88b23d9e2450a",
  "version": 1,
  "memory_type": "entities"
}
-->