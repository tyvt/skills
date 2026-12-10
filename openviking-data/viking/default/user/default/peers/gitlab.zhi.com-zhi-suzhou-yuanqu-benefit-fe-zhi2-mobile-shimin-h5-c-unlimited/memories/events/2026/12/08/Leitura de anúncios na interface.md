# Leitura de anúncios na interface（记录）
Em 2026-12-08, `src/api/property.js` e `src/pages_common/announcement/index.vue` foram alterados para chamar `announcementRead`, marcar anúncios como lidos, filtrar `all/unread/read` localmente, mostrar ponto vermelho e substituir o `NoticeList` comum por renderização local.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...16 |   3. `src/api/property.js`：新增 `announcementRead(msgIds)` → `api.post('/property/msg/read', msgIds)`。
17 |   4. `src/pages_common/announcement/index.vue`：**弃用公共 NoticeList**（禁改公共组件），改为局部渲染：未读红点（`readFlag!==1`）、已读状态筛选（all/unread/read 前端局部过滤，后端 page 不支持 readFlag）、`全部标为已读` 批量调 `announcementRead`、点击单条先标读再 `goto(getAnnouncementJumpUrl(item))`；...

<!-- MEMORY_FIELDS
{
  "event_name": "Leitura de anúncios na interface",
  "goal": "Registrar interface de leitura",
  "summary": "Em 2026-12-08, `src/api/property.js` e `src/pages_common/announcement/index.vue` foram alterados para chamar `announcementRead`, marcar anúncios como lidos, filtrar `all/unread/read` localmente, mostrar ponto vermelho e substituir o `NoticeList` comum por renderização local.",
  "ranges": "16-18",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->