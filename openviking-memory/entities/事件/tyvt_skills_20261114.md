# tyvt_skills 2026-11-14 Work Record
The tyvt_skills repository had a 2026-11-14 fix implementation and tool-trimming event.

## Audit Metadata
- Audit status: valid; last checked at 2026-11-30T08:06:16+08:00.
- The 2026-11-30 verdict said a real-machine check confirmed commits `21766e33` (six fix groups) and `4e25406e` existed.
- The verdict noted `.gitignore` additions for `_bak_`, `tool-error-today.json`, and `zentao_file_21`; README aligned the skill list and included `dsh-explore` and `agent-cost-hygiene`.
- The verdict noted `plan-gate` changed from fail-open to block, `agent-cost-hygiene` thresholds pointed to `dsh-token-policy`, and the `token-models` selftest file existed.
- The verdict noted `zentao_fetch.py`, `zentao_resolve.py`, and `validate-offtask.ps1` were deleted, and the work record was consistent.

## Fix Implementation
- Six fix groups touched 13 files with selftests all green and were committed as `21766e33` and pushed to `origin/main`.
- The fix groups covered repository hygiene (`.gitignore` for `_bak_*`, `tool-error-today.json`, `zentao_file_21*`), documentation drift (README aligned to 17 skills and `dsh-explore` hook renamed), and configuration/comments (`plan-gate` fail-open to block; headless stopped the three Cursor models).
- The fix groups also changed hardcoded paths to env/relative paths, deduplicated `agent-cost-hygiene` thresholds to point to `dsh-token-policy`, and added tests (`token-models` selftest 21/21).
- A second commit `4e25406e` was pushed to `origin/main`, deleting `zentao_fetch.py`, `zentao_resolve.py`, and `validate-offtask.ps1` and fixing references.
- An audit at 2026-11-28T04:19:55+08:00 judged the record valid by using `git cat-file` to confirm both commits, README mentions of `dsh-explore` and `agent-cost-hygiene`, and consistency with the work record.

## Tool Trimming
- The 2026-11-14 tool-trimming batch 2 draft was `.plan/p1a-batch2-session-workflow-20261114.md` and covered `session_query` plus workflow.
- The draft was pending the user's decision.


<!-- MEMORY_FIELDS
{
  "category": "事件",
  "name": "tyvt_skills_20261114",
  "source_extraction_id": "624cfc720b04467c8385c3ef3c911067",
  "source_extraction_ids": [
    "06401e30356f44b7931a89723cf979f0",
    "56afe6d268ed4224b7de33d546af5e42"
  ],
  "version": 3,
  "memory_type": "entities"
}
-->