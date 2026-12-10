# AppIcon Sem Importação（记录）
Investigação do H5 de locação de Suzhou sobre ícones AppIcon que não renderizam nas páginas leaseContract; causa raiz apontada em 2026-12-10.

## Descrição
- Em 2026-12-10, verificou-se o componente AppIcon nas páginas do contrato de locação de `D:/repository/苏州市区租赁一件事H5`.
- `src/components/AppIcon.vue` calcula o caminho com `ICONS[props.name] || ICONS.info` e renderiza `<svg><path :d="pathD"></path></svg>` no H5.
- Buscas por imports ou registros do componente retornaram "No matches found" em 2026-12-10.

## Evidências
- O build `dist/build/h5/assets/pages-leaseContract-stepTenantry.B3Lzo1nK.js` referencia AppIcon por resolução implícita (`n("AppIcon")`), indicando uso sem import explícito.
- Em 2026-12-10, leituras parciais cobriram `src/components/AppIcon.vue` (linhas 40-63) e `src/pages/leaseContract/index.vue` (linhas 1-15), onde aparecem apenas imports de vue, api e store.
- A busca no build não encontrou dados de ícones SVG.

## Conclusão
- A causa raiz apontada em 2026-12-10 foi: páginas usam AppIcon sem importá-lo e o build não inclui SVG de ícone.
- Nenhuma correção foi implementada ou confirmada nesta conversa.

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "tarefa",
  "name": "appicon_missing_import",
  "source_extraction_id": "7d53adaa330f4ae382e807da67b2e700",
  "version": 1,
  "memory_type": "entities"
}
-->