# 摘要
于 2026-12-10, OpenViking status_counts were running 2, completed 37, pending 9, cancelled 1, and failed 1; admin_reindex task 7fef9c2f-2b73-44d8-907b-5921b88ab18e was queued on bug_root_cause for about 8 minutes, so the assistant advised running ov wait before canceling and rebuilding the reindex.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: status_counts {'running': 2, 'completed': 37, 'pending': 9, 'cancelled': 1, 'failed': 1}
pending content_write e2da7549 None oot_cause/-V3-87b10c4e-bug_root_cause.md
pending content_write c71e380e None ot_cause/-V3--c57b437e-bug_root_cause.md
pending content_write 7032d36f None oot_cause/-C--3dee5abd-bug_root_cause.md
pending content_write a3c72c6c None mobile-shimin-1ffe880b-bug_root_cause.md
pending content_write 40dbb417 None 5-c-unlimited-43cac42c-bug_root_cause.md
pending content_write a3a46d01 None oot_cause/-H5-ca03a468-bug_root_cause.md
pending content_write fd5691a3 None oot_cause/-H5-c27be0a2-bug_root_cause.md
pending content_write ee904fe2 None es/entities/bug_fix/test-hop198-probe.md
pending content_write 21757243 None entities/bug_fix/hop197-probe-bug_fix.md
running session_commit d08d72c1 None ion-0a35fea6-de65-4a34-856d-7c2b45c9f617
running admin_reindex 7fef9c2f queued default/memories/entities/bug_root_cause
**assistant [peer=github.com-tyvt-skills]**: reindex 已挂起约 8 分钟（`stage=queued`），另有 9 个 `content_write` pending。先 `ov wait` 排空队列，再按需取消并重建 reindex。


<!-- MEMORY_FIELDS
{
  "event_name": "reindex_queue_stalled",
  "goal": "Track reindex backlog",
  "summary": "On 2026-12-10, OpenViking status_counts were running 2, completed 37, pending 9, cancelled 1, and failed 1; admin_reindex task 7fef9c2f-2b73-44d8-907b-5921b88ab18e was queued on bug_root_cause for about 8 minutes, so the assistant advised running ov wait before canceling and rebuilding the reindex.",
  "ranges": "44-50",
  "source_extraction_id": "825e22090e524c94a515d094b641d4d8",
  "version": 1,
  "memory_type": "events"
}
-->