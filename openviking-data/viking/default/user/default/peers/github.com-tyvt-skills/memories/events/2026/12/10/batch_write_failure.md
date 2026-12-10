# 摘要
On 2026-12-10, a background batch decision-memory write with extract_decisions.py --wait --limit 20 repeatedly failed at estate-manage/zhi2-maintenance-0b07a0c1.md. After three retry attempts failed at the same point, the assistant stopped the retry loop and chose to diagnose that write directly rather than assuming transient API jitter.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: ...join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov 失败: write viking://user/default/memories/entities/decisions/estate-manage/zhi2-maintenance-0b07a0c1.md --from-file :: ov write viking://user/default/memories/entities/decisions/estate-manage/zhi2-maintenance-0b07a0c1.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmpvy1puqk7.md --wait

╭─ OpenViking API Error ──
[status: completed, exit code: 1]
**assistant [peer=github.com-tyvt-skills]**: 批量写入两次都在不同 URI 上触发**瞬时 `ov write` API Error**（第 1 次崩在 `data-property`，第 2 次推进到 `zhi2-maintenance`），但每次都往前推进并保存了 `done_sha`——符合文档 §8「偶发抖动、重跑即可、勿改内容/路径」的判定。这类随机瞬时错误需要多次重跑才能收敛。

不改代码、幂等安全（`done_sha` + `_ov_search_dup` 保证不重复写），改用后台循环重跑直到 rc=0：
**user [peer=github.com-tyvt-skills]**: started background job pwsh-73b29f188c9441ad
**assistant [peer=github.com-tyvt-skills]**: 后台循环已启动（最多 20 次，成功即停）。等待收敛。
**user [peer=github.com-tyvt-skills]**: ===== attempt 1 =====
[estate-manage/common-flowable] written=0 skipped=0
[estate-manage/common-framework] written=0 skipped=0
[estate-manage/common-gateway] written=0 skipped=0
[estate-manage/common-utils] written=0 skipped=0
[estate-manage/data-property] written=0 skipped=0
[estate-manage/service-expand] written=0 skipped=0
[estate-manage/zhi2-autonomy] written=0 skipped=0
[estate-manage/zhi2-benefit-api] written=0 skipped=0
[estate-manage/zhi2-benefit-server] written=0 skipped=0
[estate-manage/zhi2-credit] written=0 skipped=0
[estate-manage/zhi2-evaluation] written=0 skipped=0
[estate-manage/zhi2-external] written=0 skipped=0
attempt 1 rc=1, retry
===== attempt 2 =====
[estate-manage/common-flowable] written=0 skipped=0
[estate-manage/common-framework] written=0 skipped=0
[estate-manage/common-gateway] written=0 skipped=0
[estate-manage/common-utils] written=0 skipped=0
[estate-manage/data-property] written=0 skipped=0
[estate-manage/service-expand] written=0 skipped=0
[estate-manage/zhi2-autonomy] written=0 skipped=0
[estate-manage/zhi2-benefit-api] written=0 skipped=0
[estate-manage/zhi2-benefit-server] written=0 skipped=0
[estate-manage/zhi2-credit] written=0 skipped=0
[estate-manage/zhi2-evaluation] written=0 skipped=0
[estate-manage/zhi2-external] written=0 skipped=0
attempt 2 rc=1, retry
===== attempt 3 =====
[estate-manage/common-flowable] written=0 skipped=0
[estate-manage/common-framework] written=0 skipped=0
[estate-manage/common-gateway] written=0 skipped=0
[estate-manage/common-utils] written=0 skipped=0
[estate-manage/data-property] written=0 skipped=0
[estate-manage/service-expand] written=0 skipped=0
[estate-manage/zhi2-autonomy] written=0 skipped=0
[estate-manage/zhi2-benefit-api] written=0 skipped=0
[estate-manage/zhi2-benefit-server] written=0 skipped=0
[estate-manage/zhi2-credit] written=0 skipped=0
[estate-manage/zhi2-evaluation] written=0 skipped=0
[estate-manage/zhi2-external] written=0 skipped=0
attempt 3 rc=1, retry
===== attempt 4 =====
[status: running]
**assistant [peer=github.com-tyvt-skills]**: 3 次循环都停在同一个位置（`zhi2-external` 之后即 `zhi2-maintenance`），这不是随机抖动——**是某个确定性失败**。我抑制了 stderr 看不到真因。先停循环，直接诊断那条写入。
**user [peer=github.com-tyvt-skills]**: requested cancellation of job pwsh-73b29f188c9441ad


<!-- MEMORY_FIELDS
{
  "event_name": "batch_write_failure",
  "goal": "Diagnose repeated write failures",
  "summary": "On 2026-12-10, a background batch decision-memory write with extract_decisions.py --wait --limit 20 repeatedly failed at estate-manage/zhi2-maintenance-0b07a0c1.md. After three retry attempts failed at the same point, the assistant stopped the retry loop and chose to diagnose that write directly rather than assuming transient API jitter.",
  "ranges": "130-153",
  "source_extraction_id": "3e8649f06aa14487a3e2ef0a9a357ffe",
  "version": 1,
  "memory_type": "events"
}
-->