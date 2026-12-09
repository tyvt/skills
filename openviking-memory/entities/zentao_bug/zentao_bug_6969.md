# ZenTao Bug 6969
ZenTao bug 6969, "history-page all-work-orders counts skeleton does not disappear", was root-caused, fixed, built, and verified on 2026-11-25 in zhi2-mobile-query-h5-c with user confirmation; ZenTao resolved/fixed image writeback followed the same day, while git push remained blocked pending credentials, in chain_id bug6969-suzhufang hop3.

## Audit and issue
- audit_status=valid, last_checked=2026-11-28T05:43:30+08:00; conclusion: flood-control C-end `history/index.vue` hit `refreshCounts` and `countsLoading`, the Bug6969 skeleton-count fix was real, and ZenTao writeback/handoff were event records.
- Ticket: `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=6969`; deployment key `防汛C端`.
- Symptom: the history page "全部工单" count Skeleton stayed visible for a long time, as shown in the ZenTao screenshot; the management APP displayed the number within about one second.
- Root cause: `refreshCounts` used one `countsLoading` for `Promise.all` and waited for the slowest path; the history page ran four concurrent count paths plus list pagination; pre/post-flood still fetched unnecessary `rescue` not shown in UI; `onShow` and z-paging first-screen `query` competed for bandwidth.

## Fix and build
- `src/pages/history/index.vue`: `refreshCounts` fetched `all`/`rescue`/`submitted` separately and cleared each Skeleton independently; pre/post-flood no longer requested `rescue`; first-screen counts were delayed to `nextTick`.
- The user confirmed before changes on 2026-11-25; plan: `D:/plan/苏住房防汛C端/bug6969-history-counts.md`; `plan_review` once reported a state anomaly and the user manually confirmed; `npm run build` passed, hop3 background baseline exited 0, and whole-repo `typecheck` had pre-existing errors unrelated to this change.

## Verification and writeback
- agent-browser graphic-captcha login failed twice, with the arithmetic captcha stuck at login; switching to arithmetic-captcha login for Suzhou Housing G (8101) succeeded and completed G-side login verification.
- A single `eval` plus host polling quantified "enter history page → 全部工单 (N) shows a number rather than Skeleton"; multi-frame screenshots were retained; `countHistory` was checked and `localhost:8162` read the latest `dist` directly; with token injection, the flood-control "历史记录" page showed "全部工单 (47)" as a non-Skeleton number in about 0.3s, and the user confirmed on 2026-11-25.
- Hop3 ZenTao wrote back resolved/fixed with attachment fileID 24359, first uploaded using `zentao_upload.py` and then committed through a DBX transaction using `openedBy=lichandan` and the ordered product/project/execution IDs for UPDATE/INSERT/commit.

## Leftovers and handoff
- `git push origin dev` still failed: HTTP had no credential-manager and SSH returned `Permission denied`; dev remained ahead 2 with `c35a626` and `87d84b0`, and the workspace had other uncommitted dirty files that must not be included.
- Hop3 did not redo code or passed verification; handoff document `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-bug6969-suzhufang-hop3-20261125-1442.md` had 9 sections, with next hop `schedule-5b2c8916…`.
- Leftovers: first, the user must configure a Personal Access Token/credential helper or SSH key in an environment that can access `gitlab.zhi.com`, then run `git push origin dev`; second, optional G 8101 work; third, clean TEMP, while images may be deleted.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_6969",
  "source_extraction_id": "11c604a304ce4d94b7319730c05fd8bf",
  "version": 8,
  "memory_type": "entities"
}
-->