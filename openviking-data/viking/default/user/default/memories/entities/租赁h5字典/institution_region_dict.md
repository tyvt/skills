# ECONOMIC_INSTITUTIONS_REGION 字典
ECONOMIC_INSTITUTIONS_REGION 是苏州市区租赁一件事H5产权核验页行政区域复用的系统字典。

## 字典值
- 经纪机构-行政区域字典共 11 项：0全部、1张家港市、2常熟市、3太仓市、4昆山市、5吴江区、6吴中区、7相城区、8姑苏区、9苏州工业园区、10苏州高新区。
- 对应 `src\utils\leaseContractForm.js:6-19` REGION_LABEL_TO_DICT。
- 2026-12-12 核对：1–10 与后端 `LeaseContractRegionEnum` 逐项一致。
- 2026-12-12 决策：下拉排除「全部」。

## 复用结论
- 该字典按核对结果走复用路径。
- 字典值定义须保持与既有映射一致。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5字典",
  "name": "institution_region_dict",
  "source_extraction_id": "236f122116574f6384a6d87c0280d80b",
  "version": 1,
  "memory_type": "entities"
}
-->