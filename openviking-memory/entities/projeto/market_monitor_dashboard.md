# Painel market-monitor（记录）
O painel market-monitor do zhi2-web-admin reúne os arquivos e ajustes visuais do portal de monitoramento imobiliário.

## Arquivos e build
- Os artefatos do painel incluem componentes `AreaStructurePanel-*.js` no dist do portal; `market-monitor.standalone.html` na raiz é saída offline reserva e não é objeto de implantação.
- `dashboard.css` é gerado manualmente por `gen-mm-css.mjs`, não está conectado à cadeia de build, e alterações diretas não são sobrescritas (confirmado em 2026-11-09 em `fix/marketMonitor-chart-font-clarity`).

## CSS e fonte
- Em 2026-11-12, para alinhar `market-monitor.v2.html`, `dashboard.css` foi regenerado a partir do CSS v2 com `grid-cols-48`, `col-span-9-10`, `grow-[1.35]` e escopo `.mm-dashboard`; submódulo comitou `ea3860a58`, pai `ea601d1`, push para `origin/develop/v2.6.2-portal`.
- Em 2026-11-09, a correção de clareza de fonte removeu a fonte externa JetBrains Mono de `index.html`, trocou `--font-sans` para a pilha de fontes do sistema e mudou `.mm-dashboard .font-mono` de fonte externa para pilha pura do sistema.

## Cache e painéis
- Em 2026-11-10, a reclamação de texto pouco nítido veio de chunk antigo em cache do navegador ou do `market-monitor.standalone.html` obsoleto (construído em 2026-11-09 10:31, antes da correção 18:20, com 26 ocorrências de `#64748b`); o dist do portal foi reconstruído às 21:36 com a correção.
- O painel 「成交面积段结构」 fica em `src/views/property/marketMonitor/components/AreaStructurePanel.vue`; em 2026-11-12 foi removido do layout `index.vue`, mas o componente foi mantido sem referência.
- `DetailModalC` usa os campos `commercialShare` e `existingShare` de `data.js`.

<!-- MEMORY_FIELDS
{
  "category": "projeto",
  "name": "market_monitor_dashboard",
  "source_extraction_id": "6151403375734e2095897a465677dbe3",
  "version": 1,
  "memory_type": "entities"
}
-->