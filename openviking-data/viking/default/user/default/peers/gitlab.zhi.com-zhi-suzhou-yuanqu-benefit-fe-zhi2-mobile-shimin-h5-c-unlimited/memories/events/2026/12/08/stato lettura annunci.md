# stato lettura annunci（记录）
Durante la sessione del 2026-12-08, il piano per 禅道106206 richiedeva un design read/unread nell'elenco annunci; la tabella e le API backend erano già implementate ma non ancora committate, e il frontend non consumava readFlag; /page restituiva AnnouncementVo e POST /read accettava List<Long> msgIds.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...按 99676 需按当前用户关联项目查可选申请，多条弹窗选择后跳详情对应预算/决算 tab。同时禅道 106206 要求公示公告列表增加已读未读设计；后端已读表/接口已落地未提交，前端尚未消费 readFlag。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...D:\plan\园区V2H5\zt1497-msgurl-select-apply-20261208-1115.md:27 | - E10 `zhi2-property/.../MsgController.java:43-69`：`/page` 返回 `AnnouncementVo`、`POST /read` 接受 `List<Long> msgIds`；`MsgServiceImpl.java:144-158` 回填 readFlag，:164-193 幂等标记已读。...

<!-- MEMORY_FIELDS
{
  "event_name": "stato lettura annunci",
  "goal": "requisito stato lettura",
  "summary": "Durante la sessione del 2026-12-08, il piano per 禅道106206 richiedeva un design read/unread nell'elenco annunci; la tabella e le API backend erano già implementate ma non ancora committate, e il frontend non consumava readFlag; /page restituiva AnnouncementVo e POST /read accettava List<Long> msgIds.",
  "ranges": "8,13-14",
  "source_extraction_id": "77ea723421d642deae2fa3f3eaba23ee",
  "version": 1,
  "memory_type": "events"
}
-->