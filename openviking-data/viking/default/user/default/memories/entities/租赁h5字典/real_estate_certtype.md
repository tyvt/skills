# real_estate_certType 字典
real_estate_certType 是苏州市区租赁一件事H5产权核验页产证类型复用的系统字典。

## 字典值
- 权证类型字典共 2 项：0不动产权证、1房产证。
- 对应 `src\utils\leaseContractForm.js:21-24` CERT_TYPE_TO_OBLIGEE。
- 2026-12-12 核对：0/1 与 `CERT_TYPE_TO_OBLIGEE` 一致。
- label 以 DB 实值为准；`V3.0.0-20261012-001.sql:344-353` 注释「不动产证」勿照抄。

## 复用结论
- 该字典按核对结果走复用路径。
- 字典值定义须保持与既有映射一致。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5字典",
  "name": "real_estate_certtype",
  "source_extraction_id": "236f122116574f6384a6d87c0280d80b",
  "version": 1,
  "memory_type": "entities"
}
-->