# stepTenantry 当事人动态渲染改造
苏州市区租赁一件事H5 的 src/pages/leaseContract/stepTenantry.vue 租赁合同当事人信息页面从静态稿改造为动态列表渲染的任务记录（2026-12-11）。

## 原始静态状态
- 当事人区为硬编码静态 HTML：承租方面板写死“李晓雨（个人）”、居民身份证 `320***********5678`、联系电话 `139****2233`；出租方面板写死“张*明（个人）”、居民身份证 `6527***********0416`、联系电话 `138****5678`。
- 模板中无 `lessor.`/`lessee.` 字段引用；确认按钮仅静态绑定 @click="next"；出租方面板 class 写死 hidden；tab 按钮 aria-selected 静态。
- script 中 `tab`（默认“承租方”）、`lessor`、`lessee` ref 仅为占位，未与模板数据打通。

## 改造进展（2026-12-11）
- script 改为从真实接口读取出租方/承租方列表，并对可能的分页返回结构做防御性解包。
- 承租方面板与出租方面板均改为 v-for 动态渲染当事人卡片。
- 修复 tab 切换：出租方面板不再写死 hidden，改为随当前页签切换显示。
- 2026-12-11 hop1 验收：tab 切换（含按钮 aria-selected）、新增按钮 kind 与暂存确认按钮均已修复；`confirmSave` 绑暂存，当事人列表接入 lessor/lessee.list（partyListQuery），动态数量显示 `(0)`、空态文案生效，Mock 已去除。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "stepTenantry_parties_dynamic",
  "source_extraction_id": "31e20579bb904de29f0acfa6c4051d90",
  "version": 2,
  "memory_type": "entities"
}
-->