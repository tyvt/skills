# OpenViking Full Memory Chinese-ization And Snapshot Sync（记录）
OpenViking Full Memory Chinese-ization And Snapshot Sync (`openviking_localization_chain`) is a `github.com-tyvt-skills` chain that translates OpenViking memories into Chinese and synchronizes snapshots.

## Identity And Goal
- `chain_id=OpenViking全量记忆中文化并同步快照`; there is no maxHops; termination requires an empty unfinished section.
- P0-2026-11-23 forbids calling any hop the "last hop".
- Original goal: rescan all files (peer copies, titles, abstracts), translate and write back everything including events and peer preferences, and keep filenames and URI slugs unchanged.
- Completion requires disk rescan `CANDIDATES=0` and `SIDECAR_FOREIGN=0` except whitelisted product names/identifiers/mojibake, live-space sync with the skills backup, two-sided snapshot sync, and git commit/push with `GIT_EDITOR=true`.
- 交接 documents under `D:\plan\skills` are authoritative on conflict; examples are hop6-20261210-1440, hop8-1449, hop12-1506, hop17-1539, hop18-1547, and hop26-1650.

## Early Progress And Validation
- Hop1-17 completed full disk scan/backup/writeback validation/recovery drill, 5683 摘要 titles, 2536/2536 sidecars, vectors_only non-overwrite validation, hook5 refinement of 4 lists, an end-to-end pipeline/pilot, and body indices 0-244 (batch1-12); sidecars and 摘要 titles must not be redone.
- Early 2026-12-10 body idx45-64 applied 20 ok/0 fail with trans_status 65; hop9 produced hallucinated tool output with no file/schedule writes; 65 status lines were verified, idx65-84 was exported, 467 records (idx65-531) remained, and at 15:06:12 there were 125 status lines with next index 125.
- The hop12 handoff was `D:\plan\skills\HANDOFF-CHAIN-OpenViking全量记忆中文化并同步快照-hop12-20261210-1506.md`; hop13 was scheduled as `schedule-d5de00ae-f167-484a-a3f5-91c6cedd5386` for 2026-12-10 15:06:52 Asia/Shanghai with `FREQ=DAILY;COUNT=1`, target new, cwd `D:\repository\skills`, agentPreset standard, status active; the supplied hop15 handoff set next hop16.
- Hop18 cost >150k equivalent including cache rereads; batch13 idx245-264 was ok=20/fail=0/skip=0 and advanced trans_status 245 to 265; it used `translations_batch13.json`, `assembled_batch13.json`, and `ov_apply_trans.py <abs> --apply`; it preserved `D:\repository\宿迁交易平台G`, `init  代码迁移`, `生成失败`, `D:/repository/租赁一件事V1`, broker paths, `预售资金` title, U+2192 arrows, and `ov_privacy` placeholders; API reads idx245/254/264 had status=ok and hasCJK=True.
- Hop19 verified 265 ok lines with no failures, `clean_english_todo.json` length 532, next idx265, and 267 records (idx265-531); acceptance uses live-store disk plus stratified API read, `abstracts.json` is a pre-translation snapshot only, `%TEMP%\ov_disk_scan.py` rescan was pending, and hop20 cited cost >160k including cache rereads.

## Mid Chain Batches
- Hop21 started body work at idx305 (batch16 idx305-324) while title translation, reindex, rescan, snapshots, git push, and TEMP cleanup remained; batch16 token indices used `@@Tn@@`; the peer read all 20 batch17 items and planned a batch17 script with verbatim backtick tokens, UTF-8-safe write, and the same asserts as batch16.
- Hop27 on 2026-12-10 started at 162k equivalent cost >150k and completed checkpoint 验证 plus batch21 idx405-424 with ok=20/fail=0/skip=0 and trans_status 405 to 425; API reads idx405/410/415/420/424 had CJK=True; `mcp__openviking__health` was not retested in hop27 but had been healthy in hop26.
- After hop27, `trans_status.jsonl` had 425 lines, nat417-nat424 existed, health was healthy with VikingFS storage, idx425-444 was exported and nat425-nat444 was dumped; hop28 was triggered by 153k equivalent cost and a 68k single-step miss (>10k very high) after batch22 was applied.
- Batch22 idx425-444 used `ov_export_nat.py`/`ov_dump20.py` for nat425-nat444, `gen_translations.py` produced `translations_batch22.json` with idx428 fully Chinese, assemble made `assembled_batch22.json`, apply was ok=20/fail=0/skip=0, trans_status advanced 425 to 445, API GET reads idx425/434/444 had CJK=True in `result`, and scripts were in TEMP and `skills\.tmp-ov-b22`.
- Later 2026-12-10: hop29 verified 445 status lines and completed batch23 idx445-464 with `ov_export_nat.py`, `ov_write_b23.py`, `translations_batch23.json`, `assembled_batch23.json`, apply ok=20/fail=0/skip=0, trans_status 445 to 465, and API samples idx445/459/464 CJK=True; hop29 was triggered by equivalent cost >150k and repeated single-step misses.

