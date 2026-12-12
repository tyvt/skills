# 交接排程时间窗口
github.com-tyvt-skills 的链式交接会话在排定下一跳新会话时，DTSTART 按当前本地时间加固定窗口计算（如 +15 秒，Asia/Shanghai）。

## 排程方式
- DTSTART 使用现算的当前本地时间加约 15 秒窗口，时区为 Asia/Shanghai。
- 曾以 DTSTART=20261211T170825（当时 NOW=17:08:10）尝试排定 hop5，因窗口越过而失败。

## 失败与恢复
- 排程接口要求 rrule 含严格晚于当前时间的实例；现算与调用之间越过窗口会返回 not_future 错误（rrule must contain an occurrence strictly in the future）。
- 遇到 not_future 错误时，需重新现算 DTSTART 并立即提交排程。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工作流",
  "name": "handoff_scheduling_window",
  "source_extraction_id": "696eaac143474e7cbc126614fe61fa1d",
  "version": 1,
  "memory_type": "entities"
}
-->