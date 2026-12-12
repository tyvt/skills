# TZlRentalHouseApplication证件字段
`TZlRentalHouseApplication.java` 是租赁一件事V1后端租房申请领域对象，包含政治面貌、证件类型、证件号码及配偶证件类型相关字段。

## 文件位置
- 路径：`D:\repository\租赁一件事V1\zhishu-api\zhishu-api-system\src\main\java\com\zhishu\lease\api\domain\rental\TZlRentalHouseApplication.java`
- 2026-12-12 搜索输出显示该文件共 862 行，当前展示第 52-71 行。

## 字段与注解
- 第 53-54 行：`private String politicalStatus;`，`@ApiModelProperty(value = "政治面貌")`。
- 第 59-61 行：`private String certType;`，`@ApiModelProperty(value = "证件类型")`，`@Excel(name = "证件类型", dictType = "CERT_TYPE")`。
- 第 66-68 行：`private String certNo;`，`@ApiModelProperty(value = "证件号码")`，`@Excel(name = "证件号码")`。
- 第 70-71 行开始「民族」字段注释，但未展示具体字段名。
- 第 274 行grep定位 `private Long spouseCertType;`。

## 访问器与拼接
- 第 391-392 行：`public String getCertType()` 返回 `certType`。
- 第 395-396 行：`setCertType(String certType)` 写入 `this.certType = certType`。
- 第 647-648 行：`public Long getSpouseCertType()` 返回 `spouseCertType`。
- 第 651-652 行：`setSpouseCertType(Long spouseCertType)` 写入 `this.spouseCertType = spouseCertType`。
- 第 807 行 `.append("certType", getCertType())`；第 851 行 `.append("spouseCertType", getSpouseCertType())`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "rental_house_application",
  "source_extraction_id": "5381f6420cb74099a81ff16d52ad2272",
  "version": 1,
  "memory_type": "entities"
}
-->