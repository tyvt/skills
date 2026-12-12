# Story1546后端设计方案文档
`D:\repository\苏州市房地产检测V3后端仓库\story1546-后端设计方案.md` 记录 C 端租赁合同备案的表结构、配置、复用与关系链。

## 表结构扩展
- `T_LEASE_CONTRACT` 新增 `APPLICANT_USER_ID` BIGINT（C端申请人=`SYS_CT_USER.USER_ID`，PC提交为空）与 `APPLICANT_IDENTITY` VARCHAR(2)（1出租人/2承租人，列表“身份标识”）；统计四卡片与「我的备案申请」按用户ID过滤。
- `SOURCE_LEASE_CONTRACT_ID` BIGINT NULL 指向原已备案合同：延续登记提交复用原记录全部信息，`SIGN_DATE` 置空，并自关联延续登记。
- `CURRENT_STEP` VARCHAR(32) 记录暂存/驳回修改步骤 property/house/lease/party/attachment，用于「继续填写」定位。
- 子表按需扩展：`T_LEASE_CONTRACT_LESSEE` 已有 `ACADEMIC_DEGREE / MARITAL_STATUS / LICENSE_PIC / 证件正反面`，`T_LEASE_CONTRACT_LESSOR` 已有证照与证件字段；暂无新增子表列必要，核验字段超列再补对应子表。

## 配置与数据更新
- `SYS_DICT_DATA.lease_contract_channel` 不扩展：C端 `DICT_VALUE=2,DICT_LABEL=苏服办`，PC审核按 `CHANNEL=2` 增筛选；`SYS_CT_USER_THIRD_OAUTH` 增 `OAUTH_TYPE=sufu` 映射苏服办 openid→`USER_ID`；实名取 `SYS_CT_USER_REAL_NAME` 已审核记录，姓名/证件号只读。
- `SYS_FLOW_CONFIG` 沿用 `BUS_CODE=zlhtba`；C/PC共用 submit/approval，无新增流程；配置→任务按该 code 一审。
- `T_APPENDIX_CONFIG` 沿用四类必传（C/PC一致无新增），提交校验四类。

## 直接复用
- 复用 `T_LEASE_CONTRACT_LESSOR`、`T_LEASE_CONTRACT_LESSEE`、`T_LEASE_CONTRACT_CO_OWNER`、`T_ATTACHMENT`、`SYS_FLOW_TASK`、`T_FILE_PREVIEW_REGISTRATION`、`T_USER_MSG_DISPATCH`、`BdcVerificationClient`（产权核验）、`LeaseContractNoGenerator`（申请编号规则同PC）。

## 关系链与统计
- 主链：苏服办用户（`SYS_CT_USER` + sufu OAuth）→`T_LEASE_CONTRACT`（`BIZ_STATE=0` 暂存/1提交，`APPLICANT_USER_ID` 关联）→子表（LESSOR/LESSEE/CO_OWNER）+`T_ATTACHMENT`+`SYS_FLOW_TASK`+备案证明。
- 子表关系：`T_LEASE_CONTRACT_LESSOR` 出租方（核验带出）、`T_LEASE_CONTRACT_LESSEE` 承租方（学历/婚姻）、`T_LEASE_CONTRACT_CO_OWNER` 共有人；附件满足 `BUS_ID=LEASE_CONTRACT_ID, BUS_CODE=zlhtba`（暂存/提交同一ID），流程任务满足 `DATA_ID=LEASE_CONTRACT_ID`。
- `T_LEASE_CONTRACT` 关联 `T_FILE_PREVIEW_REGISTRATION` 查看/下载备案证明，关联 `T_USER_MSG_DISPATCH` 短信通知；字典渠道苏服办（2）、`LEASE_TYPE` 整租=0；统计四卡片按 `APPLICANT_USER_ID+BIZ_STATE/APPROVE_STATE` 聚合。


<!-- MEMORY_FIELDS
{
  "category": "设计文档",
  "name": "Story1546后端设计方案",
  "source_extraction_id": "61a00aaf1df14483a17572bf30fe6f8e",
  "version": 7,
  "memory_type": "entities"
}
-->