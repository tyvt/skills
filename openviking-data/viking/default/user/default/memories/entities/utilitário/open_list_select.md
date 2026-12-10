# openListSelect（实体记录）
Utilitário de seleção em lista do frontend de 苏州市房地产监测V3.

## Implementação
- Implementado em src/views/supervision/utils/selectDialog/generic.js.
- Reexportado por src/views/supervision/utils/selectDialog/index.js.
- Importa SelectDialog de @/components/zs-select-dialog/zs-select-dialog-func.vue.

## Contrato
- Exige url e columns; lança erro se algum faltar.
- Padrões: method=get, rowKey=id, singleChoice=true, showCheckbox=true, filterParams={}, showSearch=true e outParams=KEYWORD_OUT_PARAMS.
- Repassa noBizState somente quando definido e espalha as demais opções em SelectDialog.open.


<!-- MEMORY_FIELDS
{
  "category": "utilitário",
  "name": "open_list_select",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "utilitário",
  "name": "open_list_select",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "entities"
}
-->