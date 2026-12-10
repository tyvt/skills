# Notas de build do frontend da demanda 1497（记录）
Cartão técnico com restrições reutilizáveis do frontend `D:\repository\园区V2H5` para a demanda 1497 do ZenTao.

## Componentes E Build
- `NoticeList.vue` é compartilhado por 6 páginas; não alterar componente comum, e o ponto vermelho B deve ser tratado só em `announcement/index.vue`.
- `vite-plugin-html@3.2.0` foi instalado localmente com `--no-save` e não entrou no lockfile; em nova sessão, se `node_modules` desaparecer, instalar da mesma forma e não alterar `package.json`.
- `src/pages.json` registra subpacotes com `root` e `path` separados; busca pela rota completa pode retornar 0 ocorrências.

## Evidência A Não Refazer
- Não refazer análise de interfaces backend ②③, verificação de campos de `SysMsgVo`, nem leitura integral do ZenTao 106206; essas evidências estão no hop7.
- Documentos de handoff: `D:/plan/家园区一网通办/HANDOFF-CHAIN-zt1497公示推送实施-hop8-20261208-0912.md` e `session-zt1497-hop9-planB-20261208-1045.md`.




<!-- MEMORY_FIELDS
{
  "category": "padrão técnico",
  "name": "zt1497_build_notes",
  "source_extraction_id": "eda5fd6812734ec5a5fa9cfc8e74be9f",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "category": "padrão técnico",
  "name": "zt1497_build_notes",
  "source_extraction_id": "eda5fd6812734ec5a5fa9cfc8e74be9f",
  "version": 1,
  "memory_type": "entities"
}
-->