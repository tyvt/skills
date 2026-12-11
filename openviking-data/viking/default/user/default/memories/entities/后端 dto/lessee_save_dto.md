# LeaseContractLesseeSaveDto 承租人保存对象
这是 Story1546 后端 `leaseContract/lessee/domain/LeaseContractLesseeSaveDto.java` 定义的承租人保存 DTO。

## 来源
- 文件路径 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/lessee/domain/LeaseContractLesseeSaveDto.java`。
- 作者 zhishu，日期 2026-10-12。
- 2026-12-11 作为 Story1546 租赁 H5 后端联调参考被记录。

## 字段
- `leaseContractId`：租赁合同信息ID，新增必填；`leaseContractLesseeId`：承租人详情ID，编辑回传。
- `lesseeType`：字典 `lessee_type`，0=个人、1=单位；`sex`：字典 `sex`，个人必填。
- `name`：承租房名称；`idNumber`：统一社会信用代码/证件号码。
- `idType`：字典 `document_type`，单位默认 08 统一社会信用代码。

## 必填注释
- 单位必填承租房名称、统一社会信用代码、联系人、联系电话、营业执照。
- 个人必填承租房名称、性别、证件类型、证件号码、联系电话、学历、毕业院校、婚姻状态、身份证正面、身份证反面。

## 关联
- 关联项目见 `story1546_lease_h5`。


<!-- MEMORY_FIELDS
{
  "category": "后端 DTO",
  "name": "lessee_save_dto",
  "source_extraction_id": "7afdf53ae4ba49af9a5b2c817966feb1",
  "version": 1,
  "memory_type": "entities"
}
-->