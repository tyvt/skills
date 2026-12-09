# zhi2-web-admin 子模块与门户部署结构
zhi2-web-admin é o submódulo git do portal imobiliário (父仓库「门户」) que contém o frontend Vue2 de grandes telas, na branch develop/v2.6.2-portal.

## Implantação e build
- O destino é nginx 8092 com root `D:/repository/门户/dist`; `npm run build` no submódulo gera diretamente esse dist, sem alterar ou recarregar nginx.
- O comando de build é `node scripts/vite-build.mjs build`; a auditoria de 2026-11-26T16:28:41+08:00 foi `valid`, com verificações de estrutura e símbolos como BrokerPages, BuyerOverviewPanel, DetailModalC e itens de 成交面积段结构.
- nginx define `immutable, max-age=2592000` para js/css e `no-cache` para `index.html`.

## Isolamento de tarefas
- A worktree principal pode ter alterações paralelas não commitadas em `TradePanel.vue`, `BuyerOverviewPanel.vue`, `vite.config.js` e `public/version.json`; evite incluí-las.
- `fix/portal-summary-two-per-row` (2026-11-09, cartões do topo da lista de prédios de três colunas flex para duas colunas grid) comitou `226061cf9`, mesclou `14affaef2` em `develop/v2.6.2-portal` (HEAD `77a7e6dee`), removeu wt `zhi2-web-admin-wt-portalsummary` e sincronizou o gitlink pai.
- `fix/portal-broker-transactions-loading` (2026-11-09, correção do skeleton de `BrokerPages.vue`) comitou `e2d7219dd`, avançou `166c325c8..60808eac1`, removeu wt `zhi2-web-admin-wt-brokertrans` e não sincronizou o gitlink pai.
- `fix/portal-house-detail-overview-align` (2026-11-09, alinhamento de seis colunas do resumo em `PropertyDetailDialog.vue`) mesclou `f3556a5b3` em `develop/v2.6.2-portal`, removeu wt `zhi2-web-admin-wt-housedetail-align` sem push; `RentalDetailDialog.vue` (`c20b0443c`) não foi tocado.
- Convenção: por padrão alterar e manter mudanças na worktree principal; o usuário também pode commitar apenas suas próprias alterações.

## Componentes e convenções
- O cartão superior da lista de prédios fica em `src/views/home/publicPortal/pages/PropertyPages.vue`; em 2026-11-09 passou de três colunas flex para duas colunas grid (nome do projeto|nome da empresa, endereço|nome da empresa agente), com duas colunas em telas estreitas e uma coluna abaixo de 768px.
- O popup de detalhes de imóvel fica em `src/views/home/publicPortal/components/PropertyDetailDialog.vue`; em 2026-11-09 o resumo de seis colunas (室号(编号)/房屋性质/层高(m)/单元号/所在自然层/套型) teve rótulos e valores alinhados (branch `fix/portal-house-detail-overview-align`, merge `f3556a5b3`).
- Projeto de origem: portal / zhi2-web-admin; origem das informações: sessão de alterações do painel imobiliário de 2026-11-09.

<!-- MEMORY_FIELDS
{
  "category": "项目事实",
  "name": "zhi2_web_admin_submodule",
  "source_extraction_id": "6151403375734e2095897a465677dbe3",
  "version": 15,
  "memory_type": "entities"
}
-->