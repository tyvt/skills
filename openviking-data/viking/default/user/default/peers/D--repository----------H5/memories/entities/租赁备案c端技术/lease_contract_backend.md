# 租赁合同备案后端核心文件
Story1546-cend 工作树 `zhi3-presale` 模块的租赁合同备案后端核心类文件索引；具体 DTO 与服务逻辑分别见 `lease_save_dto` 与 `lease_contract_service`。

## 文件位置
- 工作树：`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\`；用户提供过 `contract/domain/cend/CendDetailVo.java`、`contract/domain/LeaseContract.java`、`contract/domain/LeaseContractDirectCreateDto.java`、`contract/domain/LeaseContractPageVo.java`、`contract/domain/LeaseContractQueryDto.java`、`contract/domain/LeaseContractSaveDto.java`、`contract/domain/LeaseContractVo.java` 与 `contract/service/impl/LeaseContractServiceImpl.java`。

## 已拆分记录
- `LeaseContractSaveDto` 的字段、必填与约束见 `lease_save_dto`。
- `LeaseContractServiceImpl` 的保存、直建、覆盖、校验与查询逻辑见 `lease_contract_service`。


<!-- MEMORY_FIELDS
{
  "category": "租赁备案C端技术",
  "name": "lease_contract_backend",
  "source_extraction_id": "61a00aaf1df14483a17572bf30fe6f8e",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->