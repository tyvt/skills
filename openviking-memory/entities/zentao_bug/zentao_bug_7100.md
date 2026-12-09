# ZenTao Bug 7100
ZenTao bug 7100 "electrocar hazard-disposal feedback dialog photo required" had its fix and build completed on 2026-11-30, with post-fix verification, push, and ZenTao writeback handed off to a next hop at the P0 cost cap.

## Ticket and Root Cause
- Link: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7100; fetched on 2026-11-30.
- Repo `D:\repository\苏住房G\zhi2-web-admin`; target files were clean; electrocar (not flood), so flood-specific ledger rules do not apply.
- Root cause: in `ProgressDialog.vue` feedback mode `photoRule = []` left 处置照片 optional (no asterisk), and the second hint line "照片选填，可上传整改过程照片。" was shown.

## Fix and Build
- `ProgressDialog.vue`: made 处置照片 required in both modes and added `v-if="isFinish"` to `.form-tip` to hide the second hint line in feedback mode.
- `api/electrocar/index.js`: synced two comment lines; remaining "照片选填" is in the 手工新增隐患照片 context and out of scope.
- `npm test` build exit 0; output `D:\repository\苏住房G\dist` is exactly the nginx-served path; local site live on port 8165.

## Verification and Handoff
- Bug reproduced before fix via agent-browser: `repro-before.png` showed 处置照片 without asterisk plus the second hint line; login captcha 3*3=9, login button JS-clicked past footer overlay, product-tour popover dismissed.
- Plan passed review 93/100 with 0 P0 blockers; user confirmed implementation.
- P0 cost cap hit at a step boundary; handoff doc `D:\plan\苏住房G\HANDOFF-CHAIN-bug7100-hazard-photo-required-hop1-20261130-1330.md` (9 sections, chain_id/bup/maxHops=10, file anchors, verification status, known pitfalls).
- Next hop `schedule-1ef48430-2033-45ed-944f-8e8bb5fde805` triggers 2026-11-30 13:30:31 (DTSTART 20261130T133011), target=new_once; no verification failure, pure cost-cap handoff.
- Pending: post-fix real-device screenshot → user confirmation → commit/push + ZenTao writeback with images → artifact cleanup.

## Tooling Pitfalls
- agent-browser background job must not be killed (invalidates refs); login button covered by footer needs JS click; tour popover must be dismissed first; menu covered by span needs eval click.
- New session must not redo data fetch, reproduction, code changes, or rebuild.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7100",
  "source_extraction_id": "f6fab4bb987a40beb0ce540ab8f9d507",
  "version": 1,
  "memory_type": "entities"
}
-->