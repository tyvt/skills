# 承租方保存DTO
LeaseContractLesseeSaveDto 是 Story1546 租赁合同备案 C 端承租方保存对象 DTO，@date 2026-10-12（src/main/java/com/zhishu/presale/leaseContract/lessee/domain/LeaseContractLesseeSaveDto.java），用于承租方当事人的新增与编辑。

## 身份与证件字段
- leaseContractId 新增时必填，leaseContractLesseeId 编辑时回传。
- lesseeType 字典 lessee_type：0个人、1单位；name 承租房名称/承租方姓名必填。
- idType 证件类型字典 document_type，单位默认 08统一社会信用代码；idNumber 统一社会信用代码/证件号码；phone 联系电话必填。

## 必填校验
- sex 字典 sex、academicDegree 学历字典 education 为个人必填；contactPerson 联系人为单位必填。
- 单位必填：承租房名称、统一社会信用代码、联系人、联系电话、营业执照；个人必填：承租房名称、性别、证件类型、证件号码、联系电话、学历、毕业院校、婚姻状态、身份证正面、身份证反面。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "承租方保存DTO",
  "source_extraction_id": "57ea89aa1c624119912d29d0ad5d44d4",
  "version": 1,
  "memory_type": "entities"
}
-->