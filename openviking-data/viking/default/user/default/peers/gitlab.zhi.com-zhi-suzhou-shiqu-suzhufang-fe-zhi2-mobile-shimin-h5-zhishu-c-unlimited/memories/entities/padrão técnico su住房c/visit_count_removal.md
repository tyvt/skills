# Remoção da UI de contagem de visitas（记录）
Tarefa frontend de 2026-12-09 para remover a exibição "阅读次数（共阅读人数）" das três branches do pai 苏住房C, com plano gravado e revisão pendente.

## Contexto
- Plano criado em 2026-12-09 em `D:\plan\苏住房C\session-42b00d43-19a8-4ce0-9013-8d3179bc4294.md` com sessionId `session-42b00d43-19a8-4ce0-9013-8d3179bc4294`; a mudança é remoção de UI e exige aprovação do plano antes de commit/push.
- Três branches do pai 苏住房C, código no submódulo zhi2-mobile-shimin: `dev-sfb` (gitlink `e18fdd8e`), `suzhou-shiqu-suzhufang-main-v2.1` (gitlink `a1183a78`), `suzhou-shiqu-suzhufang-main-v2.1-mp` (gitlink `f066d8e6`).
- Ancestralidade: `a1183a78` é ancestral de `e18fdd8e` (mesma linha main-v2.1; dev-sfb à frente com `fix(repair)` 报事报修图片预览 禅道#7174); `f066d8e6` é linha mp independente (merge-base com `e18fdd8e` = `86fde140`).

## Pontos de código
- Em e18fdd8e e a1183a78: `src/pages/news/components/ListDetail.vue:8` e `src/pages_my/onlineService/QuestionDetail.vue:5`.
- Em f066d8e6 (mp): `src/components/article/ListDetail.vue:8` e `src/pages_my/onlineService/QuestionDetail.vue:5`; o ListDetail.vue do mp fica em `src/components/article/`, caminho distinto dos demais.
- Worktree `D:/repository/苏住房C/bug6770-mp` (ef727181, branch bug6770-mp) obsoleto/prunable; submódulo sujo com `?? dist/` e pai com `? zhi2-mobile-shimin`.

## Estado e validação
- Revisão do plano falhou em 2026-12-09 com `ValueError: review state changed during review; retry`.
- Validação frontend do TEMPLATE.md exige agent-browser com gravação/captura e confirmação do usuário antes de commit/push.
- Skill `submodule-commit`: usar `git-ab.mjs` para ahead/behind, editar/commitar no worktree da branch e atualizar o gitlink do pai por último.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited",
  "category": "padrão técnico su住房c",
  "name": "visit_count_removal",
  "source_extraction_id": "0f8b12dea63247c9bcde187d9b98fe43",
  "version": 1,
  "memory_type": "entities"
}
-->