## Final State, Blockers, And Next Steps
- Hop30 on 2026-12-10 verified 465 status lines, exported batch24 idx465-484 to `to_translate_batch.json`, identified `bug_resolved_zentao.md`, `zentao_database.md`, `advice_engine.md`, `agent_browser.md`, `dbx_mcp_tools.md`, and `openviking_snapshot.md`, and moved the process directory to `skills\.tmp-ov-b23` with `ov_write_b23.py`.
- The user asked to run batches in-session and then do all remaining tasks one by one without intermediate confirmation; batch24 apply ok=20, batch25 idx485-504 ok=20/fail=0/skip=0 with trans_status 505, batch26 idx505-524 first failed with KeyError 'R', AttributeError 'NoneType', SyntaxError, and FileNotFoundError for `translations_batch26.json`/`assembled_batch26.json`, was regenerated, then became ok=20/fail=0/skip=0, and batch27 idx525-531 had 7 items and ok=7/fail=0/skip=0 with trans_status 532.
- Title translation: `titles_todo.json` had 1121 entries and a bulk script scanned 5683 candidates; 351 bodies_todo were batch written back with a `摘要` prefix plus preserved English technical sections; 9 items were still_no_cjk/HTTP 409 write-lock conflicts; inventory showed 603 titles with 1121 translated, 435 non-CJK, 148 remaining, body 532/532 translated with next idx531, sidecars 2536 with 37 CJK and 0 foreign, 151 titles_todo after the batch pass, and a later status trans=532/titles=148/bodies=152.
- Hop30 snapshots: `snapshot-openviking-memory.mjs` produced `97cbaf1c7` and pushed it; `openviking-data` via `snapshot-openviking-data-safe.mjs` mirrored 61219 files to `21c3becec` and pushed it; `.tmp-ov-b23` was deleted; all body indices 0-531 are now translated and written back.
- The latest blocker is remaining title/body candidates, sidecar foreign items, and 27 errors (bad paths/missing sources such as `extract_decisions.md`, some peers broken links), plus the earlier title tail of 9 still_no_cjk/HTTP 409; exact 2026-12-10 hop33 rescan: CANDIDATES fell from 298 to 36 (title=9, body=2, errors=27), SIDECAR_FOREIGN=0, REAL_MD=14928, SIDECARS=6081; see the `translation_rescan` and `translation_rescan_progress` events. `ov reindex` hit a CONFLICT lock timeout, full `snapshot-openviking-data.mjs` was unusable because the destination contained deleted source files (ENOENT), the safe mirror was used, the skills main repo had unrelated dirty files besides `openviking-*` and `scripts/snapshot-openviking-data-safe.mjs`, and the state did not meet `CANDIDATES=0` plus a full official data snapshot. Hop31 guidance is to retry the earlier 9 HTTP 409 titles and remaining foreign items with a finer slug table, retry reindex when free, and merge safe.mjs behavior into the official snapshot script. Hop31 was scheduled as `schedule-d88dda9f-4a3a-405c-942d-f07e14d9731b`, title "OpenViking 中文化 hop31 接续", rrule `DTSTART;TZID=Asia/Shanghai:20261210T180434` and `RRULE:FREQ=DAILY;COUNT=1`, scheduledAt 2026-12-10T10:04:34.000Z, target new, cwd `D:\repository\skills`, agentPreset standard, status active, with a prompt reading the hop30 handoff section 9. A 2026-12-10 tree for that snapshot showed `_archive/`, `_mc-e2e-D-3b448978/`, `_mc-e2e-O-3b448978/`, `_mc-e2e2-D-b7d1f0ec/`, `_mc-e2e2-O-b7d1f0ec/`, `entities/`, `events/`, `preferences/`, `profile.md` (480 B), and `soul.md` (1508 B).


<!-- MEMORY_FIELDS
{
  "category": "workflows",
  "name": "openviking_translation_chain",
  "source_extraction_id": "b2526a71580b4bed850525de8b7a94ff",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "774ab5aaba494db7a823e494e0784113",
    "8852451b6dd44992ac1bc011f2991af8"
  ],
  "version": 11,
  "memory_type": "entities"
}
-->