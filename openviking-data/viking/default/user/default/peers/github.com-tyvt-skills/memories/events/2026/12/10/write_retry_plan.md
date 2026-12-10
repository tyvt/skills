# Summary
On 2026-12-10, github.com-tyvt-skills approved a low-risk plan (session-c0e95e91, approved_version 1, human_confirmed true) to add retry with backoff to the direct `ov write` call at scripts/memory-pipeline/extract_decisions.py:162, because batch `extract_decisions.py --wait --limit 20` runs hit a transient OpenViking API Error on the 2nd or 3rd entry and the script exited without retry; identical manual `ov write` of the same content and URI returned rc=0 and single-repo `--only` succeeded, so the cause was judged to be server-side continuous-write rate limiting or jitter rather than a content or path problem. Supporting evidence: write_memory.py:30-34 raises RuntimeError on a nonzero return code, and _state_save at extract_decisions.py:222-223 leaves the repository's written SHA unflushed when a mid-write error occurs.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: <path>D:\plan\skills\session-c0e95e91-430b-45f9-9216-01c51b824bf6.md</path>
<type>file</type>
<content>
1: ---
2: status: approved
3: human_confirmed: true
4: approved_sha256: 791d70a38886d28db1912e19328ad326abf9b31775dad35edf017f261a2c71c8
5: approved_version: 1
6: risk: low
7: review_override: false
8: session: session-c0e95e91-430b-45f9-9216-01c51b824bf6
9: title: 决策记忆批量写入增加 ov write 重试
10: ---
11:
12: # 决策记忆批量写入增加 ov write 重试
13:
14: ## 一、前因后果
15: 批量写入 `extract_decisions.py --wait --limit 20` 连续 `ov write` 时在第 2/3 条触发瞬时 `OpenViking API Error`，脚本无重试直接抛异常退出，导致批量任务无法收敛。同内容同 URI 手写 `ov write` rc=0、单仓 `--only` 也成功，判定为服务端连续写限流/抖动，非内容或路径问题。给写入加重试+退避即可根治。
16:
17: ## 二、现状与证据
18: - E1 `scripts/memory-pipeline/extract_decisions.py:162`：`ov(["write", f"{URI_PREFIX}{did}.md", "--from-file", tmp, "--wait"])` 单次调用，无重试。
19: - E2 `scripts/memory-pipeline/write_memory.py:30-34`：`ov()` 在 `returncode != 0` 时直接 `raise RuntimeError`，无重试。
20: - E3 `scripts/memory-pipeline/extract_decisions.py:222-223`：`_state_save` 在每仓循环末，写入中途抛错则本仓已写 SHA 未落盘。
21: - E4 实测：重跑卡点逐条后移（data-property-09c922fc → zhi2-maintenance-0b07a0c1 → f97946d9），失败条手写同内容同 URI rc=0（written_bytes=566, vector complete）。
22: - E5 `scripts/memory-pipeline/extract_decisions.py:198` CLI `--limit` 每仓最多决策数；`--wait` 才实际写。
23:
24: ## 三、实施方案

(Showing lines 1-24 of 40. Use offset=25 to continue.)
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "write_retry_plan",
  "goal": "Approve write retry plan",
  "summary": "On 2026-12-10, github.com-tyvt-skills approved a low-risk plan (session-c0e95e91, approved_version 1, human_confirmed true) to add retry with backoff to the direct `ov write` call at scripts/memory-pipeline/extract_decisions.py:162, because batch `extract_decisions.py --wait --limit 20` runs hit a transient OpenViking API Error on the 2nd or 3rd entry and the script exited without retry; identical manual `ov write` of the same content and URI returned rc=0 and single-repo `--only` succeeded, so the cause was judged to be server-side continuous-write rate limiting or jitter rather than a content or path problem. Supporting evidence: write_memory.py:30-34 raises RuntimeError on a nonzero return code, and _state_save at extract_decisions.py:222-223 leaves the repository's written SHA unflushed when a mid-write error occurs.",
  "ranges": "24-33",
  "source_extraction_id": "008aedc59852488aa1970a996401cebc",
  "version": 1,
  "memory_type": "events"
}
-->