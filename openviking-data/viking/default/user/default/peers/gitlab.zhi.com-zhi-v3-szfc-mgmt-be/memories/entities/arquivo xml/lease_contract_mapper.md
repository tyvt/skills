# LeaseContractMapper.xml（实体记录）

（技术记忆摘要，待细化翻译。）
É o mapper XML do contrato de locação com updates customizados e mapeamento automático.

## Consultas e updates
- Contém apenas dois updates customizados: updateHasCoOwner e updateBdcVerifyData; ambos filtram THE_STATE='0' para exclusão lógica e não alterar registros já limpos.
- BDC_VERIFY_DATA é coluna CLOB e é vinculada diretamente por parâmetro no update.
- Não há resultMap nem lista explícita de colunas; o CRUD da tabela principal usa mapeamento automático do MyBatis-Plus e as entidades usam anotações @Schema.

## Alterações
- Em 2026-12-09, foi registrado que o XML do mapper não exigia alterações para os novos campos após a DDL.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "arquivo XML",
  "name": "lease_contract_mapper",
  "source_extraction_id": "edb18236561e499992f88e011e0b589c",
  "version": 1,
  "memory_type": "entities"
}
-->