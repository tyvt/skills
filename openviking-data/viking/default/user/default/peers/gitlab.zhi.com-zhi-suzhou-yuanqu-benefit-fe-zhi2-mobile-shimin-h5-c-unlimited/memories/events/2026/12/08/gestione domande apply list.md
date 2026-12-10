# gestione domande apply list（记录）
Durante la sessione del 2026-12-08, il piano prevedeva che apply-list.vue ricevesse projectId e stage; con projectId avrebbe usato la nuova API con popup per più domande e salto diretto per una sola, senza projectId avrebbe mantenuto la lista houseId, e dopo conferma sarebbe andata a detail?applyId=<申请编号>&stage=<Y|J>, con verifica build e agent-browser.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...context follows.]
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:38 | | 5 | `src/pages_sinking_fund/apply-list.vue` | 接收 projectId+stage；有 projectId 走新接口（多条弹窗选择、单条直跳），无则维持原 houseId 列表；确认后跳 `detail?applyId=<申请编号>&stage=<Y\\|J>` | build + agent-browser |...

<!-- MEMORY_FIELDS
{
  "event_name": "gestione domande apply list",
  "goal": "piano UI domande",
  "summary": "Durante la sessione del 2026-12-08, il piano prevedeva che apply-list.vue ricevesse projectId e stage; con projectId avrebbe usato la nuova API con popup per più domande e salto diretto per una sola, senza projectId avrebbe mantenuto la lista houseId, e dopo conferma sarebbe andata a detail?applyId=<申请编号>&stage=<Y|J>, con verifica build e agent-browser.",
  "ranges": "22-23",
  "source_extraction_id": "77ea723421d642deae2fa3f3eaba23ee",
  "version": 1,
  "memory_type": "events"
}
-->