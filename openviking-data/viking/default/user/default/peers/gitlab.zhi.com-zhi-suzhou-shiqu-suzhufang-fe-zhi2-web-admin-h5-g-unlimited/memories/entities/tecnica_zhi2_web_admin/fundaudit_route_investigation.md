# Investigação da rota FundAudit（记录）
Descobertas técnicas de 2026-12-07 na investigação do menu「维修资金使用申报审核」do zhi2-web-admin 苏住房G, que não navega para o componente esperado.

## Menu do backend e correspondência de componente
- `listRouters?subSysCode=0` retorna o menu FundAudit: `path=fundAudit`, `component=maintenance/fundAudit/index`, `menuId=8000000000000000696`, título「维修资金使用申报审核」, remark「维修资金申报审核菜单」, além de `name="FundAudit/:tab"`.
- Esse component e a chave glob `../../views/maintenance/fundAudit/index.vue` normalizam ambos para `maintenance/fundAudit/index`, refutando a hipótese do handoff de「incompatibilidade da string do componente」.
- Acessar diretamente a rota hash `#/maintenance/maintenanceProject/fundDeclareManagement/fundAudit` não acionou o componente; o app permaneceu no dashboard, sendo necessário clicar pelo menu da UI.

## Normalização da rota inicial
- `src/utils/homeRoute.js`: `HOME_CANONICAL_PATH='/index'`, `LEGACY_HOME_COMPONENTS={home/index, home/index-v2}`, `HOME_PATH_ALIASES={/index/home, /index/index}`, `HOME_MENU_SEGMENTS={index, home}`.
- `normalizeHomeComponent(component)` normaliza componentes antigos de home para `home/index-wrapper`; `isHomeComponent` verifica se o resultado normalizado é `home/index-wrapper`.
- `filterAsyncRouter` em `src/store/modules/permission.js` chama `normalizeHomeComponent`/`markHomeRouteMeta`/`normalizeInnerLinkRoute`, convertendo Layout/ParentView/link interno/visão comum em import(); `route.path=='//'` vira `/`.

## Ambiente e verificação
- Em 2026-12-07 11:07-11:09, durante rebuild do dist, localhost:8167 retornou 403 Forbidden transitório; depois root/index/hash voltaram a 200 e o cache do navegador exigiu hard-reload com cache-buster.
- Versão: 2.6.1, buildTime 2026/12/7 11:07:34, gitHash 72ca65acd, gitBranch develop/v2.6.2-suzhufang-maintain, env production.
- nginx local 8167: root `D:/repository/苏住房G/dist`, gateway `unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com`, limpa `X-Forwarded-For` (WAF rejeita 127.0.0.1), fallback SPA `try_files $uri $uri/ /index.html`.
- Fetch de API na página exige `Admin-Token` do sessionStorage como header Authorization, senão 401「令牌不能为空」; `agent-browser network requests --filter` e `network request <requestId>` leem corpos de resposta.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "tecnica_zhi2_web_admin",
  "name": "fundaudit_route_investigation",
  "source_extraction_id": "c12f91aaf7e84e049bf2ee721c6fb1f1",
  "version": 1,
  "memory_type": "entities"
}
-->