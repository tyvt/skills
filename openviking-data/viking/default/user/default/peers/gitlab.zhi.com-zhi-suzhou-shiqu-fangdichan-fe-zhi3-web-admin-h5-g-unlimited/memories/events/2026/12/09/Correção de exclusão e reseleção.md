# Correção de exclusão e reseleção（记录）
Em 2026-12-09, o documento de transferência definiu corrigir o bug 7312 no qual, após uma exclusão bem-sucedida, o mesmo edifício não podia ser selecionado novamente ou a seleção não persistia; o usuário determinou alterar frontend e backend juntos.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...33 |
34 | ## 关键决策与约束
35 | chain_id=bug7312-rebuild-select
36 | hop=1
37 | maxHops=10
38 | 原始目标=修复禅道 bug 7312 删除后无法再次选择楼幢，前端+后端一起改，完成后实机验证并回写禅道
39 | 完成判定=前后端代码改动完成 + 构建通过 + 实机复现删除→重选成功（或注明无可用账号的原因）+ 前端验证门通过 + 禅道回写完成
40 | - 用户已明确："后端你也一起改"——不得只做前端。...

<!-- MEMORY_FIELDS
{
  "event_name": "Correção de exclusão e reseleção",
  "goal": "corrigir falha de seleção",
  "summary": "Em 2026-12-09, o documento de transferência definiu corrigir o bug 7312 no qual, após uma exclusão bem-sucedida, o mesmo edifício não podia ser selecionado novamente ou a seleção não persistia; o usuário determinou alterar frontend e backend juntos.",
  "ranges": "12-13",
  "source_extraction_id": "99bb2fb2d00846a580479fda912d3ca4",
  "version": 1,
  "memory_type": "events"
}
-->