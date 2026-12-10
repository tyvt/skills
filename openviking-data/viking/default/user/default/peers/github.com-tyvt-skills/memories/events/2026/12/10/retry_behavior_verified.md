# 摘要
On 2026-12-10, integration logs showed `extract_decisions.py --wait --limit 20` catching `OpenViking API Error` and `Request Timeout` failures, printing `[retry] ... attempt=1/3` and `attempt=2/3` with `delay=2s`, and continuing with `ov write` subprocesses instead of crashing immediately.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: [stderr]
[retry] uri=viking://user/default/memories/entities/decisions/-G/zhi2-web-admin-6fc3bb94.md attempt=1/3 delay=2s err=entities/decisions/-G/zhi2-web-admin-6fc3bb94.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmphheey4e_.md --wait

╭─ OpenViking API Error ───────────────
[status: running]
**assistant [peer=github.com-tyvt-skills]**: 重试逻辑生效了——捕获到 `OpenViking API Error` 并打印 `[retry] attempt=1/3`，脚本没有崩、继续退避重试。等待收敛。
...
**user [peer=github.com-tyvt-skills]**: [stderr]
[retry] uri=viking://user/default/memories/entities/decisions/-C--b6f1ebe8.md attempt=1/3 delay=2s err=entities/decisions/-C--b6f1ebe8.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpfekjsdbg.md --wait

╭─ Request Timeout ──────────────────────────────────
[retry] uri=viking://user/default/memories/entities/decisions/-C--29d5d7a5.md attempt=1/3 delay=2s err=entities/decisions/-C--29d5d7a5.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpqy8bhwci.md --wait

╭─ OpenViking API Error ─────────────────────────────
[retry] uri=viking://user/default/memories/entities/decisions/-V3--b316aba8.md attempt=1/3 delay=2s err=entities/decisions/-V3--b316aba8.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp4l56gwin.md --wait

╭─ OpenViking API Error ────────────────────────────
[retry] uri=viking://user/default/memories/entities/decisions/-web-f96e2686.md attempt=1/3 delay=2s err=entities/decisions/-web-f96e2686.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpa0063go0.md --wait

╭─ OpenViking API Error ────────────────────────────
[retry] uri=viking://user/default/memories/entities/decisions/-web-f96e2686.md attempt=2/3 delay=2s err=entities/decisions/-web-f96e2686.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpa0063go0.md --wait

╭─ OpenViking API Error ────────────────────────────
[status: running]
**assistant [peer=github.com-tyvt-skills]**: 重试持续生效（多条 `[retry]` 后脚本继续推进，未再中途崩溃）。仍有一个疑似卡死的全量导入进程 33072，但文档明确要求不动它。继续等批量写入收敛。
...
**user [peer=github.com-tyvt-skills]**: ...[锡山物管V0] written=0 skipped=0
[stderr]
[retry] uri=viking://user/default/memories/entities/decisions/-/zhi2-web-admin-516cad47.md attempt=1/3 delay=2s err=entities/decisions/-/zhi2-web-admin-516cad47.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpx30puwz0.md --wait

╭─ OpenViking API Error ────────────────
[retry] uri=viking://user/default/memories/entities/decisions/-/zhi2-web-admin-5beaa2b1.md attempt=1/3 delay=2s err=entities/decisions/-/zhi2-web-admin-5beaa2b1.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp4kfrgq83.md --wait

╭─ OpenViking API Error ────────────────
[retry] uri=viking://user/default/memories/entities/decisions/-/zhi2-web-admin-5beaa2b1.md attempt=2/3 delay=2s err=entities/decisions/-/zhi2-web-admin-5beaa2b1.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp4kfrgq83.md --wait...


<!-- MEMORY_FIELDS
{
  "event_name": "retry_behavior_verified",
  "goal": "Verify write retry logic",
  "summary": "On 2026-12-10, integration logs showed `extract_decisions.py --wait --limit 20` catching `OpenViking API Error` and `Request Timeout` failures, printing `[retry] ... attempt=1/3` and `attempt=2/3` with `delay=2s`, and continuing with `ov write` subprocesses instead of crashing immediately.",
  "ranges": "9-10,18-23,55-57",
  "source_extraction_id": "40a60b93d9b94a529552bec4826f895c",
  "version": 1,
  "memory_type": "events"
}
-->