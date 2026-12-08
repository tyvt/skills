# Summary
Em 2026-12-08, o backend msgUrl em `zhi2-autonomy` foi alterado: orçamento(1) e balanço final(3) passaram a usar `relBusinessId` para gerar `/pages_sinking_fund/apply-list?projectId=<id>&stage=Y|J`; a URL de estimativa permaneceu inalterada.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...**用户已确认三项（实施+已读UI+后端分支 yuanqu-wg），禁止再问。**
11 | - 后端 msgUrl 改动（hop1 已完成并复核）：`zhi2-autonomy/.../PublicityMaintenanceCallBackServiceImpl.java:72-112`，概算 URL 逐字不变；预算(1)→Y、决算(3)→J，用 `relBusinessId` 生成 `/pages_sinking_fund/apply-list?projectId=<id>&stage=Y|J`。
12 | - zhi2-property 已读后端（未提交，纳入交付）：`MsgController.java:43-69`、`MsgServiceImpl.java:79-193`；readFlag：0=未读 / 1=已读（`AnnouncementVo....

<!-- MEMORY_FIELDS
{
  "event_name": "Alteração do msgUrl para orçamento e balanço final",
  "goal": "Registrar mudança de URL",
  "summary": "Em 2026-12-08, o backend msgUrl em `zhi2-autonomy` foi alterado: orçamento(1) e balanço final(3) passaram a usar `relBusinessId` para gerar `/pages_sinking_fund/apply-list?projectId=<id>&stage=Y|J`; a URL de estimativa permaneceu inalterada.",
  "ranges": "8-10",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->