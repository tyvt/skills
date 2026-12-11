# 租赁合同备案保存对象DTO
Story1546 租赁合同备案 C 端保存相关 DTO 的字段与校验约定，包括主保存对象 LeaseContractSaveDto、出租方 LeaseContractLessorSaveDto 与承租方 LeaseContractLesseeSaveDto。

## LeaseContractSaveDto
- @date 2026-10-12；房源信息由产权核验带出且不接受前端覆盖，仅接收租赁信息与附件，出租人/承租人通过独立子表接口操作。
- applicantType 为申请身份（1 出租人/2 承租人，Story1546 C端苏服办个人用户发起身份）；applicantUserId 由后端 currentUserId() 注入、前端无需传；leaseContractId 为产权核验通过后返回的主数据 ID。
- 租赁字段：signDate、leaseStartDate、leaseEndDate（不传则按租赁开始日期+合同签订月数自动计算）、leaseMouths（1-12）、monthlyRent（≥0，保留 2 位小数）、paymentMethodPay/paymentMethodLock（付/押月数）、remark 备注。
- leaseType 字典 lease_type：0整租、1分租(原合租)、2集宿、3按床位（后两者已停用，仅兼容历史数据）；rentalArea>0 且≤建筑面积、保留 2 位小数。
- attachmentList 为房产证/产权人身份证正反面/住房租赁合同/其他材料的附件 ID，前端先调 t_appendix 上传拿 appendixIds 再随单据提交，busCode=zlhtba。
- lessorList/lesseeList 为页面本地编辑的全量列表（禅道2555），非 null 时后端整组替换（先删该单据下当事人再插入），null 表示不涉及当事人、保持兼容。

## LeaseContractLessorSaveDto
- @date 2026-10-12；leaseContractId 新增时必填，leaseContractLessorId 编辑时回传。
- lessorType 字典 lessor_type：0个人、1单位；idType 证件类型字典 document_type，单位默认 08统一社会信用代码。
- 单位必填：出租方名称、统一社会信用代码、联系人、联系电话、营业执照。
- 个人必填：出租方名称、性别、证件类型、证件号码、联系电话、身份证正面、身份证反面。

## LeaseContractLesseeSaveDto
- @date 2026-10-12（src/main/java/com/zhishu/presale/leaseContract/lessee/domain/LeaseContractLesseeSaveDto.java）；leaseContractId 新增时必填，leaseContractLesseeId 编辑时回传。
- lesseeType 字典 lessee_type：0个人、1单位；name 承租房名称/承租方姓名必填。
- idType 证件类型字典 document_type，单位默认 08统一社会信用代码；idNumber 统一社会信用代码/证件号码；phone 联系电话必填。
- sex 字典 sex、academicDegree 学历字典 education 为个人必填；contactPerson 联系人为单位必填。
- 单位必填：承租房名称、统一社会信用代码、联系人、联系电话、营业执照；个人必填：承租房名称、性别、证件类型、证件号码、联系电话、学历、毕业院校、婚姻状态、身份证正面、身份证反面。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "租赁合同备案保存对象DTO",
  "source_extraction_id": "c1a1bfa7b9734212a06e5615d12a91ce",
  "version": 2,
  "memory_type": "entities"
}
-->