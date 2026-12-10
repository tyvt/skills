# one stop draft（实体记录）


# one_stop_draft

技术记忆（one_stop_draft）。

# OneStopDraft
Componente de rascunho one-stop em `zhi3-presale/src/main/java/com/zhishu/presale/permit/onestop`, usado por solicitações de permissão de venda.

## API e serviço
- `OneStopApplyController.getLast()` retorna `JsonResult<OneStopDraftVo>` e `saveDraft(@Valid @RequestBody OneStopDraftSaveDto dto)` retorna `JsonResult<Long>`.
- `OneStopApplyService` expõe `OneStopDraftVo getLast()` e `Long saveDraft(OneStopDraftSaveDto dto)`.
- `OneStopApplyServiceImpl` mantém `OneStopDraftMapper oneStopDraftMapper` e obtém o último rascunho com `selectLatestDraft(companyId)`.

## Dados
- `OneStopDraftRecord` usa `@TableName("t_sale_record")`, estende `SaleRecord` e contém `apply_source`, `one_stop_company_id` e `draft_step`.
- `OneStopDraftSaveDto` e `OneStopDraftVo` implementam `Serializable`.

## Mapper
- `OneStopDraftMapper extends BaseMapper<OneStopDraftRecord>` e importa `OneStopDraftRecord` e `OneStopDraftVo`.
- O mapper declara `selectDraftBuildings(@Param("saleRecordId") Long saleRecordId)`, `insertDraft(OneStopDraftRecord record)` e `updateDraft(OneStopDraftRecord record)`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "módulo de código",
  "name": "one_stop_draft",
  "source_extraction_id": "b374c1592e904148b38efba2b3a18028",
  "version": 1,
  "memory_type": "entities"
}
-->
