# 禅道 6774
Issue do H5 móvel de consulta de controle de enchentes sobre rótulos de pessoal da pré-inspeção por identidade.

## Alteração
- Em 2026-12-03, alterou rótulos de pessoal da pré-inspeção por identidade: governo "派出巡查组" e propriedade "出动人员(人次)", para alinhar ao G-end.

## Causa e implementação
- A causa raiz era que o antigo `isPropertyRole` lia só o cache `wyqy|wyqygly`.
- O novo `src/utils/terminalUser.ts` usa `getInfo`, `terminalType` e `isCompanyAdmin` com fallback.

## Estado
- Build, verificação, commit e retroescrita no ZenTao permaneciam pendentes.

<!-- MEMORY_FIELDS
{
  "category": "defeito",
  "name": "zentao_6774",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->