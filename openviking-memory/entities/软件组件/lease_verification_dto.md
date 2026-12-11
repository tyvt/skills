# LeaseContractVerificationDto
`LeaseContractVerificationDto` 是租赁合同备案产权核验请求对象，位于 `zhi3-presale/.../contract/domain/LeaseContractVerificationDto.java`。

## 基础字段
- `administrativeArea`：行政区域，字典 `ECONOMIC_INSTITUTIONS_REGION` 值，后端转换为 regionCode。
- `obligeeCardType`：产权证类型，字典 `real_estate_certType`，0=不动产证、1=房产证。
- `obligeeCardNo`：产权证书编号。
- `idType`：产权人证件类型，字典 `document_type`。
- `idNumber`：产权人证件号码，不动产查验接口依据证件号码校验。

## 附加字段与职责
- `propertyOwner`：产权人姓名，使用 `@Schema(name="产权人姓名")`。
- `designPurpose`：房屋用途，录入页下拉选中值；三方实际用途为非住宅且误选住宅时按信息有误提示，独立核验接口不传该字段并一律按平台口径提示。
- 前端产权核验弹窗提交行政区域、产权证类型、产权证书编号、证件类型和证件号码；确认后调用不动产房产查验接口。
- 接口校验房屋存在且用途为住宅，通过后根据证件号码查出权利人姓名回显，并生成备案主数据与出租人数据（多权利人全部带入）返回主数据 ID；类注释说明不采集姓名以避免输入姓名与证件号不一致。
- 当前文件内容未包含 `applicantType` 或 `applyRole` 字段。

<!-- MEMORY_FIELDS
{
  "category": "软件组件",
  "name": "lease_verification_dto",
  "source_extraction_id": "d6c97dffe27b4f6aae10578b3a376882",
  "version": 1,
  "memory_type": "entities"
}
-->