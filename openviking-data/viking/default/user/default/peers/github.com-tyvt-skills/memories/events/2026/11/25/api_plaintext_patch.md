
# 摘要
2026-11-25，api.py 通过精确源码行替换打了补丁，避开了被工具脱敏的 137/139/328 行，使面板状态端点返回从数据库读取的明文密码。
# 2026-11-25（星期三）ChatLog：
**assistant [peer=github.com-tyvt-skills]**：迁移成功（备份、修正 10 处引用、新增 5 个账号/更新 1 个）。现在用精确源码行替换给 api.py 打补丁（避开被脱敏的行）。
**assistant [peer=github.com-tyvt-skills]**：现在把 selftest 更新为已批准的新设计（按 `index.html:57`，state 中明文是有意为之；修正陈旧的 portal/local 与端口断言）。


<!-- MEMORY_FIELDS
{
  "event_name": "api_plaintext_patch",
  "goal": "Serve plaintext from DB",
  "summary": "On 2026-11-25 api.py was patched with exact source-line replacements, avoiding the tool-masked lines 137/139/328, so the dashboard state endpoint returns plaintext passwords read from the DB.",
  "ranges": "62-66",
  "source_extraction_id": "1cd7bf829d0948d992256f29a6174125",
  "version": 1,
  "memory_type": "events"
}
-->