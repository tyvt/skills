# ZenTao 2953 Workbench Handoff
This document records scheduling, validation, rendering blockers, and closeout items for the ZenTao 2953/story1548 workbench and typhoon-flood-prevention C-end H5 handoff chain.

## Audit And Chain Goal
- Audit status was valid; last_checked was 2026-11-29T06:34:17+08:00; a 77,794-real-source-file audit hit 13/22 core symbols (59%): checkTypeTitles, audit_status, fromCharCode, complexName, PowerShell; involved files existed, misses were session IDs, governance fields, or tool names, and the description matched current code.
- An earlier verdict at 2026-11-27T17:53:41+08:00 confirmed that D:\plan\物业手持B端 contains the hop16 handoff document, matching memory.
- chain_id was 禅道2953工作台新增入口及跳转; the chain had no maxHops and no "last hop" label; only clearing section 4 counted as completion.
- The goal was four requirements landed, agent-browser real-machine screenshots for user confirmation, two-repo commit/push, and ZenTao 2953 screenshot writeback.

## Scheduling And Cost
- Document path template was D:\plan\物业手持B端\HANDOFF-CHAIN-禅道2953工作台新增入口及跳转-hop<N>-<时间戳>.md; hop1 (20261126-160042) used schedule-2c7e02eb… at 16:01:28 new_once, hop2 (20261126-161130) used session-8a4bf12c… at 16:12:12, hop4 was 16:19:09, hop7 16:44:08, and hop13 17:06:46.
- hop15→hop16 happened at 2026-11-26 17:43:03 +08 via schedule 350cdd19…; hop16 used hop16-20261126-1818.md with 9 sections and remaining work in section 4; hop17 used schedule-a5d59b47…, delivered 2026-11-26 18:20:30 +08 as new_once with session-8624b93f…, and its four prompt items were document path, read section 9, chain metadata, and a one-line goal.
- Cost handoff: 1.01M crossed the 1.00M threshold, 158k>150k, hop7 157k, hop13 152k; hop7 read section 5 (hop=6), scheduled hop7, hit the cap, handed off to hop8, continued section 4, and chain_id stayed unchanged.
- Do not rerun two-repo builds, credential upsert, gateway conf fix, new login token, 10-entry parameter validation, gateway/H5_BASE constant changes, or captcha recognition; during login troubleshooting gateway conf was fixed and reloaded and ruled out as the failure cause, after refresh the XHR __netlog patch became ineffective, and after reopening the page three inputs lacked DOM ids (hop6 marked them missing), so remark them in stable account/password/captcha order.

## Validation Results
- req2 starting page carried complexId/complexName on 2026-11-26: PASSED (嘉樾时代花园, complexId=667585159348728 in URL); on 2026-11-26 a local loopback hosted built dist completed req2/3/4 real-machine validation.
- req3 "more" filter hid administrative divisions: PASSED (from=handheld, administrative division idx=-1 hidden, control idx=96 visible).
- req4 checkType 2/3/4 hid "initiate inspection": PASSED (checkType=1 物业自查 idx=60 visible; 2/3/4 idx=-1 hidden); anchors were src/pages/project-check/records/index.vue and src/pages/project-check/start/index.vue; checkTypeTitles['1']=物业自查 and checkType 2=街镇检查.
- All four requirements were onLoad client URL parameter guards (from=handheld, checkType, complexId/complexName); four screenshots in $env:TEMP\zentao-2953\ (timestamp 20261126-180604) completed self-check, presentation, and inline embedding; only API data calls returned 404.

## Rendering And Closeout
- The root cause was Edge .test requests returning net::ERR_BLOCKED_BY_CLIENT, not hop14's shell & truncation hypothesis; evidence was curl HTTP 200, bare IP 192.168.1.31 rendering in Edge (openresty 404), and system DNS resolving .test to 192.168.1.31.
- Failed bypasses were heredoc eval navigation, hosts+flushdns, --host-resolver-rules, Host header injection, session z2953-h5b, disabling HTTPS-First, and clean profiles (--cdp/--profile), all producing chrome-error; python -m http.server 8188 locally hosted the built production dist over loopback, the SPA rendered, and the same bundle satisfied req2/3/4 DOM guards.
- Submission stopped at the forced P0 handoff for the 1.00M cost threshold while code commit/push and ZenTao writeback remained unfinished; the environment was rolled back with hosts entry removed, config restored, resident task ended, and no global pollution.
- Repositories were expected at main-suzhufang (B) and dev (H5) with ahead=0/behind=0; dirty files were three B-end intent files plus a new webview and two H5 intent files, and zero-byte shell redirect artifacts plus generated bun.lock needed exclusion.
- hop17 work was to fix webview/index.vue:17 wrap-regex, commit/push both repos (4+2 files), write back ZenTao 2953 with screenshots, and clean temporary artifacts and tasks.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt2953_workbench_handoff",
  "source_extraction_id": "a96810ecdd12437eabf693970c75ea6d",
  "version": 10,
  "memory_type": "entities"
}
-->