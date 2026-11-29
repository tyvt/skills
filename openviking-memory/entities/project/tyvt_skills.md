---
audit_status: valid
last_checked: 2026-11-29T19:19:55+08:00
verdict_note: 当前即D-/repository/skills的git仓，含memory_audit.py/openviking-data/scripts等，自描述与现状吻合
---
# Tyvt Skills
GitHub repository at D:\repository\skills that tracks origin/main, is maintained by github.com-tyvt-skills, and stores reusable DSH skills, OpenViking memory snapshots, and import scripts.

## Description and Status
- The repository self-description was audited valid at 2026-11-29T09:43:34+08:00 and rechecked valid at 2026-11-29T15:42:46+08:00 because memory_audit.py, openviking-data, scripts, dsh, other subdirectories, and git repository structure matched the described location and purpose.
- As of 2026-11-25, local main was 2 commits ahead of origin/main; after network recovery, unpushed commit 30209316 and dirty files remained unresolved, and the batch 2 draft awaited the user's decision; related card: tyvt_skills_20261114.
- Pushed commits: 2026-11-13 75d14ff5; 2026-11-10 86279dd0 (zentao-analyzer SKILL.md submodule status); 2026-11-14 b3b9a7a1 (plan and batch 1 verification), ca2a29d9 (batch 1 configuration implementation), 21766e33 (six fixes), 4e25406e (second cleanup).

## Reviews and Usage
- On 2026-11-13, a full review covered 19 skill directories and 10 dsh plugins; after grill-me, i-have-adhd, and long-form-corpus-rewrite were deleted on 2026-11-04, real skills with SKILL.md fell from 8 to 5; report at .task-state\REVIEW-2026-11-13.md.
- On 2026-11-13, ratings were instruction skills 8A/4B/0C, script skill zentao-analyzer C, and dsh plugins mostly A; P0 runtime/large-binary issues included tool-error-today.json and duplicate PNGs.
- On 2026-11-14, invocation counts were zentao-analyzer 128, decision-options 22, token-frugal 7, tool-call-hygiene 4, tdd 1; on 2026-11-04, ~/.dsh/sessions had 1602 multi-frame zstd logs.

## Audit Pointers
- Detailed OpenViking memory-audit history, invalid verdicts, skipped writebacks, and handoff chains are recorded in the OpenViking Memory Audit entity; no audit round changed memory body semantics, deleted memories, committed git changes, modified project code, or ran builds/tests.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "tyvt_skills",
  "source_extraction_id": "e38c08b00c954cba9b5b8476b4c96643",
  "source_extraction_ids": [
    "06401e30356f44b7931a89723cf979f0",
    "56afe6d268ed4224b7de33d546af5e42"
  ],
  "version": 75,
  "memory_type": "entities"
}
-->