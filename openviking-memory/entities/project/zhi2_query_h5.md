# zhi2-mobile-query-h5-c
O H5 móvel de consulta de controle de enchentes usa uni-app + Vue3, GitLab `suzhufang-fe/zhi2-mobile-query-h5-c`, branch ativa `dev` e caminho local `D:\repository\苏住房防汛C端`.

## Engenharia e interface
- Em 2026-11-04, `home/index.vue` usava `.scroll-tabs` + `BottomNav`; o feed C-end incluía carrossel, tarefas, cantinho de estudo e lista de notícias. Em 2026-11-14, o skeleton mapeou banner para API `title/image` com fallback de marca, tarefas para resumo de tarefas da home preservando `source/date/category`, e ligou a lista à API C-end.
- O commit `fix/home-visual-20261114` (`a8f6c97652f4ae242135198bc2e3e335f73b527d`) foi enviado; entre cinco itens inferiores, só "我的" mapeia para "个人中心".
- Cada tarefa usa worktree Git sem node_modules, ligado por junction ao repo principal; o fluxo é verificar, mesclar `dev` e limpar; `worktree-snapshot` isola antes do commit e `submodule-commit` confirma e envia; build em segundo plano com exit 0 gerou `dist`.
- `bun run build demo` usa dados seed quando `usePortalApi()` é falso; `uni build -m test` remoto usa `.env.test`; o projeto usa bun, não tem CLI ESLint, Vitest cobre `tests/**/*.test.ts`, e mocks remotos fixam o mapeamento `bizState→status`.

## Build, auditorias e páginas
- Em 2026-11-25, build e testes unitários passaram, painel de deploy e validação com duas contas foram executados, e o `dist` corrigido foi implantado no site de teste.
- Auditoria de 2026-11-27T07:44:25+08:00 válida: `request.ts`/`home/index.vue` atingidos; `request.ts` linhas 175/187 atingiram `flood-token-v1`/`flood-login-user-v1`; fonte continha `scroll-tabs` e `BottomNav`. Auditoria de 2026-11-27T23:18:00+08:00 válida e compatível com o registro de 2026-11-27.
- `mine/index.vue`: `.user-card` em gradiente azul, `.menu-card` branco, skeleton `.mine-body`; dados por `portalData.ts fetchMine`. `data/index.vue` usa DOM estático de `ref-assets.ts` `REF_SEC0~REF_SEC5`, gerado automaticamente e que não deve ser editado manualmente.
- Em `data/index.vue`, rótulos/métricas eram fixos e agora vinculam apenas texto de título único (região, área da região, contagem de empresas); subgrade de detalhes e avaliação de propriedade continuam rascunhos de design por falta de APIs.

## Defeitos e requisitos
- ZenTao 6931: seletor de nível de avaliação em `project-check/form/index.vue` foi descomentado e passa `level`; três arquivos frontend permanecem não confirmados; alternância de nível no rascunho local exige recarregar; `startCheck` passa `level`; causa raiz backend, commit e dupla aceitação estão no evento do bug 6931.
- ZenTao 6955 em 2026-11-25 removeu MOCK, separou exibição B-end e ligou dados reais; ZenTao 6968 no mesmo dia mostrou barra de ação de resgate G-end quando papéis não tinham `wyqy`/`wyqygly`; sessão `43f282f` corrigiu `detail.vue` com capturas, mas POST de aceitação não persistiu e ordem ficou `status=1`.
- ZenTao 7034 em 2026-11-27 moveu carregamento da lista de ordens de resgate de `onLoad` para `onShow`, corrigiu atualização, tocou `src/pages/rescue-workorder/index.vue`, commit `fca4df7e` enviado a `dev`, issue resolvida com imagem fileID 24710; ZenTao 7110 em 2026-11-30 adicionou `pendingDeepLink` em `src/App.vue onLaunch`, voltou ao hash de entrada após autenticação por token ou home sem hash, corrigiu funções do workbench de aparelho, build passou, mas verificação em dispositivo real foi bloqueada por agent-browser.
- ZenTao 6774 em 2026-12-03 alterou rótulos de pessoal da pré-inspeção por identidade (governo "派出巡查组", propriedade "出动人员(人次)") para alinhar ao G-end; causa raiz: antigo `isPropertyRole` lia só cache `wyqy|wyqygly`; novo `src/utils/terminalUser.ts` usa `getInfo` `terminalType`/`isCompanyAdmin` com fallback; build, verificação, commit e retroescrita no ZenTao permaneciam pendentes.
- ZenTao 7258 em 2026-12-04 tratou flash da página de login antes da home do subsistema; causa raiz: `pages.json:3` primeira tela login e `App.vue:44-52` conversão ticket→token assíncrona sem gate C-end de aparelho/G-end; usuário confirmou repo, commit/push/deploy/autoverificação; módulo de gate, gate em App.vue/login e captcha atrasado foram adicionados; três arquivos ficaram sem build/commit, entrega P0 hop1/10 às 14:37:35 e retroescrita deixada para verificação do usuário.

