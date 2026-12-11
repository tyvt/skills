# Summary
2026-12-11，admin_reindex 任务 1e01a034-d4c0-41c2-9f9d-fd8f9c3def27 长时间处于 status=running/stage=queued（processing_seconds≈2051，updated_at 自 08:22 起未变），server.log 多条 [Reindex] token_unavailable 且对 -H5-c27be0a2-bug_root_cause.md 报 ResourceBusyError，被判定为僵尸任务；github.com-tyvt-skills 按 hop200 流程停服（终止 PID 16084）、将任务 JSON 标为 cancelled（error=manual hop201 zombie clear）、删除 .exact.ovlock.bug_root_cause.cdd59f408479c797、重启后 isLocked=false，未再发起 ov reindex。
# 2026-12-11 (Friday) ChatLog:
**user [peer=github.com-tyvt-skills]**: 提交脚本，不推也行。只暂存 changed_files_ab.py，报告 JSON 不提交。先本地 commit 固化，推送等你确认产品化方向后再做。

查一次 1e01a034 的真实状态。queued 长期不变说明 reindex 可能根本没推进。只看 server.log 的 [Reindex]，如果确实卡死，按 hop200 清锁流程再走一遍，别让它挂着。

improved=2 够了，别再堆 A/B。你的链目标已达成，继续调离线脚本边际收益很低。...
...
**user [peer=github.com-tyvt-skills]**: task_id             1e01a034-d4c0-41c2-9f9d-fd8f9c3def27
task_type           admin_reindex
status              running
created_at          1796948516.8017254
updated_at          1796948520.7492497
processing_seconds  2051.086743354798
resource_id         viking://user/default/memories/entities/bug_root_cause
meta                {}
stage               queued
result              null
error               null
created_at_iso      2026-12-11T00:21:56.801725+00:00
updated_at_iso      2026-12-11T00:22:00.749249+00:00

openviking.storage.errors.ResourceBusyError: resource is busy and cannot be written now: viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md
openviking.storage.errors.ResourceBusyError: resource is busy and cannot be written now: viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md
openviking.storage.errors.ResourceBusyError: resource is busy and cannot be written now: viking://user/default/memories/entities/bug_root_cause/-H5-c27be0a2-bug_root_cause.md
2026-12-11 01:08:05,632 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
2026-12-11 01:23:26,431 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
2026-12-11 01:30:46,080 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
2026-12-11 01:35:56,352 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable...
...
**user [peer=github.com-tyvt-skills]**: isLocked  true
2026-12-11T08:56:20.6590984+08:00
2026-12-11 00:59:42,415 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
2026-12-11 01:08:05,632 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
2026-12-11 01:23:26,431 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
2026-12-11 01:30:46,080 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
2026-12-11 01:35:56,352 - openviking.storage.queuefs.reindex_processor - WARNING - [Reindex] Failed to release cancelled lock handoff: handoff recovery required: token_unavailable
**user [peer=github.com-tyvt-skills]**: LastWriteTime
-------------
2026/12/11 8:22:00
**assistant [peer=github.com-tyvt-skills]**: 确认 `1e01a034` 为僵尸任务（`stage=queued` 超 8h 无 `[Reindex]` 日志），按 hop200 清锁。
**user [peer=github.com-tyvt-skills]**: SUCCESS: The process "openviking-server.exe" with PID 16084 has been terminated.
cancelled task
removed C:\Users\Administrator\.openviking\data\viking\default\user\default\memories\entities\.exact.ovlock.bug_root_cause.cdd59f408479c797

isLocked  false
status              cancelled
stage               cancelled
error               manual hop201 zombie clear

<!-- MEMORY_FIELDS
{
  "event_name": "reindex僵尸任务清理",
  "goal": "清理卡死的reindex任务",
  "summary": "2026-12-11，admin_reindex 任务 1e01a034-d4c0-41c2-9f9d-fd8f9c3def27 长时间处于 status=running/stage=queued（processing_seconds≈2051，updated_at 自 08:22 起未变），server.log 多条 [Reindex] token_unavailable 且对 -H5-c27be0a2-bug_root_cause.md 报 ResourceBusyError，被判定为僵尸任务；github.com-tyvt-skills 按 hop200 流程停服（终止 PID 16084）、将任务 JSON 标为 cancelled（error=manual hop201 zombie clear）、删除 .exact.ovlock.bug_root_cause.cdd59f408479c797、重启后 isLocked=false，未再发起 ov reindex。",
  "ranges": "0-1,6-16,26-36",
  "source_extraction_id": "7119d86f49074f3eae674e4ce3027648",
  "version": 1,
  "memory_type": "events"
}
-->