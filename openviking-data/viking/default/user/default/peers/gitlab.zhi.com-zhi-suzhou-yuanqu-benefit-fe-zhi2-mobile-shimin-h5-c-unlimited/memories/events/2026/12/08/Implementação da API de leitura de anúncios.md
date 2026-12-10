# Implementação da API de leitura de anúncios（记录）
Em 2026-12-08, `zhi2-property` recebeu alterações não commitadas em `MsgController.java` e `MsgServiceImpl.java` para `POST /property/msg/read`, com `readFlag` 0=não lido e 1=lido.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...12 | - zhi2-property 已读后端（未提交，纳入交付）：`MsgController.java:43-69`、`MsgServiceImpl.java:79-193`；readFlag：0=未读 / 1=已读（`AnnouncementVo.java:25`、`MsgServiceImpl.java:154`）；`POST /property/msg/read` 入参 `List<Long> msgIds`。
13 | - **本会话新增（Hop=2，已落盘，勿重做）**：
14 |   1. `src/pages_sinking_fund/api.js`：新增 `fetchProjectApplyList(projectId)` → `GET /autonomy/publicity/owner/listProjectApply`，params `{projectId}`，取 `res....

<!-- MEMORY_FIELDS
{
  "event_name": "Implementação da API de leitura de anúncios",
  "goal": "Registrar API de leitura",
  "summary": "Em 2026-12-08, `zhi2-property` recebeu alterações não commitadas em `MsgController.java` e `MsgServiceImpl.java` para `POST /property/msg/read`, com `readFlag` 0=não lido e 1=lido.",
  "ranges": "10-12",
  "source_extraction_id": "d5cc84b3ecd746ebbcbc1abc80a7e721",
  "version": 1,
  "memory_type": "events"
}
-->