# Story 1546 C端住房租赁个人备案后端方案
Story 1546 以现有 T_LEASE_CONTRACT 主链承载 C 端住房租赁个人备案，暂存即主表待提交单据，提交时统一校验。

## 范围与需求
- 禅道 Story 1546（http://zentao-biz.zhi.com/index.php?m=story&f=view&id=1546），spec id=1695，2026-12-08 评审版；代码快照为 dev 分支 61e3dc4a..3fa8caf0（已 pull）。
- 苏服办 App 新增「房屋租赁一件事」入口，统一身份认证免重复登录；首页含待提交/审核中/已备案/已驳回统计卡和「我的备案申请」倒序列表（地址、状态、身份标识、提交时间、租期）。
- 发起前选身份：出租人实名信息带入出租方并作为产权人参与核验；承租人带入承租方个人记录、出租方由产权核验带出；姓名与证件号只读，手机号可改并校验。
- 五步表单为产权核验、房源信息、租赁信息、双方信息、附件上传与协议勾选提交；产权核验含行政区域/产权证类型/证书编号/产权人姓名/证件类型/证件号，查无提示并拦截重复整租备案，房源只读回显且区分住宅/非住宅。
- 租赁信息含签订日期、起租日、月数、结束日自动算、月租金、支付方式、整租/合租、出租面积≤建筑面积、备注；双方信息中承租方个人需学历与婚姻状态；暂存位于五步顶栏并有确认弹窗，回到原步骤回填并提示，已备案可「延续登记」复用全部信息且合同签订日期置空，备案证明可查看/下载，PC 审核端展示提交数据并沿用/筛选「苏服办」渠道。

## 方案结论
- 不新增表：复用 ZHISHU_PRESALE.T_LEASE_CONTRACT 主链（房源/租赁/双方/附件/流程/备案证明），暂存为主表 BIZ_STATE=0 待提交单据，其他数据写入对应子表，字段不足在对应表扩展；渠道沿用字典「苏服办」，BIZ_STATE=1/2 为提交后有效单据。
- 暂存与正式备案共用 LEASE_CONTRACT_ID；再次暂存为 update 覆盖，不新增/删除；附件 BUS_ID 始终为该 ID；选择身份前不落库，选定身份后创建 BIZ_STATE=0 记录。
- 数据完整性（必填项、四类附件、协议勾选、字段间校验）只在提交备案申请接口统一校验，暂存阶段允许为空；提交将 BIZ_STATE 由 0 推进为 1，待提交计数归零且不清删数据。
- FlowableConstants：BIZ_STATE 0待提交/1已提交/2已备案/3终止；APPROVE_STATE 0待审/1审核中/2已备案/3驳回/4撤回/5撤销/9驳回至起点；不新增流程定义。
- ZHISHU_FLOWABLE.SYS_FLOW_CONFIG 中 BUS_CODE=zlhtba 指向 presale/leaseContract/submit 与 presale/leaseContract/approval，一审为区县审批，SYS_FLOW_TASK(BUS_CODE, DATA_ID, PROC_INS_ID, APPROVE_STATE) 复用。

## 现状证据
- T_LEASE_CONTRACT 已有 REGION_CODE、OBLIGEE_CARD_TYPE/NO、REAL_ESTATE_OWNERSHIP_CERT_NO、HOUSE_ADDRESS/AREA、DESIGN_PURPOSE、PROPERTY_OWNER、ID_TYPE/NO、SIGN_DATE、LEASE_START_DATE、LEASE_END_DATE、LEASE_MOUTHS、MONTHLY_RENT、PAYMENT_METHOD_PAY/LOCK、LEASE_TYPE、RENTAL_AREA、REMARK、RECORD_CERT_SITE、BDC_VERIFY_DATA/TIME、CHANNEL、APPROVE_STATE、BIZ_STATE、THE_STATE；无申请人用户ID、申请身份、草稿步骤、延续来源字段。
- T_LEASE_CONTRACT_LESSOR/LESSEE/CO_OWNER 双方信息齐备，LESSEE 已含 ACADEMIC_DEGREE、MARITAL_STATUS、LICENSE_PIC、证件正反面。
- COMMON_FRAMEWORK.SYS_DICT_DATA 中 lease_contract_channel 仅 0窗口/1苏住房/2苏服办，lease_type 为 0整租/1分租（原合租）/2集宿/3按床位（停用）。
- SYS_CT_USER/SYS_CT_USER_REAL_NAME/SYS_CT_USER_THIRD_OAUTH 已有 C 端实名与三方账号；OAUTH_TYPE 当前仅 wechat、无苏服办类型；SYS_CT_USER 已有 REAL_NAME/ID_TYPE/ID_NUMBER/PHONE/USER_EDUCATION。
- COMMON_FRAMEWORK.T_ATTACHMENT/T_APPENDIX_CONFIG 中 AttachmentBusCode.LEASE_CONTRACT_RECORD="zlhtba"，配置已有房产证、产权人身份证正反面、住房租赁合同、登记备案申请书四类必传；Dameng ALL_TABLES 无 draft/暂存类租赁表，T_LEASE_CONTRACT_CANCEL 仅为注销流程。

## 边界与所属
- 明确不做：单位承租方/出租方、统一社会信用代码字段（苏服办仅个人用户），管理端机构分流（租赁机构/经纪机构）；沿用个人权利人分支，原管理端接口保持不动，存量链路兼容。
- 本轮仅文档核对与方案更新，未改 Java 代码、未 build/test；C 端代码在 D:/repository/苏州市区租赁一件事H5 新写（当前空仓），按 9.2 清单实施后端配套调整。
- 所属仓库：苏州市房地产检测V3后端仓库；相关文件包括 story1546-后端设计方案.md 与 zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractController.java。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "story1546_backend_design",
  "source_extraction_id": "e3e886a7dbd64edeb37e7d378045468c",
  "version": 1,
  "memory_type": "entities"
}
-->