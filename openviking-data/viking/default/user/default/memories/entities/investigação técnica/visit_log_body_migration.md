# Migração do record de log de visitas para parâmetros no body（记录）

Em 2026-12-09, uma investigação confirmou que a troca do endpoint `/article/visitLog/record` de parâmetros na query para parâmetros no body só foi aplicada no G-end; o C-end e o flood-prevention C-end continuam enviando a query.

## G-end (suzhufang-g)
- O submodule G contém o commit `b7cbadd45` (2026-12-09 09:22:00 +0800, "feat(visitLog): record埋点由query传参改body传参"), já enviado para `origin/develop/v2.6.2-suzhufang`.
- O repo pai G `4b61da1a` tem o gitlink apontando para `b7cbadd45` e foi enviado.
- O site online `unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.test.zhi.com` já carrega a versão nova: `assets/visitLogMixin-BYOVNqwp.js` chama `e("/article/visitLog/record",{bizType:t,bizId:i})` com `P = Zn = He.post`, ou seja, envia os parâmetros no body.
- O build local em `D:/repository/苏住房G/dist` ainda é antigo: `version.json` indica version 2.6.1, buildTime 2026/12/9 09:19:40, gitHash `4bf71aee1`, gitBranch `develop/v2.6.2-suzhufang`, env production — compilado antes do commit da mudança (09:22:00), então a porta 8167 mostra o comportamento antigo.
- O nginx de teste `D:\nginx\conf\env-sites\suzhufang-g-test.conf` escuta na porta 8167, com root `D:/repository/苏住房G/dist` e gateway `http://unlimited.g.h5.admin.web.v2.maintain.gusu.suzhou.test.zhi.com/`.

## C-end (苏住房C)
- A janela do DevTools na captura de tela era o C-end (`unlimited.h5...`, sem `.g.`); a requisição `record?bizType=1&bizId=...` retornava `code:110` porque o backend já exige body e o frontend ainda enviava query.
- O submodule C está em `suzhou-shiqu-suzhufang-main-v2.1-mp@b5771c6a`, que não contém o commit de body `b859e834`.
- O commit `b859e834` está no branch `suzhou-shiqu-suzhufang-main-v2.1` e foi enviado para `origin/suzhou-shiqu-suzhufang-main-v2.1`, mas não é ancestral do HEAD atual.
- É preciso recompilar o deploy do C-end a partir de um branch que contenha `b859e834`; o domínio C devolveu HTTP 404 no acesso direto deste ambiente, impedindo confirmar o pacote online.

## Flood-prevention C-end (苏住房防汛C端)
- Em `D:\repository\苏住房防汛C端\src\api\portal.ts:154-157`, `recordVisit` ainda monta a query: `request("/v2.0/article/visitLog/record${queryString({ bizType, bizId })}", { method: "POST" })`, com comentário dizendo que o backend usa `@RequestParam` e os parâmetros vão na query string.
- `src/pages/portal/detail/index.vue:9,80` importa `recordVisit` de `../../api/portal` e chama `void recordVisit(2, routeId.value).catch(() => {})`.
- Portanto o flood-prevention C-end ainda não foi alterado nem enviado para body, confirmando em 2026-12-09 a suspeita do usuário de que não tinha sido mudado nem enviado.

<!-- MEMORY_FIELDS
{
  "category": "investigação técnica",
  "name": "visit_log_body_migration",
  "source_extraction_id": "e9ca4909aeca4a40b3e1c240845807dd",
  "version": 1,
  "memory_type": "entities"
}
-->