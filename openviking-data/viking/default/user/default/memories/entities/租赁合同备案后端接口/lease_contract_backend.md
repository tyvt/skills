# 租赁合同备案后端接口（zhi3-presale）
苏州市房地产检测 V3 后端仓库 zhi3-presale 模块中租赁合同备案（story1546）的接口、产权核验、行政区域枚举与数据库设计。

## 接口与暂存流程
- LeaseContractController：`POST /leaseContract/propertyRightVerification`（`@Validated LeaseContractVerificationDto` → `JsonResult<Long>`，调用 `leaseContractService.propertyRightVerification`），原接口保留用于存量链路兼容；`POST /leaseContract/save`（LeaseContractSaveDto → `save`）；`POST /leaseContract/extensionSave`（LeaseContractExtensionSaveDto → `extensionSave`），独立接口不复用 save，因延续登记没有产权核验建档环节。
- 2026-12-11 前端计划对接 C 端保存接口 `POST /leaseContract/c/save`，并修正核验接口入参与返回 id 处理。
- `CURRENT_STEP` 取值为 property/house/lease/party/attachment，用于暂存/驳回修改时「继续填写」定位。
- 暂存：`POST /leaseContract/save` upsert 同一 `LEASE_CONTRACT_ID`，`BIZ_STATE=0`，保存 `CURRENT_STEP` 与各子表数据；`GET /leaseContract/mine` 回填；不做删除/清理，提交时 `BIZ_STATE` 由 0→1，待提交计数自然归零。
- 已驳回修改：在 `APPROVE_STATE∈(3,9)` 的原记录上回填，按 `CURRENT_STEP`（默认房源信息步骤）修改后再提交；已备案延续登记：复制原正式记录生成新单据，`SOURCE_LEASE_CONTRACT_ID` 指向原合同，`SIGN_DATE` 置空，落在租赁信息步骤。

## 产权核验逻辑
- `propertyRightVerification` 校验 dto 非空及 administrativeArea、obligeeCardType、obligeeCardNo、idType、idNumber；`convertAdministrativeArea` 将 ECONOMIC_INSTITUTIONS_REGION 字典值转为 regionCode(320xxx)+bdcCode(RD系列)。
- 调用 `bdcVerificationClient.verify(bdcCode, obligeeCardNo, idNumber)`，校验依据为不动产区域编码RD+产权证书编号+权利人证件号码；房屋不存在抛“该房源信息不存在,请输入正确的产权信息”，非住宅抛“该房源为非住宅,不可申请备案”，已抵押(sfdy=1)抛“该房源已办理抵押,不可申请备案”。
- 成功时主表落接口带出的房源信息，并落产权人与出租人数据，返回主数据ID。
- 产权人/出租方来源按当前操作机构（`T_COMPANY_RECORD.ORGAN_TYPE`）区分：租赁机构(lease)——产权人取机构名称、证件类型固定 `08`(统一社会信用代码)、证件号取机构统一社会信用代码，不使用接口权利人，出租人表固定落一条“单位”类型；经纪机构(agency)——产权人取接口权利人中证件号码匹配入参的那条(qlrmc/qlrzjlx/qlrzjh，未匹配取首个)，出租人表落全部接口权利人数据(个人)。
- 服务注入 `DataScopeHelperService`、`RemoteDeptService`、`LeaseContractCoOwnerService`（共有人整组替换，禅道2555）。

## 行政区域枚举 LeaseContractRegionEnum
- 字典 ECONOMIC_INSTITUTIONS_REGION，@author zhishu、@date 2026-10-12；承载 dictLabel、regionCode(320xxx，落 region_code)、bdcCode(RD系列，不动产接口 qy 入参)、deptId、sealOrg（备案证明盖章机关全称，2026-11-23 按客户十板块口径新增，部分后缀非“住房和城乡建设局”）；`getByDictValue` 按字典值查找。
- 枚举值(dictValue/标签/regionCode/bdcCode/deptId/sealOrg)：ALL(0/全部/320500/RD001/null/"")、ZJG(1/张家港市/320582/RD001/93504/张家港市住房和城乡建设局)、CS(2/常熟市/320581/RD001/93503/常熟市住房和城乡建设局)、TC(3/太仓市/320585/RD001/93506/太仓市住房和城乡建设局)、KS(4/昆山市/320583/RD001/93505/昆山市住房和城乡建设局)、WJ(5/吴江区/320509/RD008/93501/苏州市吴江区住房和城乡建设局)、WZ(6/吴中区/320506/RD003/93498/苏州市吴中区住房和城乡建设局)、XCQ(7/相城区/320507/RD004/93499/苏州市相城区住房和城乡建设局)、GSQ(8/姑苏区/320508/RD001/93500/苏州市姑苏区住房和建设委员会)、SZGYYQ(9/苏州工业园区/320571/RD002/93502/苏州工业园区规划建设委员会)、SZGXQ(10/苏州高新区/320505/RD005/93497/苏州高新区住房和建设局)。

## 数据库与配置设计（story1546-后端设计方案.md）
- `T_LEASE_CONTRACT` 新增列：`APPLICANT_USER_ID`(BIGINT，C端申请人 SYS_CT_USER.USER_ID，PC端为空，统计四卡片与「我的备案申请」按此过滤)、`APPLICANT_IDENTITY`(VARCHAR(2)，1出租人/2承租人→列表「身份标识」)、`SOURCE_LEASE_CONTRACT_ID`(BIGINT NULL，延续登记指向原已备案合同，提交时复用原记录全部信息、SIGN_DATE 置空)、`CURRENT_STEP`(VARCHAR(32))。
- 子表暂不新增列：T_LEASE_CONTRACT_LESSEE 已有 ACADEMIC_DEGREE/MARITAL_STATUS/LICENSE_PIC/证件正反面；T_LEASE_CONTRACT_LESSOR 已有证照与证件字段；若核验带入字段超出当前列再补。
- 配置：`SYS_DICT_DATA.lease_contract_channel` 不扩展，C端沿用 DICT_VALUE=2/DICT_LABEL=苏服办，PC审核列表按 CHANNEL=2 筛选；`SYS_CT_USER_THIRD_OAUTH` 增 OAUTH_TYPE=sufu（苏服办 openid→USER_ID），实名带入取 SYS_CT_USER_REAL_NAME 已审核记录；`SYS_FLOW_CONFIG` 沿用 BUS_CODE=zlhtba，C端与PC端共用同一 submit/approval 接口、无需新增流程；`T_APPENDIX_CONFIG` 沿用 zlhtba 四类必传配置。
- 直接复用（零改动）：T_LEASE_CONTRACT_LESSOR、T_LEASE_CONTRACT_LESSEE、T_LEASE_CONTRACT_CO_OWNER、T_ATTACHMENT、SYS_FLOW_TASK、T_FILE_PREVIEW_REGISTRATION（备案证明预览/下载）、T_USER_MSG_DISPATCH（短信通知）、BdcVerificationClient（产权核验）、LeaseContractNoGenerator（申请编号同PC）。


<!-- MEMORY_FIELDS
{
  "category": "租赁合同备案后端接口",
  "name": "lease_contract_backend",
  "source_extraction_id": "0d051b5134e946f3915857cd2bba9cc4",
  "version": 1,
  "memory_type": "entities"
}
-->