# Zentao Bug 7088
Zentao bug 7088 was the Suzhou Housing flood-screen issue where the no-warning state showed an "eventId不能为空" dialog.

## Root Cause
- The no-warning path mocked as `event/list: []` showed "暂无可用预警" and then called `scope/list?eventId=`.
- `GET /scope/list?eventId=` returned code 1105 with message "eventId不能为空".
- `loadScopes()` lacked the empty-`eventId` guard that `loadAll()` already had.

## Fix
- `zhi2-web-admin/src/views/flood/screen/index.vue:338`: `loadScopes()` now returns early when `!this.eventId`, before calling `screenScopeList`.
- `zhi2-web-admin/docs/flood/common-errors.md`: added error-ledger entry E38.
- Verification on 2026-11-30 showed no error dialog, normal empty state, and no outgoing `scope/list?eventId=` request.

## Delivery
- ESLint exited 0 and `npm test` exited 0, with only Sass deprecation warnings.
- Submodule commit `776603b7b` and parent commit `14252b9` were pushed to `origin/develop/v2.6.2-suzhufang`.
- Bug 7088 was set to `resolved`/`fixed`, resolvedBy `tiany`, assigned to `lichandan`, and openedBy `lichandan`.
- Verification image fileID `24966` was attached; Zentao context was product 79, project 141, execution 142.
- Pre-existing dirty files (`ScreenHeader.vue`, `particles.js`, `_review.json`, `env/.env`) were left untouched; temporary reproduction artifacts were cleaned up.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "issue_tracker",
  "name": "zentao_bug_7088",
  "source_extraction_id": "838f66ef3d274a9c90347c76aefb150d",
  "version": 1,
  "memory_type": "entities"
}
-->