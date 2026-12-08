# workbench_login_guard
The workbench login guard is a 2026-12-08 fix in `src/pages/workbench/index.vue` that blocks selected workbench actions when the user is not logged in.

## Implementation
- `ensureLogin()` reuses `LOGIN_PAGE` exported by `useAuthPage`.
- The guard returns `true` to allow an action and `false` when navigation has already intercepted it.
- Entry handlers `handleSwitchArea`, `openH5`, and `handleMenu` start with `if (!ensureLogin()) return`.

## Scope
- The fix is associated with bug 7335 in the property handheld B-end workbench.
- The approved implementation plan was `bug7335-workbench-guard-20261208.md`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "code_module",
  "name": "workbench_login_guard",
  "source_extraction_id": "7f476dadfb494d329dedc6613a546cdb",
  "version": 1,
  "memory_type": "entities"
}
-->