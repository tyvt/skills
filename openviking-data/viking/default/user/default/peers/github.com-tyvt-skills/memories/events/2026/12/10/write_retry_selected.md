# 摘要
On 2026-12-10, the user selected modifying the script to add write retries as the fix approach for the OpenViking batch write failure.
# 2026-12-10 (Thursday) ChatLog:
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
**user [peer=github.com-tyvt-skills]**: {"answers":[{"id":"fix","selected":["改脚本加写入重试（推荐）"]}]}
**assistant [peer=github.com-tyvt-skills]**: 收到，改脚本加写入重试。先查全计划所需事实（一次收窄），再写计划送审。


<!-- MEMORY_FIELDS
{
  "event_name": "write_retry_selected",
  "goal": "Select fix approach",
  "summary": "On 2026-12-10, the user selected modifying the script to add write retries as the fix approach for the OpenViking batch write failure.",
  "ranges": "36-38",
  "source_extraction_id": "9689be53fda54dcf89473b24d051411d",
  "version": 1,
  "memory_type": "events"
}
-->