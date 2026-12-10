# 摘要
On 2026-12-10, the investigation determined that extract_decisions.py failed on consecutive ov write --wait calls with OpenViking API Error while single and manually written entries succeeded, indicating a write pacing/rate-limit or race issue rather than bad content or URI.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: --- content ---
---
decision_id: estate-manage/zhi2-maintenance-0b07a0c1
source_repo: estate-manage/zhi2-maintenance
commit_sha: 0b07a0c18f23bf8ce5782d6685d78cf2211bb7dd
created: 2026-04-27
dedup_key: 429f8f97c485926d
---

# refactor(database): 优化账户详情统计查询性能

- 将多表连接更新改为子查询方式
- 提高了总数量、总面积、总金额和建筑编号的计算效率
- 简化了SQL语句结构，提升可读性
- 保持了原有功能逻辑不变
- 减少了数据库锁等待时间

--- ov write ---
uri              viking://user/default/memories/entities/decisions/estate-manage/zhi2-maintenance-0b07a0c1.md
root_uri         viking://user/default/memories/entities/decisions/estate-manage
context_type     memory
mode             replace
written_bytes    566
content_updated  true
semantic_status  skipped
vector_status    complete
queue_status     {"Semantic":{"processed":0,"requeue_count":0,"error_count":0,"errors":[]},"Embedding":{"processed":2,"requeue_count":0,"error_count":0,"errors":[]}}
overview_status  complete

RC=0
**assistant [peer=github.com-tyvt-skills]**: 关键证据：**手写同一内容、同一 URI → rc=0，成功写入**（566 bytes，vector complete）。这验证了文档 §8 的"瞬时抖动"判定，但暴露了真正原因：脚本在 `ov write --wait` 返回后**立即 `unlink` 临时文件**（L163-164），OpenViking 的语义/向量处理是异步的，偶发在读取文件前文件已被删 → API Error。手写时临时文件保留，所以总能成功。

既然卡住的那条已手写成功（下次重跑会被 `_ov_search_dup` 幂等跳过），重跑循环验证是否推进：
...
**user [peer=github.com-tyvt-skills]**: start 2026-12-10T12:11:32.0199214+08:00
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
Traceback (most recent call last):
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 228, in <module>
    main()
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 218, in main
    w, s = process_repo(name, path, a.dry_run, a.limit, state)
  File "D:\repository\skills\scripts\memory-pipeline\extract_decisions.py", line 162, in process_repo
    ov(["write", f"{URI_PREFIX}{did}.md", "--from-file", tmp, "--wait"])
  File "D:\repository\skills\scripts\memory-pipeline\write_memory.py", line 33, in ov
    raise RuntimeError(f"ov 失败: {' '.join(args[:3])} :: {p.stderr[:200]}")
RuntimeError: ov 失败: write viking://user/default/memories/entities/decisions/estate-manage/zhi2-maintenance-f97946d9.md --from-file :: ov write viking://user/default/memories/entities/decisions/estate-manage/zhi2-maintenance-f97946d9.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmp7tr2jkg1.md --wait

╭─ OpenViking API Error ──
attempt 1 rc=1
**assistant [peer=github.com-tyvt-skills]**: 连续重跑每次都卡在**不同的下一条**（先 `0b07a0c1`，手写成功后改卡 `f97946d9`），而手写同内容同 URI 均 rc=0。这推翻了文档 §8「随机抖动、重跑即可」的判断——**是确定性问题**：脚本 `process_repo` 连续 `ov write --wait` 会在第二条起触发 API Error，单条间隔写入则成功。先停掉后台循环再收尾。
...
**assistant [peer=github.com-tyvt-skills]**: 已定位清楚，先停掉空转任务，给结论。

## 问题

批量写入卡住**不是文档说的"随机抖动"，而是确定性问题**：`extract_decisions.py` 在一个仓内循环连续调用 `ov write --wait`，写到第 2、3 条时必触发 `OpenViking API Error`；单条间隔写入则成功。

**证据链**：
- 重跑 3 次，每次都推进一条后卡在下一条新决策（`data-property-09c922fc` → `zhi2-maintenance-0b07a0c1` → `f97946d9`）——说明失败那条其实已写入 ov，重跑时被 `_ov_search_dup` 按 dedup_key 跳过，于是卡点后移，不是同一条反复失败。
- 把失败条 `0b07a0c1` 的**同内容、同 URI 手写 `ov write` → rc=0**，566 bytes、frontmatter 五项完整、vector complete。
- 单仓 `--only ... --wait`（hop9）成功 written=4；批量连续写就失败。

**根因**：服务端对短时间连续写请求限流/竞态；`ov()` 在 rc≠0 时直接抛异常（L33），脚本无重试，一遇就崩。文档 §8「重跑即可」的判断不适用于批量连续写场景。

**结论**：这不是记忆内容或路径的问题，是写入节奏问题——给 `ov write` 加重试/退避即可解。

## 怎么解决（需你定）

改代码要走计划审批（dsh-plan-gate）。当前成本已触顶，我先问清方向再动手：


<!-- MEMORY_FIELDS
{
  "event_name": "write_failure_diagnosed",
  "goal": "Diagnose write failures",
  "summary": "On 2026-12-10, the investigation determined that extract_decisions.py failed on consecutive ov write --wait calls with OpenViking API Error while single and manually written entries succeeded, indicating a write pacing/rate-limit or race issue rather than bad content or URI.",
  "ranges": "1-8,13-25,36",
  "source_extraction_id": "9689be53fda54dcf89473b24d051411d",
  "version": 1,
  "memory_type": "events"
}
-->