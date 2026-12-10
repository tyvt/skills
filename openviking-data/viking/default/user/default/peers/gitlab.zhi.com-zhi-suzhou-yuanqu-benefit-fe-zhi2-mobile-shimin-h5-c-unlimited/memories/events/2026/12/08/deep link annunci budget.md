# deep link annunci budget（记录）
Durante la sessione del 2026-12-08, il piano per 禅道1497 riportava che il push backend degli annunci di budget/consuntivo non scriveva msgUrl, quindi il C端 apriva solo il dettaglio annuncio generico; secondo 99676 occorreva cercare le domande selezionabili in base al progetto associato all'utente corrente, mostrare un popup se multiple e portare alla tab budget/consuntivo corrispondente; per il G端 il msgType=1 non richiedeva modifiche.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...context follows.]
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:14 | ## 一、前因后果
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:15 | 预算/决算维修资金使用公示挂在维修项目上，后端推送公告未写 msgUrl，C 端只能进通用公告详情；按 99676 需按当前用户关联项目查可选申请，多条弹窗选择后跳详情对应预算/决算 tab。同时禅道 106206 要求公示公告列表增加已读未读设计；后端已读表/接口已落地未提交，前端尚未消费 readFlag。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...context follows.]
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:25 | - E8 `园区物管2.0/zhi2-web-admin/src/views/home/index.vue:353-357`、`msg/msg/index.vue:123-129`：G 端仅 msgType=6 用 msgUrl；本推送 msgType=1，G 端前端零改动。
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:26 | - E9 快照：前端 dev-v2 @1f57f69（干净）；...

<!-- MEMORY_FIELDS
{
  "event_name": "deep link annunci budget",
  "goal": "requisito deep link bilancio",
  "summary": "Durante la sessione del 2026-12-08, il piano per 禅道1497 riportava che il push backend degli annunci di budget/consuntivo non scriveva msgUrl, quindi il C端 apriva solo il dettaglio annuncio generico; secondo 99676 occorreva cercare le domande selezionabili in base al progetto associato all'utente corrente, mostrare un popup se multiple e portare alla tab budget/consuntivo corrispondente; per il G端 il msgType=1 non richiedeva modifiche.",
  "ranges": "7-8,10-11",
  "source_extraction_id": "77ea723421d642deae2fa3f3eaba23ee",
  "version": 1,
  "memory_type": "events"
}
-->