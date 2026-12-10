# Zentao Bug 7292
Zentao bug 7292 was a C-end mobile query H5 issue where submitting the Suzhou housing flood-control form redirected to `Select subsystem`; it was root-caused, fixed, verified, pushed, and written back to Zentao on 2026-12-05.

## Problem and Root Cause
- Symptom: after portal H5 login, submitting an inspection jumped to `select subsystem` instead of staying on the workbench; handheld B-end entry should return to handheld B-end, and current-project-tab entry should return to the tab.
- Root cause: `src/utils/request.ts:151` `peekUrlReturnUrl()` only domain-whitelisted `zhishusz.com/zhi.com` and did not check source; portal H5 jump URL carried login returnUrl in outer search and was mistaken for post-submit target.
- Related bug: bug7216 introduced returnUrl-to-workbench recovery but no source gate; `from=handheld` was the only legal source.

## Fix and Verification
- Fix: require `from` and `returnUrl` in the same query container (search or hash) and `from=handheld` before consuming returnUrl; portal H5/current-project tab return null and use `navigateBack`/`redirectTo('/pages/workbench/index')`.
- Scope: only C-end files `src/utils/request.ts` and `tests/request.test.ts`; no handheld repo changes and no `closeAfterSubmit()` fallback changes.
- Tests: added 6 regression cases; `tests/request.test.ts` had 19 passing tests (13 old + 6 new), full suite 140/140, and `node --check` exit 0 for both files.
- Plan review passed 88/100 (0 P0, 3 rounds); the user confirmed implementation.
- `build:h5` exit 0; artifact contained guard `if("handheld"!==t.get("from"))continue`; browser eval `consumedByGuard:false` and no subsystem redirect; portal-style returnUrl without `from=handheld` stayed at `#/pages/inspection/index?kind=pre`, not `#/pages/systems/index`.

## Submission and Write-back
- Zentao metadata: bug 7292 active, assignedTo=tiany, openedBy=lichandan, product=36/project=141/execution=142; resolved/fixed/trunk and resolvedBy=tiany per repository conventions.
- Code: dev branch commit `32ab4a5` pushed to origin with `src/utils/request.ts` and `tests/request.test.ts`.
- Zentao: status resolved/fixed/trunk, resolvedBy=tiany, reassigned to creator lichandan; comment covered root cause/fix/verification/commit; screenshot fileID=25902 attached to bug 7292 (action 105589) via SQL transaction and verified committed.

## Evidence and Cleanup
- Timestamped screenshot `bug7292-verify-20261205-102250.png` (1256×652 PNG) was self-checked, shown in session, and user-confirmed; earlier full submission replay was blocked by login requiring captcha plus SMS, so verification used a direct form URL.
- Cleanup: browser job closed, `$env:TEMP/zentao-7292/` deleted and verified, git status clean.
- Chain: hop1 hard-handoff doc `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-bug7292-returnurl-source-gate-hop1-20261205-1020.md`; hop2 ended after four todos completed and did not schedule hop5; a later `ImageGrid` recording would require 8187 token/detail data and a separate ticket.




<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7292",
  "source_extraction_id": "dbf4ebdf811a4efa8b2aa3ccf1029680",
  "version": 4,
  "memory_type": "entities"
}
-->