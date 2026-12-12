# 出租方保存DTO
LeaseContractLessorSaveDto 是 Story1546 租赁合同备案 C 端出租方保存对象 DTO，@date 2026-10-12，用于出租方当事人的新增与编辑。

## 身份与证件字段
- leaseContractId 新增时必填，leaseContractLessorId 编辑时回传。
- lessorType 字典 lessor_type：0个人、1单位；idType 证件类型字典 document_type，单位默认 08统一社会信用代码。

## 必填校验
- 单位必填：出租方名称、统一社会信用代码、联系人、联系电话、营业执照。
- 个人必填：出租方名称、性别、证件类型、证件号码、联系电话、身份证正面、身份证反面。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "出租方保存DTO",
  "source_extraction_id": "57ea89aa1c624119912d29d0ad5d44d4",
  "version": 1,
  "memory_type": "entities"
}
-->