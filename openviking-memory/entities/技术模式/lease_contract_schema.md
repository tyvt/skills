# 租赁合同信息表结构
苏州市房地产监测V3 租赁合同信息表的字段、字典值、默认值与校验规则，来自前端对接文档。

## 编号与生成规则
- LEASE_CONTRACT_ID (PK, BIGINT, 非空)：租赁合同信息ID
- RECORD_CONTRACT_CODE：合同备案编号，备案通过时生成，如 ZLBA202610120001
- ENTRY_CONTRACT_CODE：合同录入编号，ZLLR+yyyyMMdd+4位流水，录入新增时生成
- COMPANY_RECORD_ID：企业档案ID，企业端提交时记录所属企业，窗口登记/个人端为空
- CONTRACT_AMOUNT：租金 = 月租金 × 合同签订月数，后端计算，前端无需传

## 字典与枚举值
- OBLIGEE_CARD_TYPE（字典 real_estate_certType）：0 不动产证、1 房产证；OBLIGEE_CARD_NO 为产权证书编号
- CHANNEL（字典 lease_contract_channel）：0 窗口登记、1 苏住房、2 苏服办，后台创建默认 0
- LEASE_TYPE（字典 lease_type）：0 整租、1 合租、2 集宿、3 按床位
- ADMINISTRATIVE_AREA：字典 ECONOMIC_INSTITUTIONS_REGION，前端下拉提交 dictValue，列表/详情据此渲染
- REGION_CODE：行政区划代码 320xxx，由 administrativeArea 字典值转换，供不动产查验接口入参；BUILDING_TYPE 字典 building_structure；ID_TYPE 字典 document_type

## 状态与校验规则
- APPROVE_STATE：0待审核/1审核中/2已完成/3已驳回/4已撤回/5已撤销
- BIZ_STATE：0待提交/1已提交/2已备案/3已终止，默认 '0'；THE_STATE 逻辑删除位非空默认 '0'
- HAS_CO_OWNER：是否有共有人（0无/1有）默认 '0'；录入页维护，有共有人时备案要件「共有人同意出租证明」必传
- LEASE_MOUTHS：合同签订月数 1-12；MONTHLY_RENT：月租金（元，保留2位小数，≥0）
- LEASE_END_DATE：不得早于租赁开始日期；RENTAL_AREA：出租面积 >0 且 ≤ 建筑面积；DESIGN_PURPOSE：须为住宅才可备案

## 备案与核验
- RECORD_CERT_SITE：备案证明文件相对路径，审核通过后按模板生成 PDF 并上传文件服务，失败为空
- BDC_VERIFY_DATA：提交备案时不动产查验接口原始返回 JSON（含 fwlist 房屋/cqrlist 权利人），供备案审核页产权校验比对
- BDC_VERIFY_TIME：提交备案时三方产权核验时间；RECORD_USER/RECORD_TIME 备案人/备案时间
- 租期与付款：SIGN_DATE 签订日期、LEASE_START_DATE/LEASE_END_DATE 租赁起止、PAYMENT_METHOD_PAY 付(月)、PAYMENT_METHOD_LOCK 押(月)
- 其余字段：REAL_ESTATE_OWNERSHIP_CERT_NO 房屋编号、HOUSE_ADDRESS 坐落、HOUSE_AREA 建筑面积、PROPERTY_OWNER 产权人、ID_NUMBER 证件号码、REMARK 备注、DEPT_ID 与 APPLICANT_TYPE（无备注）、CREATE/UPDATE_USER 及 CREATE/UPDATE_TIME 审计字段


<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_contract_schema",
  "source_extraction_id": "8350de4808814c72afe1a7230539d397",
  "version": 1,
  "memory_type": "entities"
}
-->