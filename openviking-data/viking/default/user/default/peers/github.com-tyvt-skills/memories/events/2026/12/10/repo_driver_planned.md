# Summary
On 2026-12-10, after the retry loop was cancelled, the assistant proposed an external TEMP per-repository driver so each repo runs the existing script independently, failures retry only that repo, and dedup skips already written decisions without changing repository code.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: requested cancellation of job pwsh-615c0828d174455a
**assistant [peer=github.com-tyvt-skills]**: 全量跑暴露新的健壮性缺陷：单条偶发 3 次重试全失败就 `raise` 终止**整轮遍历**，导致每轮从第 1 仓重扫（7 分钟/轮），在服务端限流下无法收敛。

不动仓库代码（避开计划门），改用**外部逐仓驱动**：每仓独立调用现有脚本（内部已有重试），单仓失败只重试该仓、已写条靠 dedup 幂等跳过，不影响其它仓。驱动脚本放 TEMP。

<!-- MEMORY_FIELDS
{
  "event_name": "repo_driver_planned",
  "goal": "plan repo driver",
  "summary": "On 2026-12-10, after the retry loop was cancelled, the assistant proposed an external TEMP per-repository driver so each repo runs the existing script independently, failures retry only that repo, and dedup skips already written decisions without changing repository code.",
  "ranges": "95-96",
  "source_extraction_id": "b4924477ff4d4a2fa22003ae7f6bd05e",
  "version": 1,
  "memory_type": "events"
}
-->