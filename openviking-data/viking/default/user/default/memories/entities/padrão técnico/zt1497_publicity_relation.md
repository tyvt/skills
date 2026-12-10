# Vínculos e APIs de publicidade da demanda 1497（记录）
Cartão técnico sobre os campos de relacionamento e os endpoints C-end/G-end usados pela demanda 1497 do ZenTao.

## Campos De Relacionamento
- Em `PublicityApiImpl` (comentário de `listByStage`), para registros após 2021 `relBusinessCode` não é confiavelmente o número do projeto de manutenção; medição com `type=1`: busca por `code` retornou 13 registros, por `id` retornou 2.432, então deve-se usar `relBusinessId`.
- `listByStage(PublicityVo)` exige `relBusinessId` não nulo e `publicityType` não vazio, filtra por `relBusinessId`, `publicityType` e `theState=VALID`, ordena por `PUBLICITY_ID` descendente; o chamador deve tomar o primeiro porque 3.290 projetos tinham 2 公示 e anexos só na última inserida.
- `getConclusion(String publicityType, Long relBusinessId)` também usa `publicityType` + `relBusinessId`; `PublicityServiceImpl` copia `relBusinessId` e `relBusinessCode` para a relação de decisão.
- Na consulta de decisão, `DecisionService` monta `query.setRelBusinessCode(apply.getMaintenanceApplyNo())`; `MiniAppController.selectPublicityDetail` e `selectDecisionDetail` recebem `applyNo` e o convertem em `relBusinessCode` para `listPublicity`/`listByParams`.

## Saltos Por Estágio
- 公示 de 概算(15) fica presa a uma única aplicação de manutenção: `relBusinessCode` é o número da aplicação, correspondente ao parâmetro `applyNo` de `selectMaintenanceApplyDetail`, permitindo salto direto ao detalhe.
- 公示 de orçamento(1)/finalização(3) fica presa ao projeto de manutenção; um projeto pode ter várias aplicações e não há `applyNo` único, então não há deep link e o fluxo cai no detalhe genérico de anúncio.
- Referência G-end: `MaintenanceApplyController GET /v2.0/maintenance/maintenanceApply/listProjectApply?id=<projectId>&keyWord=` retorna número/nome da aplicação, categoria do objeto e nome do objeto; o C-end não tinha interface equivalente.
- `PublicityOwnerController` do C-end expõe `/v2.0/autonomy/publicity/owner/detail?publicityId` via `detail(Long publicityId)`, usa login de proprietário sem `@RequiresPermissions` do G-end, é compartilhado por ④⑤⑦⑨⑩ e o front renderiza componentes conforme `publicityType`.


<!-- MEMORY_FIELDS
{
  "category": "padrão técnico",
  "name": "zt1497_publicity_relation",
  "source_extraction_id": "eda5fd6812734ec5a5fa9cfc8e74be9f",
  "version": 1,
  "memory_type": "entities"
}
-->