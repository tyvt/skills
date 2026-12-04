# ZenTao Bug 7111 Homepage Pending Counts

ZenTao bug 7111 was closed on 2026-12-01: the homepage "报事/报修待办" pending counts now show real numbers instead of `--`, using the work-order paging API with `orderStatusList=1,2,3` and its `total`.

## Goal And Evidence
- This is ZenTao 7111 item 2; the previous handoff had completed ZenTao step/note checks, `getWorkOrderCount` data-source location, API probes (totals 6/5 and, with `complexId`, 1/1), an approved and human-confirmed plan, landed `src/pages/home/index.vue` changes, and baseline/post-change `npm run build` with `EXIT=0`.
- The deploy panel listed `local:8180` while the handoff used 8182; both ports served the same app/PID, and the token file existed.
- Real API checks found 路南苑 as `complexId=667597262967227` with report/repair totals 1/1, while auto-selected 昆山绿城玫瑰园 (`complexId=2100839270095360001`) had report/repair totals 1/2.
- LocalStorage session injection attempts failed through same-origin, router-guard, hard-reload, and suspected uni-app key-prefix issues, so real UI login was used; login reached home and the API calls used `orderStatusList=1,2,3&complexId=2100839270095360001`.

## Root Cause And Correction
- The first landed fix read `.value?.data?.total`, but `api.get` returns the response body directly (`{total, rows, code...}`), so the count stayed undefined and the UI showed `--`; the handoff API probe had masked this with `j.data?.total ?? j.total`.
- A corrective plan passed review at 92/100 with 0 P0 issues, and the user confirmed it; for this ZenTao task no separate submit method was asked because confirmation authorizes commit/push and ZenTao writeback.
- `src/pages/home/index.vue:345-346` was changed to read `.total ?? .data?.total`; rebuild with `npm run build` exited 0 and the compiled bundle hash changed from `0d09c444` to `a35c7f49`.
- Fresh-browser verification showed real numbers instead of `--`: report pending 1 and repair pending 2 for 昆山绿城玫瑰园, matching API totals 1/2.

## Verification And Screenshot
- A P0 handoff triggered document `HANDOFF-CHAIN-禅道7111首页待办真实数量-hop2-20261201-1034.md` (9 sections, chain metadata in section 5, five unfinished section-4 items); the `--full` screenshot was defective because the tabBar covered the numbers and was not accepted as evidence.
- The next hop was scheduled as `schedule-31af8d12-8e2c-4e91-9ea3-72d039edfff6`, DTSTART 10:34:36 (about +15 seconds), `target=new_once`, hop3/10.
- A reissued unobstructed 1280×1600 viewport screenshot (`C:/Users/Administrator/AppData/Local/Temp/zentao-7111/verify-7111-20261201-103630.png`) had the tabBar at y=1542/1600 with "报事待办 1 / 报修待办 2" clearly visible; format self-check passed (`<>` wrapped, no backslashes, `.png`, timestamp `20261201-103630`, under `/Temp/`).
- DOM text and API totals matched 1/2; the screenshot was presented, inlined, and user-confirmed as passing.

## Commit, Writeback And Cleanup
- On branch `main-suzhufang`, only `src/pages/home/index.vue` was committed as `6901cb7` and pushed to `origin/main-suzhufang`; local/remote SHAs matched, untracked `bun.lock` was excluded, and the repo was standalone.
- eslint reported 3 style-only errors at `home/index.vue:333` (`no-extra-parens`/`multiline-ternary` on the spread-ternary; baseline had none); behavior-neutral with `npm run build` EXIT=0, so it was committed as-is with nits reported transparently and a behavior-neutral reformat left out of scope.
- Bug 7111 was active (previously resolved, then re-activated) before writeback; the screenshot uploaded as fileID `25146`, and a DBX transaction using product=36, project=141, execution=142, openedBy=lichandan, session `mcp-session-939803d4-4300-497c-a169-726b10eb4dfa` ran `UPDATE zt_bug`, `INSERT zt_action` (comment + image), and `UPDATE zt_file`, verified in-transaction and post-commit.
- Final status: `status=resolved / resolution=fixed / resolvedBy=tiany / assignedTo=lichandan`, with the comment image (fileID `25146`) attached to bug 7111.
- Temp artifacts under `$env:TEMP\zentao-7111\` and agent-browser sessions were cleaned up (the first delete was busy until browser handles closed); no lingering jobs remained and the chain terminated with no next hop.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7111",
  "source_extraction_id": "b0a4fa5ea01a4a0aad9c29415aa85b52",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->