# AppropriateTable.vue（实体记录）
Componente de tabela de uso de fundos em supervision/unblock/plan no frontend de 苏州市房地产监测V3.

## Configuração
- Em supervision/unblock/plan/components, padrões: saveUrl=/prefund/planDetail/update, listUrl=/prefund/planDetail/page, buildUrl=/prefund/regBuild/selectListByFundPlan, addTableUrl=/prefund/planDetail/add, mainId=fundPlanId, detailIdKey=fundPlanDetailId e deleteUrl=/prefund/planDetail/delete.
- O fluxo de alteração usa fundPlanChangeDetailId e /prefund/changedetail/delete.
- queryParams usa fundPlanId quando currentRoute=='plan'; caso contrário usa fundPlanChangeId.
- outQueryParams inclui deliveryType de currentTab.deliverType, projectId, regulatorProjectId e a chave dinâmica mainId.

## Interação
- operationButtons exige bizState=='0' e planList.length>0 para editar.
- Save/Edit alternam com tableState; Select e Delete só ficam habilitados com bizState=='0'; Delete envia multi=multiple e chama handleDelete.
- currentRoute global em src/main.js: (router.currentRoute.name || '').split('/')[0].toLowerCase(), usando o name da rota, não o path, em minúsculas.
- Em 2026-12-09, o bug7312 confirmou que /spfzjjg/capital/plan tem route name Plan; currentRoute=='plan', então AppropriateTable usa fundPlanId como chave mainId/queryParams.
- Na pendência do bug7312 de 2026-12-09, o ramo não-200 de setData em L243 estava silencioso e precisava de mensagem de erro; também era necessário avaliar se o fallback de re-seleção exige mudança no frontend.

## Página relacionada
- A página /spfzjjg/capital/plan/add (formMode=add) contém o seletor de projeto «点击选择项目名称», o campo desabilitado «请输入监管项目», o campo «请输入备注» e o botão «保存».

<!-- MEMORY_FIELDS
{
  "category": "componente",
  "name": "appropriate_table_vue",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "entities"
}
-->