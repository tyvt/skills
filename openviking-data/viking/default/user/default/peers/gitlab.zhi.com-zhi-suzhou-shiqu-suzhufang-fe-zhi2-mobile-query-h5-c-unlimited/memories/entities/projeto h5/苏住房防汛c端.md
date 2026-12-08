# 苏住房防汛C端
Projeto H5 citado na configuração de testes e nos scripts de build desta sessão.

## Build e testes
- O script test executa npm --prefix tools/testing run test e uni build -m test --outDir ./dist.
- O script test:watch executa bun run --cwd tools/testing watch.
- O script test:e2e executa playwright test.
- O script test:e2e:shuzhi executa playwright test --config playwright.shuzhi.config.ts.
- O script test:e2e:ref8443 executa playwright test --config playwright.ref8443.config.ts.

## Filtros E2E
- O script test:e2e:ref8443:pixel executa playwright test --config playwright.ref8443.config.ts -g 像素一致.
- O script test:e2e:ref8443:gate executa playwright test --config playwright.ref8443.config.ts -g "结构还原|布局一致|像素一致".

## Configuração padrão
- playwright.config.ts define testDir ./tests/e2e e testMatch **/remote.spec.ts e **/portal-richtext.spec.ts.
- A baseURL padrão é http://127.0.0.1:8095, com permissão de sobrescrita por E2E_BASE_URL.
- A configuração usa nginx local na porta 8095, não inicia webServer e permite sobrescrever o Chromium por PLAYWRIGHT_CHROMIUM_EXECUTABLE.
- fullyParallel é false, workers é 1, timeout é 90_000 e expect timeout é 20_000.
- O viewport é 390x844, actionTimeout é 20_000, navigationTimeout é 30_000, trace é retain-on-failure, screenshot é only-on-failure, video é off, o projeto é Chromium e o formatador de saída é line.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "projeto H5",
  "name": "苏住房防汛C端",
  "source_extraction_id": "95dbadddb409471e89806d974b7a6de9",
  "version": 1,
  "memory_type": "entities"
}
-->