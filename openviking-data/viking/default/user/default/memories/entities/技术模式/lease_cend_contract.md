# 租赁合同备案接口约定
租赁合同备案 C 端与后端关于申请身份、产权核验、保存和「我的列表」的字段约定。

## 字段约定
- `V3.0.0-20261209-001.sql` 给 `ZHISHU_PRESALE.T_LEASE_CONTRACT` 新增 `APPLICANT_TYPE VARCHAR(2 CHAR)`，注释“申请身份(1出租人/2承租人,C端个人用户发起身份)”；H5 `normalizeApplicantType` 仅接受 `'1'`/`'2'`，其他为空。
- `LeaseContractCendController.currentUserId` 未登录返回 null，登录取 `LoginInfo.userId`；`propertyRightVerification`、`save` 注入 `applicantUserId`。
- `propertyRightVerification` 建档写 `applicantType`、`applicantUserId`、`channel=WINDOW`、`bizState=PENDING_SUBMIT`；`entryContractCode=noGenerator.generateEntryContractCode()` 生成 `ZLLR+yyyyMMdd+4位流水`。
- `save` 含 `applicantType` 更新；`CendMineItemVo` 在「我的备案」返回 `applicantType`。

## 核验规则
- `propertyRightVerification` 调外部 BDC 后取 `fwlist` 第一条：映射 `house.sjyt→designPurpose`、`house.zl→houseAddress`、`house.fzmj→houseArea`、`house.fwbm→realEstateOwnershipCertNo`。
- `house.sjyt` 为空或不含 `REQUIRED_DESIGN_PURPOSE` 时：`dto.designPurpose` 为住宅用途提示“房屋用途信息有误，该房源实际为非住宅，不予提交”，否则提示“本平台仅供住宅类房屋办理租赁合同备案”。
- 当前固定个人权利人分支，不校验房屋归属发起人；查封校验 TODO；已抵押校验代码注释状态。
- `loginByTicket` 仍是桩：票据校验、建/找本地用户、`TokenService.createToken` 待凭据到位后补。

## 我的列表
- `mine` 四态口径同 `CendController.statusLabel`，优先级已备案>已驳回>审核中>待提交；已备案=`bizState=2` 或 `applyState=2`；已驳回=`approveState` 3-9 且 `bizState` 非2或为空；审核中=`bizState=1` 且 `approveState` 为空或不在2-9；待提交=总数减前三类。
- `CendMineItemVo` 返回 `leaseContractId`、`houseAddress`、`statusLabel`、`applicantType`、`applyDate=createTime`、`leasePeriod=leaseMouths 个月`、`recordContractCode`。
- `mineBaseWrapper` 在 `applicantUserId` 为空时不加过滤而返回全库，导致 `applicant_user_id` 与 `applicantType` 均空的窗口登记单据漏进 C 端「我的备案」；根因是查询兜底策略而非数据，补 `applicantType` 无效。
- 2026-12-11 用户明确 C 端隔离按登录用户 ID 写 `applicant_user_id` 并据此过滤，拒绝把 `applicantType` 当过滤条件或把 NULL 补成 1；后端已实现 save 写字段、mine 取登录态、wrapper 等值过滤；无登录用户时兜底须空列表/401，不能全库。


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_cend_contract",
  "source_extraction_id": "5381f6420cb74099a81ff16d52ad2272",
  "version": 5,
  "memory_type": "entities"
}
-->