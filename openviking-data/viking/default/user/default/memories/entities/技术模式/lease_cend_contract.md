# 租赁合同备案接口约定
租赁合同备案 C 端与后端关于申请身份、产权核验、保存和我的列表的字段约定。

## 字段约定
- ZHISHU_PRESALE.T_LEASE_CONTRACT 的 V3.0.0-20261209-001.sql 变更新增 APPLICANT_TYPE VARCHAR(2 CHAR)，注释为“申请身份(1 出租人/2 承租人,C端个人用户发起身份)”。
- applicantType 取值为 1 出租人、2 承租人；H5 normalizeApplicantType 仅接受字符串 '1' 或 '2'，其他值归一化为空。
- LeaseContractCendController.currentUserId 未登录返回 null，登录时取 LoginInfo.userId；propertyRightVerification 与 save 会把 applicantUserId 注入 DTO。
- propertyRightVerification 建档时写入 applicantType、applicantUserId，并设置 channel=WINDOW、bizState=PENDING_SUBMIT、entryContractCode=noGenerator.generateEntryContractCode() 生成的 ZLLR+yyyyMMdd+4位流水。
- save 路径包含 applicantType 更新；CendMineItemVo 在“我的备案”列表返回 applicantType。

## 核验规则
- propertyRightVerification 调外部 BDC 接口后取 fwlist 第一条房源；house.sjyt 写入 designPurpose，house.zl 写入 houseAddress，house.fzmj 写入 houseArea，house.fwbm 写入 realEstateOwnershipCertNo。
- 当 house.sjyt 为空或不含 REQUIRED_DESIGN_PURPOSE 时，若 dto.designPurpose 为住宅用途则提示“房屋用途信息有误，该房源实际为非住宅，不予提交”，否则提示“本平台仅供住宅类房屋办理租赁合同备案”。
- 当前实现固定个人权利人分支，不校验房屋归属发起人；查封校验仍是 TODO，已抵押校验代码处于注释状态。
- loginByTicket 是桩实现：票据校验、建/找本地用户与 TokenService.createToken 待凭据到位后补。

## 我的列表
- mine 列表四态口径与 CendController.statusLabel 一致，优先级为已备案 > 已驳回 > 审核中 > 待提交。
- 已备案口径为 bizState=2 或 approveState=2；已驳回口径为 approveState 在 3-9 且 bizState 不为 2 或为空；审核中口径为 bizState=1 且 approveState 为空或不在 2-9；待提交为总数减去前三类。
- CendMineItemVo 条目返回 leaseContractId、houseAddress、statusLabel、applicantType、applyDate=createTime、leasePeriod=leaseMouths 个月和 recordContractCode。
- mineBaseWrapper 接收 applicantUserId 与 bizState；在 applicantUserId 非空时按 applicantUserId 过滤。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_cend_contract",
  "source_extraction_id": "111d9d87089343af91d284808e12f76e",
  "version": 1,
  "memory_type": "entities"
}
-->