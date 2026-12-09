# ZenTao Bug 7252/7253 Flood Five-Subject Pre-Flood Inspection Split
Suzhou flood C-end H5 (zhi2-mobile-query-h5-c) task to dynamically show pre-flood inspection entries by G-end menu permissions, jump with subject, and use /v2.0 API paths; as of 2026-12-04 it is at handoff chain bug7252-flood-five-subject hop7, with the post-change build passed and the frontend verification gate still pending.

## Goal And Scope
- ZenTao 7252/7253: split pre-flood inspection into five subjects; dynamically show entries by G-end menu permissions, jump with `subject`, and prefix API paths with `/v2.0`.
- Target project is the flood C-end (zhi2-mobile-query-h5-c); deploy panel local address is `http://localhost:8150/` (deploy panel key 防汛C端).
- Handoff chain_id is `bug7252-flood-five-subject`, currently hop7; the handoff document Section 9 gives the goal and todos, matches context, and is authoritative.

## Completed (Do Not Redo)
- `floodSubject.ts` `/v2.0` prefix fix.
- `workbench/index.vue` dynamic entry code change.
- Plan review approved and user manual confirmation obtained.

## Current State And Todos
- 2026-12-04 handover snapshot: dev branch, dirty=2 (the two completed files), HEAD matches the handoff document.
- Post-change `npm run build` (uni build) was run via a background watchdog with log/state in `$env:TEMP`; it completed exit 0 at 2026-12-04 15:41:19 (background job `bash-dd1442d52a6146e3`).
- Section 4 todo 1 (post-change build with watchdog confirming exit 0): done.
- Section 4 todo 2 (frontend verification gate): deploy panel address → agent-browser real-machine verification of multi-card + subject jump + Network assertions → screenshot self-check → send session → user confirmation; the agent-browser skill was being loaded and verification had not started.
- Section 4 todo 3: after user confirmation, commit/push dev, write back ZenTao 7252/7253 with screenshots, then clean artifacts.


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7252",
  "source_extraction_id": "7b81ada80a55463196d88f23509975d9",
  "version": 1,
  "memory_type": "entities"
}
-->