## Login, interfaces e implantação
- `useFloodStore().login` chama `/v2.0/security/auth/login` e retorna `nickName/userName/userId/phone/roles`; placeholder do captcha é "请输入图形验证码"; `request.ts` usa `flood-token-v1` e `flood-login-user-v1` com `roles/roleKeys/deptId`, e injetar ambas as chaves simula login.
- Nome da marca da página de login mudou em 2026-11-27 de "苏州市服务监管平台" para "苏小服", commit `be74c68` enviado a `origin/dev`; requisito de 2026-11-16: popups de estágio de enchente com "物业管理区域" e "预警事项", valores selecionados nos cabeçalhos das listas e estilo de popup do HTML fornecido.
- Armadilhas: `onShow` precisa ser importado de `@dcloudio/uni-app` ou ocorre TS2305; navegador precisa de consulta com hash para contornar lazy chunk antigo `pages-home-index.*.js`; mudanças de hash não disparam `onShow`; troca de papel exige recarga completa; em 2026-12-07, o eixo ainda mostrava `2026-07` a `2026-12` porque o navegador carregava `index-D1NLZ7a_.js` enquanto `dist` e `index.html` servido apontavam `index-P5Q76_0m.js`, indicando pacote JavaScript em cache obsoleto.
- `usePortalApi()` solicita listas só quando base de API não vazia e há token; preview define `VITE_API_BASE_URL=/api` e intercepta respostas; `request(..., {raw:true})` retorna `{code,msg,data}`; `portal.ts detail()` desembrulha `data`; deploy deve definir `VITE_API_BASE_URL` ou `VITE_AUTH_BASE_URL`.
- `GET /v2.0/system/region/list(parentCode=320500)` sem login retorna `JsonResult<List<SysRegionVo>>` com `{regionName,regionCode,level,parentCode}`; em 2026-11-11, `getKeyData/getBenefitData/getRepairData/getSunshineOverview/getRegionList` foram adicionados no mesmo padrão. Em 2026-11-27, nginx 8095 com upstream `192.168.1.31` servia outro app (home de propriedade e login por telefone/SMS, sem nome de marca), não o `dist` deste repo; este `dist` é servido por 8161/8162, `防汛C端.conf` escuta 8161 com root `D:/repository/苏住房防汛C端/dist`, e rebuild atualiza o site. Mudanças locais no backend normalmente não afetam validação em dispositivo real; `mvn compile` local exige jars irmãos `zhi2-property-api` e `common-framework-api` instalados no repositório Maven local. Em 2026-11-27, E2E visual usou `playwright.visual.config.ts` dedicado porque a config padrão só casava remote/portal-richtext; `PLAYWRIGHT_CHROMIUM_EXECUTABLE` seleciona Chromium local; cinco falhas de suíte eram pré-existentes; erros de tipo em `store/user.ts`, `utils/index.ts` e `responseDecrypt.ts` eram pré-existentes; em 2026-11-24, detalhe de resgate envolvia `raw:true` não desembrulhado e nomes inconsistentes de log/região; preview local `localhost:8162` lê `dist` diretamente e em 2026-11-25 apontava para o build novo.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_query_h5",
  "source_extraction_id": "64f2fb549e754d62a844f80d1427fcb7",
  "version": 65,
  "memory_type": "entities"
}
-->