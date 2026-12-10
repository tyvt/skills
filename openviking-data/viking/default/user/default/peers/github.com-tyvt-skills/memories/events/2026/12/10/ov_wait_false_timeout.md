# Summary
On 2026-12-10, `ov write --wait` was found to systematically time out after about 60 seconds even though the write landed and the memory was readable; a plain `ov write` without `--wait` succeeded in about 1 second. This false-timeout acknowledgment bug made the decision-extraction driver loop without advancing its saved state.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: WRITE FAIL elapsed=60.1s err=ov write viking://user/default/memories/entities/decisions/estate-manage/data-property-1d4e8751.md --from-file C:\Users\ADMINI~1\AppData\Local\Temp\tmppntq_ev1.md --wait

╭─ Request Timeout ──────────
**assistant [peer=github.com-tyvt-skills]**: Root cause found: `ov write --wait` hangs 60s then times out, yet the memory already exists in ov. This is a false-timeout loop — writes land but the CLI waits for server processing that never acknowledges. Let me verify the memory is actually stored.
**user [peer=github.com-tyvt-skills]**: ---
decision_id: estate-manage/data-property-1d4e8751
source_repo: estate-manage/data-property
commit_sha: 1d4e8751e8a6dc6f23ccecf00adcf02b3eb7c365
created: 2026-04-23
dedup_key: f2ca06d3489252a7
---

# Merge branch 'feature/feat-35603' into 'develop/v2.6.1'

refactor(controller): 将维护模块控制器路径从maintenance更改为dataProperty

See merge request zhishu/wuguan/data-property!6
**assistant [peer=github.com-tyvt-skills]**: Writes land but `ov write --wait` times out at 60s under a saturated server — causing false-timeout loops. Let me check whether the stuck PID 33072 is saturating the server and whether a plain write (no `--wait`) lands fast, in one call.
**user [peer=github.com-tyvt-skills]**: PID33072 alive cpu=0.0625 ws=14MB start=11:24
NOWAIT OK did=estate-manage/data-property-1d4e8751
elapsed_ms=971 exit=0
**assistant [peer=github.com-tyvt-skills]**: **Root cause confirmed**: `ov write --wait` systematically times out at 60s (PID 33072 is idle, not saturating), but the write **lands** — the memory is readable, and a plain `ov write` (no `--wait`) succeeds in ~1s. The driver loops on false timeouts and never advances state because `process_repo` saves state only after a full repo completes.

The doc's driver is therefore non-convergent as-is. I'll run a TEMP driver that reuses all of `extract_decisions.py`'s content/URI/dedup/state logic but overrides only the broken `--wait` acknowledgement — no repo files touched.

<!-- MEMORY_FIELDS
{
  "event_name": "ov_wait_false_timeout",
  "goal": "Diagnose write timeout",
  "summary": "On 2026-12-10, `ov write --wait` was found to systematically time out after about 60 seconds even though the write landed and the memory was readable; a plain `ov write` without `--wait` succeeded in about 1 second. This false-timeout acknowledgment bug made the decision-extraction driver loop without advancing its saved state.",
  "ranges": "72-79",
  "source_extraction_id": "0eb0bd6a01df4fb78e8778fe9dbc7479",
  "version": 1,
  "memory_type": "events"
}
-->