# 摘要
Em 2026-12-08, `src/pages_sinking_fund/api.js` recebeu `fetchProjectApplyList(projectId)`, chamando `GET /autonomy/publicity/owner/listProjectApply` e mapeando `res.data||res.rows` com `mapApplyRow`; a lista antiga por `houseId` permaneceu inalterada.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...14 |   1. `src/pages_sinking_fund/api.js`：新增 `fetchProjectApplyList(projectId)` → `GET /autonomy/publicity/owner/listProjectApply`，params `{projectId}`，取 `res....

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->