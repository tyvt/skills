# LeaseContractServiceImpl
`LeaseContractServiceImpl` 负责租赁合同备案保存、直建、覆盖、校验与查询详情逻辑。

## 保存与直建
- 路径 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\service\impl\LeaseContractServiceImpl.java`；`save(LeaseContractSaveDto)` 事务执行，要求 `leaseContractId` 非空且主数据存在；仅 `BIZ_STATE=PENDING_SUBMIT` 或 `APPROVE_STATE=REJECT` 可编辑，否则抛“当前状态不可编辑”。
- 保存前执行 `validateSaveDto` 与 `checkAttachmentsComplete(..., AttachmentBusCode.LEASE_CONTRACT_ENTRY)`；`leaseEndDate` 为空时按 `calcLeaseEndDate(leaseStartDate, leaseMouths)` 计算，规则为开始日期+月数-1天。
- 主表仅更新租赁信息；房源信息由产权核验带出、不接受前端覆盖。`monthlyRent`、`rentalArea`、`contractAmount` 经 `scale2`，合同金额=月租金×签订月数，前端无需传 `contractAmount`。
- 2026-12-12 发现保存校验后还有 `scale2(monthlyRent.multiply)`（`:755`，空值会 NPE）和要件校验（`:741`），产权步暂存会在多处被拦。
- `directCreate(LeaseContractDirectCreateDto)` 依次执行三方产权核验建档、手动房源信息覆盖、挂载新上传要件、复用 `save` 写入租赁信息、共有人整组落库（空列表=无共有人，主表 `HAS_CO_OWNER=0`）。

## 覆盖与兼容
- `applyManualHouseOverride` 在租赁信息保存前覆盖非空的 `houseAddress`（trim）、`houseArea`（必须>0）、`designPurpose`（trim）和产权人姓名；覆盖后房源字段必填，房屋用途必须为住宅类，非住宅不允许保存，“出租面积≤建筑面积”使用最终值校验。
- 源码注明自 2026-12-01 起录入页不再采集房屋结构（三方亦不提供，库值恒空），字段与覆盖逻辑仅为接口兼容保留。

## 校验提示与查询
- `validateSaveDto` 要求 `signDate`、`leaseStartDate`，且 `leaseEndDate` 不得早于 `leaseStartDate`。
- 产权/保存校验提示包括：请求参数不能为空、请选择行政区域/产权证类型/产权人证件类型、请输入产权证书编号/产权人证件号码、房源不存在请输入正确产权信息、非住宅不予提交、本平台仅供住宅类房屋办理租赁合同备案、建筑面积必须大于0、房屋坐落/产权人姓名不能为空、请选择房屋用途、租赁合同信息ID不能为空、请先完成产权核验、备案主数据不存在、当前状态不可编辑。
- 产权核验异常提示包括核验数据解析失败/为空/无房屋信息；延续登记要求来源单据和来源合同存在且仅已备案合同可办理，要件复制失败会抛异常；住房租赁机构仅允许维护一条出租方信息。
- 查询按 `signDateBegin`/`signDateEnd` 过滤 `signDate`，详情 VO 回填 `signDate`；备案单据不存在等业务校验会在详情/提交链路中抛出。

## 附件校验
- `checkAttachmentsComplete(leaseContractId, busCode)` 按注册 `busCode` 查必填要件附件数；未配置要件时不校验；仅 `isRequired=YES` 的配置参与计数，调用 `countByAppendixConfigIdAndBusIdAndBusCode`，数量为 null 或≤0时抛“缺少要件：”+配置名称。
- 注释标明受托人专属件仅受托人场景校验；提交备案前附件校验使用 `busCode=LEASE_CONTRACT_RECORD`。
- 必传规则：登记备案申请书 `zlhtba_djbasqs` 恒必传；资产管理委托书 `zlhtba_zcglwts` 仅租赁机构（`organType=lease`）单据必传；共有人同意出租证明 `zlhtba_gyrtyczzm` 在“是否有共有人=有”时必传（禅道2555改口径，原为出租方数量大于1）。
- 要件是否必传由业务规则与附件配置的“是否必填”共同决定。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁备案C端技术",
  "name": "lease_contract_service",
  "source_extraction_id": "61a00aaf1df14483a17572bf30fe6f8e",
  "version": 1,
  "memory_type": "entities"
}
-->