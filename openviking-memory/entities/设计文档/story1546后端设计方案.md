# Story1546后端设计方案文档
`D:\repository\苏州市房地产检测V3后端仓库\story1546-后端设计方案.md` 记录 C 端租赁合同备案的表结构扩展、配置更新、复用范围与关系链。

## 表结构扩展
- `ZHISHU_PRESALE.T_LEASE_CONTRACT` 新增 `APPLICANT_USER_ID` BIGINT：C 端申请人 `SYS_CT_USER.USER_ID`；PC 端提交为空；统计四卡片与「我的备案申请」按此过滤。
- `APPLICANT_IDENTITY` VARCHAR(2)：1 出租人、2 承租人，列表展示为「身份标识」。
- `SOURCE_LEASE_CONTRACT_ID` BIGINT NULL：延续登记指向原已备案合同；提交时复用原记录全部信息，`SIGN_DATE` 置空。
- `CURRENT_STEP` VARCHAR(32)：暂存/驳回修改时所在步骤为 property/house/lease/party/attachment，用于「继续填写」定位。
- 子表按需扩展：`T_LEASE_CONTRACT_LESSEE` 已有 `ACADEMIC_DEGREE / MARITAL_STATUS / LICENSE_PIC / 证件正反面`，`T_LEASE_CONTRACT_LESSOR` 已有证照与证件字段；本需求暂无新增子表列必要，若核验带入字段超出当前列再在对应子表补列。

## 配置与数据更新
- `SYS_DICT_DATA.lease_contract_channel` 不扩展，C 端渠道沿用 `DICT_VALUE=2, DICT_LABEL=苏服办`；PC 审核列表按 `CHANNEL=2` 增筛选条件。
- `SYS_CT_USER_THIRD_OAUTH` 增 `OAUTH_TYPE=sufu` 映射（苏服办 openid → `USER_ID`）；实名带入取 `SYS_CT_USER_REAL_NAME` 已审核记录，姓名/证件号只读。
- `SYS_FLOW_CONFIG` 沿用 `BUS_CODE=zlhtba`；C 端与 PC 端共用同一 submit/approval 接口，无需新增流程定义；`SYS_FLOW_CONFIG` 到 `SYS_FLOW_TASK` 的关系按 `BUS_CODE=zlhtba` 一审。
- `T_APPENDIX_CONFIG` 沿用 `zlhtba` 四类必传配置（C 端四类与 PC 一致，无新增配置项），提交时对附件做四类必传校验。

## 直接复用
- 直接复用：`T_LEASE_CONTRACT_LESSOR`、`T_LEASE_CONTRACT_LESSEE`、`T_LEASE_CONTRACT_CO_OWNER`、`T_ATTACHMENT`、`SYS_FLOW_TASK`、`T_FILE_PREVIEW_REGISTRATION`（备案证明预览/下载）、`T_USER_MSG_DISPATCH`（短信通知）、`BdcVerificationClient`（产权核验）、`LeaseContractNoGenerator`（申请编号同 PC）。

## 关系链与统计
- ER 主链：`苏服办用户(SYS_CT_USER + sufu OAuth) → T_LEASE_CONTRACT(BIZ_STATE=0 暂存 / =1 提交后，APPLICANT_USER_ID 关联) → 子表(LESSOR/LESSEE/CO_OWNER) + 附件(T_ATTACHMENT) + 流程(SYS_FLOW_TASK) + 备案证明`。
- 子表关系：`T_LEASE_CONTRACT_LESSOR` 为出租方(核验带出)，`T_LEASE_CONTRACT_LESSEE` 为承租方(学历/婚姻)，`T_LEASE_CONTRACT_CO_OWNER` 为共有人。
- `T_LEASE_CONTRACT` 通过 `SOURCE_LEASE_CONTRACT_ID` 自关联延续登记；附件满足 `BUS_ID=LEASE_CONTRACT_ID, BUS_CODE=zlhtba(暂存/提交同一ID)`；流程任务满足 `DATA_ID=LEASE_CONTRACT_ID`。
- `T_LEASE_CONTRACT` 关联 `T_FILE_PREVIEW_REGISTRATION` 做备案证明查看/下载，关联 `T_USER_MSG_DISPATCH` 做短信通知；字典关联渠道为苏服办(2)、`LEASE_TYPE(整租=0)`。
- 统计四卡片按 `APPLICANT_USER_ID + BIZ_STATE/APPROVE_STATE` 聚合。


<!-- MEMORY_FIELDS
{
  "category": "设计文档",
  "name": "Story1546后端设计方案",
  "source_extraction_id": "bb74b6b79a8b426888427fd5cd2b760e",
  "version": 1,
  "memory_type": "entities"
}
-->