# Zendao 2953 Workbench Handoff
Zendao 2953/story1548 workbench and flood-safety C-end H5 handoff chain covers scheduling, verification, rendering blockers, and closure.

## Audit And Chain Goal
- Audit status valid, last_checked 2026-11-29T06:34:17+08: 77,794 real source files, 13/22 core symbols hit (59%): checkTypeTitles, audit_status, fromCharCode, complexName, PowerShell; related files exist; misses are session IDs, governance fields, or tool names, so the description matches code.
- A 2026-11-27T17:53:41+08 ruling confirmed `D:\plan\物业手持B端` contains the hop16 handoff document.
- chain_id is `禅道2953工作台新增入口及跳转`; no maxHops or terminal marker was set; completion requires clearing Section 4.
- Goal: land four requirements, use agent-browser real-machine screenshots for user confirmation, commit/push two repositories, and write back Zendao 2953 with screenshots.

## Scheduling And Cost
- Path template `D:\plan\物业手持B端\HANDOFF-CHAIN-禅道2953工作台新增入口及跳转-hop<N>-<时间戳>.md`; hop1 (20261126-160042) used `schedule-2c7e02eb…` at 16:01:28 new_once, hop2 (20261126-161130) used `session-8a4bf12c…` at 16:12:12, hop4 16:19:09, hop7 16:44:08, hop13 17:06:46.
- hop15→hop16 on 2026-11-26 17:43:03 +08 via `schedule 350cdd19…`; hop16 used `hop16-20261126-1818.md` (9 sections, remaining work in §4); hop17 used `schedule-a5d59b47…`, delivered 2026-11-26 18:20:30 +08 new_once as `session-8624b93f…`, four prompts: doc path, read §9, chain metadata, one-line goal.
- Cost handoffs: 1.01M crossed the 1.00M threshold and 158k exceeded 150k; hop7 was 157k and hop13 152k; hop7 read §5 (hop=6), scheduled hop7, handed off at the ceiling to hop8, continued §4, kept chain_id unchanged.
- Do not rerun both repos' build, credential upsert, gateway conf fix/reload, new login token, 10 parameter checks, gateway/H5_BASE constant changes, or captcha recognition; login troubleshooting fixed/reloaded gateway conf and excluded it; XHR `__netlog` patch stopped working after refresh; after reopening the page three inputs had no DOM id (hop6), so reference account/password/captcha in fixed order.

## Verification Results
- req2 start page carries `complexId`/`complexName`; 2026-11-26 passed (`嘉樾时代花园`, URL `complexId=667585159348728`); same-day local loopback hosted the built dist and completed req2/3/4 real-machine verification.
- req3 hiding administrative divisions in the "more" filter passed (`from=handheld`, division idx=-1 hidden, control idx=96 visible).
- req4 hiding "发起检查" for checkType 2/3/4 passed (`checkType=1` 物业自查 idx=60 visible, 2/3/4 idx=-1 hidden); anchors `src/pages/project-check/records/index.vue` and `src/pages/project-check/start/index.vue`; `checkTypeTitles['1']=物业自查`, checkType 2=街镇检查.
- All four requirements are onLoad client URL parameter guards (`from=handheld`, `checkType`, `complexId`/`complexName`); four screenshots in `$env:TEMP\zentao-2953\` (timestamp `20261126-180604`) completed self-check, display, and inline embedding; only API data calls returned 404.

## Rendering And Closure
- Root cause was Edge returning `net::ERR_BLOCKED_BY_CLIENT` for `.test` requests, not hop14's shell/truncation assumption; evidence: curl HTTP 200, bare IP `192.168.1.31` rendered in Edge but openresty returned 404, system DNS resolved `.test` to `192.168.1.31`.
- Failed bypasses: heredoc eval navigation, hosts plus flushdns, `--host-resolver-rules`, Host header injection, session `z2953-h5b`, disabling HTTPS-First, and clean profiles (`--cdp`/`--profile`) all produced chrome-error; `python -m http.server 8188` via loopback hosted production dist, SPA rendered, same bundle satisfied req2/3/4 DOM guards.
- Commit stopped at the 1.00M threshold for forced P0 handoff; code commit/push and Zendao writeback unfinished; environment rollback removed hosts entry, restored config, ended resident tasks with no global pollution.
- Expected repos `main-suzhufang` (B) and `dev` (H5), `ahead=0/behind=0`; dirty files were three B-side intent files plus one new webview and two H5 intent files; zero-byte shell-redirect artifacts and generated `bun.lock` must be excluded.
- hop17 TODO: fix `webview/index.vue:17` newline regex, commit/push two repos (4+2 files), write back Zendao 2953 with screenshots, clean temporary artifacts and tasks.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt2953_workbench_handoff",
  "source_extraction_id": "9343f9e4e79b48268b8de93002039e1e",
  "version": 14,
  "memory_type": "entities"
}
-->