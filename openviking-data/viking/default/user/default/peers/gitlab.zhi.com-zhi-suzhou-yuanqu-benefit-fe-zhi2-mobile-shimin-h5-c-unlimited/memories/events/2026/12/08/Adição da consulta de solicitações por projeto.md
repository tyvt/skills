# Adição da consulta de solicitações por projeto（记录）
Em 2026-12-08, `src/pages_sinking_fund/api.js` recebeu `fetchProjectApplyList(projectId)`, chamando `GET /autonomy/publicity/owner/listProjectApply` e mapeando `res.data||res.rows` com `mapApplyRow`; a lista antiga por `houseId` permaneceu inalterada.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...14 |   1. `src/pages_sinking_fund/api.js`：新增 `fetchProjectApplyList(projectId)` → `GET /autonomy/publicity/owner/listProjectApply`，params `{projectId}`，取 `res....

<!-- MEMORY_FIELDS
{
  "event_name": "Adição da consulta de solicitações por projeto",
  "goal": "Registrar consulta",
  "summary": "Em 2026-12-08, `src/pages_sinking_fund/api.js` recebeu `fetchProjectApplyList(projectId)`, chamando `GET /autonomy/publicity/owner/listProjectApply` e mapeando `res.data||res.rows` com `mapApplyRow`; a lista antiga por `houseId` permaneceu inalterada.",
  "ranges": "12",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->