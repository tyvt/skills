# 租赁合同备案前端文档对齐
苏州市房地产监测V3 将租赁合同备案前端逻辑与“租赁合同备案-前端对接文档”对齐。

## 产权核验与列表字段
- 提交逻辑改用 administrativeArea 配合 ECONOMIC_INSTITUTIONS_REGION 字典值，替代 RD 系列 regionCode。
- 下拉项排除“全部”筛选项，dictValue = 0。
- 工业园区证书示意图仍按“工业园区”切换，字典值为 9。
- 列表和详情中的行政区优先使用 administrativeArea 加字典渲染，字段缺失时回退到 regionCode。
- 租赁信息只以 monthlyRent 发送月租金，不再发送 contractAmount。

## 出租方与承租方子表
- 列表和凭证展示读取 lessorType / lesseeType，同时兼容旧 partyType。
- 保存数据只发送接口字段，并移除额外的 partyType。

## 常量与集成
- leaseContractConstants.js 已更新行政区字典、工业园区常量和 filterAdministrativeAreaOptions。
- E2E mock 与断言已改为检查工业园区 administrativeArea: '9' 及类似值。

## 校验与归属
- 审计状态有效，最后检查时间为 2026-11-28T00:45:04+08:00。
- 检查发现 companyCancel.js-6/11/20 使用 administrativeArea 加 ECONOMIC_INSTITUTIONS_REGION 字典，与约定一致。
- 验证证据为 source=cursor、project=苏州市房地产监测V3。
- 涉及文件：leaseContractConstants.js、PropertyVerifyDialog.vue、index.vue、detail.vue、PartyTable.vue、PartyDialog.vue、lease-contract-mocks.js、lease-contract-real-api-flow.spec.js 与接口文档。
- 项目为苏州市房地产监测V3，源会话 ID 为 6631c584-2e4d-4124-840c-3e4918698ae7，代码基线为 none。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_doc_align",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "version": 3,
  "memory_type": "entities"
}
-->