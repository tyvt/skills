# diagnosi errore mark read（记录）
Durante la sessione del 2026-12-08, l'assistente ha identificato un bug reale nel codice consegnato in questa catena: announcementRead inviava un array, ma l'interceptor della richiesta firmava solo body object/string, quindi il gateway rifiutava la richiesta con errore 500; la correzione non era ancora stata decisa e andava confermato il comportamento del gateway.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...vue` | getList 映射 readFlag/msgId；列表局部渲染（不改公共 NoticeList）实现未读红点；已读状态筛选；批量标记已读调 `POST /property/msg/read`；点击条目单条标记已读 | build + agent-browser |
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:40 | | 7 | `src/api/property.js` | 新增 announcementRead(msgIds) 调 `/property/msg/read` | build |
[Notice: Match starts at D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:40; context follows.]
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:39 | | 6 | `src/pages_common/announcement/index.vue` | getList 映射 readFlag/msgId；列表局部渲染（不改公共 NoticeList）实现未读红点；已读状态筛选；批量标记已读调 `POST /property/msg/read`；点击条目单条标记已读 | build + agent-browser |
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:40 | | 7 | `src/api/property.js` | 新增 announcementRead(msgIds) 调 `/property/msg/read` | build |
D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:41 |...
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The mark-read 500 is a genuine bug in code we delivered this chain: `announcementRead` posts an array, but the request interceptor only signs `object`/`string` bodies, so the gateway rejects it. Let me confirm the gateway's signing behavior before deciding the fix.

<!-- MEMORY_FIELDS
{
  "event_name": "diagnosi errore mark read",
  "goal": "diagnosi errore lettura",
  "summary": "Durante la sessione del 2026-12-08, l'assistente ha identificato un bug reale nel codice consegnato in questa catena: announcementRead inviava un array, ma l'interceptor della richiesta firmava solo body object/string, quindi il gateway rifiutava la richiesta con errore 500; la correzione non era ancora stata decisa e andava confermato il comportamento del gateway.",
  "ranges": "25-31,42",
  "source_extraction_id": "77ea723421d642deae2fa3f3eaba23ee",
  "version": 1,
  "memory_type": "events"
}
-->