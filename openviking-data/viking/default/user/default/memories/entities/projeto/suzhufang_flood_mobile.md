# Suzhufang Flood Mobile（记录）
Suzhufang Flood Mobile é o projeto H5/mobile da Su Housing para prevenção a enchentes, em D:\repository\苏住房防汛C端, com API via gateway `/api` e caminhos `/v2.0/...`.

## Identidade e build
- package.json define `name: suzhufang-flood-mobile`, `version: 0.1.0`, `private: true`, `workspaces: ["tools/testing"]`, `type: module`, `packageManager: bun@1.4.4` e `node >=22.12.0`.
- Scripts principais: `install-dependencies` (`node scripts/install-deps.mjs`), `dev:h5` (`uni --host 127.0.0.1`), `dev:mp-weixin` (`uni -p mp-weixin`), `build` e `build:h5` (`uni build --outDir ./dist`), `build:mp-weixin` (`uni build -p mp-weixin --outDir ./dist-mp-weixin`).
- Scripts de teste: `test` (`npm --prefix tools/testing run test && uni build -m test --outDir ./dist`), `test:watch` (`bun run --cwd tools/testing watch`), `typecheck` (`vue-tsc --noEmit && vue-tsc --noEmit -p tsconfig.tests.json`), `test:e2e` (`playwright test`) e variantes ref8443/pixel/gate/shuzhi com `playwright.ref8443.config.ts` ou `playwright.shuzhi.config.ts`.
- Dependências visíveis incluíam @dcloudio/uni-app/components/h5/mp-weixin 3.0.0-5030320261023001, @dcloudio/uni-ui 1.5.12, charenc 0.0.2, crypt 0.0.2, crypto-js 4.2.0, dayjs 1.11.9, echarts 5.4.1, is-buffer 2.0.5, jsencrypt 3.3.2 e lodash.debounce 4.0.8.

## Camada de API
- portal.ts é a camada de interface para funções de portal (início/Minha) e segue paths/parâmetros de `src/api/*.js` de zhi2-mobile-shimin.
- Interfaces mapeadas: article/articleV1 → `/v2.0/article/richText/page` e `/v2.0/article/richText/{id}`; system → `/v2.0/system/banner/page`, `/v2.0/system/msg/pageByRegion`, `/v2.0/system/msg/getByMsgIdNoPermissions/{msgId}` e `/v2.0/system/pageNavigation/page`; msg → `/v2.0/msg/msg/page`, `/v2.0/msg/msg/msgNum`, `/v2.0/msg/msgRange/{id}` e `/v2.0/msg/msgRange/updateReadFlag`; property → `/v2.0/property/msg/page`; security → `/v2.0/security/ctAuth/profile`, `/v2.0/security/ctAuth/logout` e `/v2.0/security/ctUserRealName/getAuditByToken`; service-expand → `/v2.0/article/richText/page?type=1..5`; common-flowable → `/v2.0/flowable/task/taskCount` e `/v2.0/flowable/task/todoTaskList`.
- Estudo: `richText/page?type=1..5` cobre 学习园地 1 políticas/regulamentos, 2 guia de processos e 5 casos clássicos, alinhado aos enums de zhi2-web-admin; getStudyList foi desativado porque as constantes de tipo do backend estavam desalinhadas.
- articlePage envia `type: '6'`, `publishState: 1`, `displayLocation: '3'` e mescla params; richTextDetail e articleProblemDetail usam `encodeURIComponent` nos IDs; recordVisit em 2026-12-09 ainda usava query string em `POST /v2.0/article/visitLog/record` porque o backend usava `@RequestParam`.
- O gateway `/api` é nginx reverso; caminhos `/v2.0/...` mantêm mesma origem/cabeçalhos das interfaces de prevenção; paginações retornam `{total,rows,code,msg}` na raiz, exigindo `raw:true` e desembrulho manual.

## Transporte
- request.ts define `Transport` e `Envelope<T> {code,msg,data}`; `createRequest` aceita string legada como pass-through ou objeto de configuração que injeta cabeçalhos e desembrulha respostas.
- createRequest exige `baseUrl` (`VITE_API_BASE_URL` recomendado `/api`), define `Content-Type: application/json`, `zhi-project-id` e `Authorization: Bearer` quando há token; usa `method` padrão GET, `data`, `header` e `timeout: 20000`.
- Respostas com statusCode 401 ou businessCode 401 limpam token/loginUser e redirecionam com `uni.reLaunch` para `/pages/login/index`, exceto endpoints de login; `handlingUnauthorized` é finalizado quando a navegação completa.
- updateReadFlag em portal.ts chama `POST /v2.0/msg/msgRange/updateReadFlag` com `data: {msgRangeIds: rangeIds, readFlag: 1}`; request.ts contém auxiliar para `imageDataUrl` em `data:image/jpeg;base64` e exporta `request` via `createRequest(uniTransport, ...)`.

<!-- MEMORY_FIELDS
{
  "category": "projeto",
  "name": "suzhufang_flood_mobile",
  "source_extraction_id": "af0b1972836c481aa563368b3bd915d6",
  "version": 1,
  "memory_type": "entities"
}
-->