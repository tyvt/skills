# LeaseContract（实体记录）
É a entidade MyBatis-Plus da tabela de registro de contrato de locação t_lease_contract.

## Estrutura
- Caminho: zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\domain\LeaseContract.java; @TableName("t_lease_contract") e @ApiModel(value = "租赁合同备案信息表对象").
- O campo leaseContractId usa @TableId(value = "lease_contract_id", type = IdType.ASSIGN_ID); entryContractCode é 合同录入编号 e recordContractCode é 合同备案编号 gerado na aprovação (LeaseContract.java:39).
- Outros campos observados nas linhas 1–55 incluem companyRecordId (企业档案ID) e regionCode (行政区域编码 320xxx, convertido de administrativeArea e usado como parâmetro regional da API de verificação imobiliária).

## applicantType
- applicantType em LeaseContract.java:225: 1=locador/出租人, 2=locatário/承租人, da Story1546 C端苏服办 para usuário individual.
- Ambas as partes podem iniciar e não há checagem de propriedade do imóvel pelo iniciador, conforme critério de verificação de três elementos.
- Em 2026-12-09, applicantType foi adicionado a LeaseContractSaveDto, LeaseContractVerificationDto e LeaseContractVo na tarefa B3d.
- Em 2026-12-09, applicantType também apareceu em CendMineItemVo.java:34 como 申请身份.

## Banco e campos
- Em 2026-12-09, a DDL havia adicionado colunas, mas uma consulta somente leitura confirmou que T_LEASE_CONTRACT no banco Dameng dev «房地产监测V3» tem 42 colunas e não contém APPLICANT_TYPE/applicant_type.
- Essa ausência causava HTTP 500 no selectById dos endpoints 3.3/3.5/3.10; o log hop35 registrava 无效的列名[APPLICANT_TYPE].
- O worktree usado nessas verificações foi 苏州市房地产检测V3后端仓库-wt-story1546-cend.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "entidade Java",
  "name": "lease_contract_entity",
  "source_extraction_id": "edb18236561e499992f88e011e0b589c",
  "version": 1,
  "memory_type": "entities"
}
-->