# Dota2HelperGui Handoff Chain
chain_id=Dota2HelperGui converted Dota2 Turbo Helper TTS to pure offline Piper; handoff documents were in `D:\plan\dota2-helper\` and used 9-section P0 handoffs stopping at §4 step boundaries.

## Rules
- Termination depended on §4 being clear/goal reached, not hop count; AGENTS.md P0 had no maxHops and forbade stopping before completion despite documents showing maxHops=10.
- Next-hop prompts contained only four items: document path, read §9, chain metadata, goal; target=new_once.

## Early Hops
- h1 (2026-12-03) wrote `HANDOFF-CHAIN-Dota2HelperGui-h1-20261203-1457.md` (9 sections, hop=1/10), with unfinished GUI Chinese font fix/screenshot review, user confirmation, Windows exe build, README GUI section, and artifact cleanup; early screenshots showed Chinese boxes, UI verification failed, and no exe existed then (later rebuilt).
- `schedule 1bdf11d0-40eb-4560-b75c-66de5044ca47` fired 2026-12-03 14:58:15 +08 as `session-6cac86c7-519f-41fe-b23a-7a8cd27e17ae`; `schedule d7031f65-91c5-4311-803d-9dbd3cd5562a` fired 15:32:35 +08 as `session-d9d91601-8ee9-4645-bfc3-d8fd4d921bf2`, leaving engineering to h2.
- h2 (2026-12-03) used `HANDOFF-CHAIN-Dota2HelperGui-h2-20261203-1531.md` (9 sections, hop=2/10, §4 seven items): confirm Chinese voice list, 4-section plan review/user confirmation, gsi_server.py offline engine, GUI voice dropdown, spec/requirements packaging, README sync, rebuild exe+selftest+at least 2-voice real validation+cleanup; it did not rerun h1's py_compile, screenshot confirmation, edge-tts install, or git rev-parse.
- h3 (2026-12-03) completed plan approval (84/100 PASS)+user confirmation, Piper engine, 3 offline voices, GUI dropdown, config/spec/requirements/README updates, exe rebuild GUI_SELFTEST_OK, and source-level 3-voice offline synthesis/boundary validation; P0 handoff occurred near completion because §4 was not clear; document `HANDOFF-CHAIN-Dota2HelperGui-h3-20261203-1552.md`; remaining UI gate, frozen exe voice validation, artifact cleanup, closeout report.

## Later Hops
- h4 (2026-12-03) continued from `D:/plan/dota2-helper/HANDOFF-CHAIN-Dota2HelperGui-h4-20261203-1615.md` (hop=4) after `schedule 958e56a8-a0de-4a36-900e-f8ce611bf086` fired 15:52:51 +08 target=new; it completed UI gate (new exe --selftest TTS_ENABLED=1, screenshot 980×700/155KB with normal Chinese, embedded evidence, user confirmation), confirmed frozen logs had no "zh is not supported" (selftest only 300ms/daemon; root cause from archived zh.xml), cleaned build/, two __pycache__, Temp logs/probes/backups, deleted verification image last, and closed no todos.
- h5 (2026-12-03 final for that goal) used `HANDOFF-CHAIN-Dota2HelperGui-h5-20261203-1645.md` (hop=5/10) for on-screen segmented speech plus Chinese hero/item/skill names, rebuilt exe UI gate, zero-network artifacts, and no commit in a non-git repo; because gist had 116 heroes but hero_stats.json had 127, the user required a completeness review, so Valve official datafeed supplied 127/127 heroes, 529 items, 2466 skills in Chinese, generating `dota_names_zh.py` (HERO_ZH 127 + NAME_ZH 3583 + to_zh), integrated into `speak()`, spec hiddenimports, CJK word boundary fix, and v3 approved SHA backfill (709406cf…). py_compile and smoke test passed; exe BUILD_EXIT=0 (17:07, 512206172 bytes); --selftest screenshot 980×700/171658 bytes, present+embedded, user confirmed; verification image/artifacts cleared; `schedule 8a687061...` fired 2026-12-03 16:45:54 +08 target=new_once and final six §4 items cleared.
- h6 (2026-12-03 completed) restarted for "all data in SQLite + package only one voice" and user-agreed handoff; document `D:/plan/dota2-helper/HANDOFF-CHAIN-Dota2HelperGui-h6-20261203-1722.md` (9 sections with anchors, verification, known pitfalls) captured voice package structure/copy logic/DB structure and scheduled 17:23:01 new_once; it explicitly did not rerun upstream root-cause analysis, audio backend installation, Chinese source pull, speech/log Chinese, or old plan review. User confirmed keeping huayan, narrowing the GUI dropdown to one voice, and deleting dota_names_zh.py after migration; plan PASS (82/100, 0 P0) included 3 P1 suggestions; h6 completed name_map/name_db migration, single-voice packaging, rc=None copy fix, exe --selftest, screenshot self-check, present+embedded user UI confirmation, cleaned screenshots/build_h6.log+exit/build/__pycache__, kept dist/ and data/opendota.db, non-git no commit, no todos.

## Termination
- h4 and h5 each judged termination by §9; after h5, h6 restarted for the new task; h6 reached its goal as chain_id=Dota2HelperGui hop6 and no next hop was scheduled.


<!-- MEMORY_FIELDS
{
  "category": "workflow",
  "name": "dota2helpergui_chain",
  "source_extraction_id": "a5c9590d7d7d4d0dbf4c8b96d6c5ce8e",
  "version": 7,
  "memory_type": "entities"
}
-->