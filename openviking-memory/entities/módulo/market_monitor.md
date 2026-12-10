# marketMonitor（实体记录）
O marketMonitor é um módulo de tela grande de monitoramento imobiliário no zhi2-web-admin; seu cabeçalho refere "苏州房地产监测V3" como a implementação original.

## Descrição
- Fica em `zhi2-web-admin/src/views/property/marketMonitor`, com `components/MarketHeader.vue` e `assets/dashboard.css`.
- `MarketHeader.vue` lê o logo de `platformConfig.sysLogo` via `resolvePublicAssetUrl`, importado de `@/utils/resolveServerAssetUrl.js`.
- Se `sysLogo` faltar ou a imagem falhar (404/cors), o cabeçalho cai para um ícone estático (flag `logoFailed`); usa máscara azul semitransparente para legibilidade do texto branco.

## Histórico Git
- `794cc07ab` (style): fundo da barra superior trocado para imagem de horizonte V3 e logo lido de `sysLogo`.
- `bdc2c70dd` (feat): logo do cabeçalho passou a ler `sysLogo` e botão de retorno aponta para a home interna.
- `50ef0e0c4` (feat): portação completa da tela Vue2 a partir do React mais recente (CSS, dados, ícones, echarts6, ScreenAdapter).
- `127d45969` (feat): migração da tela de tendências do ZenTao 3239 e calibração da base de similaridade E2E.
- `e8c883d4f` (feat): painel da tela de monitoramento de mercado, com ajuste do acolchoamento do painel de habitação de estoque.

## Referência V3
- O HTML de referência é um bundle React minificado intitulado "苏州市房地产市场数据分析平台", sem token `logo`/`sysLogo`; `object-contain` aparece apenas na definição CSS.
- `property/largeScreen` foi investigado como possível referência V3, mas `largeScreen/index.vue` não lê logo de configuração; seu cabeçalho é um `title-box` com hora, título e ícones de tela cheia.

<!-- MEMORY_FIELDS
{
  "category": "módulo",
  "name": "market_monitor",
  "source_extraction_id": "b71d0af5e9b345f3990f1ee4c82162c8",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "módulo",
  "name": "market_monitor",
  "source_extraction_id": "b71d0af5e9b345f3990f1ee4c82162c8",
  "version": 1,
  "memory_type": "entities"
}
-->