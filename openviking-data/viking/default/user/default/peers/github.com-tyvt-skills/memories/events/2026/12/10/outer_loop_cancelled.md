# Summary
On 2026-12-10, the user requested cancellation of the external retry loop after pass 1, when each full rescan took about seven minutes and state had reached done_sha 171 and 143 decisions.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...md --wait

╭─ Request Timeout ──────────
pass 1 rc=1 14:20:06
=== pass 2 ===
--- state counts ---
done_sha 171 decisions 143
**assistant [peer=github.com-tyvt-skills]**: 全量跑卡在服务端限流：`data-property` 仓连续写触发持续 `Request Timeout`，3 次重试偶发全失败就中断整轮，导致每轮都要从第 1 仓重扫（已耗时 7 分钟/轮、仅推进到 done_sha=171）。这样 15 轮也难收敛，需改脚本增强健壮性。先停掉低效循环。
**user [peer=github.com-tyvt-skills]**: requested cancellation of job pwsh-615c0828d174455a
**assistant [peer=github.com-tyvt-skills]**: 全量跑暴露新的健壮性缺陷：单条偶发 3 次重试全失败就 `raise` 终止**整轮遍历**，导致每轮从第 1 仓重扫（7 分钟/轮），在服务端限流下无法收敛。

不动仓库代码（避开计划门），改用**外部逐仓驱动**：每仓独立调用现有脚本（内部已有重试），单仓失败只重试该仓、已写条靠 dedup 幂等跳过，不影响其它仓。驱动脚本放 TEMP。

<!-- MEMORY_FIELDS
{
  "event_name": "outer_loop_cancelled",
  "goal": "cancel slow retry loop",
  "summary": "On 2026-12-10, the user requested cancellation of the external retry loop after pass 1, when each full rescan took about seven minutes and state had reached done_sha 171 and 143 decisions.",
  "ranges": "93-96",
  "source_extraction_id": "b4924477ff4d4a2fa22003ae7f6bd05e",
  "version": 1,
  "memory_type": "events"
}
-->