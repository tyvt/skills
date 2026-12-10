# Serviço de contrato de propriedade（记录）
O componente de contrato de propriedade do zhi2-property expõe APIs locais e um cliente Feign usado por outros módulos.

## Controlador
- `PropertyContractController` expõe `GET /v2.0/property/propertyContract/{propertyContractId}` (`getInfo`, `JsonResult<PropertyContractVo>`), `GET /getByComplexId/{complexId}`, `POST /getByComplexIds/` e `GET /getCurrent/{complexId}`.

## Feign e compilação
- Em 2026-12-08, `getById(Long propertyContractId)` retornando `JsonResult<PropertyContractVo>` foi adicionado à interface Feign `RemotePropertyContractService` e ao override em `RemotePropertyContractFallbackFactory`, que retorna `JsonResult.fail(...)`.
- A causa raiz da compilação foi o commit `f1624174` (tarefa 1641 "业委会备案-字段增加", jiangxuezhe, 2026-12-07) ter adicionado `remotePropertyContractService.getById(filing.getPropertyContractId())` em `OwnerCommitteeVersionServiceImpl.java:1307` sem o método Feign no submódulo.
- A branch huishan também não tinha `getById`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "componente_de_software",
  "name": "property_contract_feign",
  "source_extraction_id": "7d65effb61d14d71bc582446df25307e",
  "version": 1,
  "memory_type": "entities"
}
-->