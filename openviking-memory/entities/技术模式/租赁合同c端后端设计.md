# 租赁合同C端备案后端设计
story1546 苏服办C端租赁合同备案沿用PC端接口的后端设计与DTO口径（苏州市房地产监测V3）。

## 请求对象与字段
- `LeaseContractVerificationDto`（产权核验请求）：administrativeArea（字典 ECONOMIC_INSTITUTIONS_REGION，后端转 regionCode）、obligeeCardType（字典 real_estate_certType，0=不动产证/1=房产证）、obligeeCardNo、propertyOwner、idType（字典 document_type）、idNumber、designPurpose（2026-12-01需求：录入页下拉 住宅/非住宅；独立核验接口不传，一律按平台口径提示）
- 产权核验不采集产权人姓名：查验接口只需证件号码无需姓名，避免输入姓名与证件号不一致；通过后按证件号码回显权利人姓名并生成备案主数据+出租人数据（多权利人全部带入）返回主数据ID
- `LeaseContractSaveDto`（信息备案保存）：房源信息由产权核验带出、后端已落库不接受前端覆盖，仅收租赁信息+附件；字段 leaseContractId、signDate、leaseStartDate、leaseEndDate（不传按开始日期+签订月数自动算）、leaseMouths(1-12)、monthlyRent、paymentMethodPay、paymentMethodLock、leaseType、rentalArea、remark、attachmentList（busCode=zlhtba）
- 禅道2555：出租方全量列表非null时整组替换（先按单据删再插），null=不涉及当事人保持兼容

## 业务口径
- C端与PC端共用 submit/approval 接口，BUS_CODE=zlhtba，无新增流程定义；T_APPENDIX_CONFIG 沿用 zlhtba 四类必传
- 状态口径（按 APPLICANT_USER_ID 过滤）：待提交 BIZ_STATE=0；审核中 BIZ_STATE=1 且 APPROVE_STATE∈(0,1)；已备案 APPROVE_STATE=2；已驳回 APPROVE_STATE∈(3,9)
- 暂存 `POST /leaseContract/save`：upsert 同一 LEASE_CONTRACT_ID，BIZ_STATE=0，保存 CURRENT_STEP 与各子表；`GET /leaseContract/mine` 回填；提交 `POST presale/leaseContract/submit` 校验四类附件、协议勾选、必填与字段间校验后生成合同编号推进流程
- 重复整租校验：OBLIGEE_CARD_NO 相同 + LEASE_TYPE=0 + 已有单据 LEASE_END_DATE>=本次 LEASE_START_DATE 且 BIZ_STATE∈(1,2)，命中返回「检测到重复备案」
- 已驳回在 APPROVE_STATE∈(3,9) 原记录回填按 CURRENT_STEP（默认房源信息）改后再提交；已备案延续登记复制原记录生成新单据，SOURCE_LEASE_CONTRACT_ID 指向原合同、SIGN_DATE 置空、落在租赁信息步骤

## 复用与归属
- 直接复用：T_LEASE_CONTRACT_LESSOR/LESSEE/CO_OWNER、T_ATTACHMENT、SYS_FLOW_TASK、T_FILE_PREVIEW_REGISTRATION、T_USER_MSG_DISPATCH、BdcVerificationClient、LeaseContractNoGenerator；C端用户体系 SYS_CT_USER + sufu OAuth，CHANNEL=苏服办(2)
- 来源：`D:/repository/苏州市房地产检测V3后端仓库/story1546-后端设计方案.md` 及 zhi3-presale 下 LeaseContractVerificationDto/LeaseContractSaveDto

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "租赁合同C端后端设计",
  "source_extraction_id": "7622b7ccd6b841a7a97734a4312382f5",
  "version": 1,
  "memory_type": "entities"
}
-->