# Suzhou Housing G Parent Repo（记录）


# Suzhou Housing G Parent Repo
The Suzhou Housing G parent Git repo references the zhi2-web-admin frontend submodule and is pushed after submodule work by bumping the gitlink.

## Relations and Branches
- Submodule commits require a parent gitlink bump commit and push; `develop/v2.6.2-suzhufang` often uses gitlink-only version bumps.
- As of the 2026-11-15 snapshot, parent and submodule mainlines were on `develop/v2.6.2-suzhufang`; earlier mainline commits used the same branch name.
- Task code is developed on separate task branches; each task branch's ahead/behind state versus remote must be checked.

## Gitlink History 2026-11
- 2026-11-12: parent `4340d9f` (`chore: bump zhi2-web-admin to ae6d06902 (#6409)`) made a gitlink-only bump from `1cb2118` and was pushed to `origin/develop/v2.6.2-suzhufang`.
- 2026-11-13: after submodule `50d3a8961` (key-data navigation bottom stretch), parent `9260130` updated the pointer; it was 3 commits behind before push and used stash gitlink → `git pull --rebase` → restore commit, with matching remote SHA.
- 2026-11-13: after submodule `274e3272e` (Bug6576 fix), parent `aa2ad3d` (`chore: bump zhi2-web-admin pointer + add E2E case`) contained only the gitlink and e2e case and was pushed to `origin/develop/v2.6.2-suzhufang`.
- 2026-11-13: after submodule `bef0c34eb` (homepage enterprise-total card jump with `parentDeptId` area filter, same source as bug#5819), parent `fbf3e12` made a gitlink-only commit; remote `66e1ed397` was an ancestor of the local commit, conflict was resolved without reverting others' code, and it was pushed.
- 2026-11-15: after submodule `9ba4ccc0d` (Navbar top-navigation restyle), parent `ba24695` (`feat(navbar): update submodule and add visual E2E`, including a new visual E2E case) was pushed to `origin/develop/v2.6.2-suzhufang`; remote SHA matched, local mainline fast-forwarded, and it was not deployed.

## Gitlink History 2026-11-24 to 2026-12-03
- 2026-11-24: ZenTao 6899 closeout: submodule `ce9b34955` changed only `src/views/flood/screen/index.vue` and `docs/flood/common-errors.md`; parent `2adb355` pointed to it and both were pushed with matching remote SHA; `ScreenHeader.vue`, `particles.js`, `HeatMapPanel.vue`, `_review.json`, and `env/.env` were excluded; `Temp\zentao-6899`, `D:\禅道附件\bug\6899`, nginx backup `苏住房G.bak-6899`, and `.task-state` were cleaned; no background jobs remained; this hop did not rerun eslint/npm test and used hop4 exit 0 baseline.
- 2026-11-26: maintenance-funds migration moved to a separate branch: parent created `develop/v2.6.2-suzhufang-maintain` and commit `0226156` only bumped gitlink `72307fa → f3fbb7f`; local and remote SHA were `02261568c`; submodule used the same branch based on `f3fbb7fb` (SHA `f3fbb7fb0`), included migration and supplementary files, excluded later 6899/6915 bugfixes, with conflicts to be resolved on later merge.
- 2026-11-27: bug7033 delivery: submodule `3e7e33963` pushed to `develop/v2.6.2-suzhufang`; parent `ed24d143` made a gitlink-only update and was pushed with matching ls-remote SHA; `env/.env` was not committed; ZenTao status changed `active→resolved`, resolution `fixed`, resolvedBy `tiany`, assignedTo `lichandan`, verification image file IDs `24705`/`24706` attached; `npm test` RC=0 and real two-way tab switching showed scrollTop `1200→0`; `Temp\zentao-7033` images and probe file `({ph` were deleted, other top-level untracked files were preserved as historical leftovers; build and real verification were not rerun.
- 2026-12-02: ZenTao 3021 unified-building-table chain hop8: after the submodule was pushed, parent rebase was affected by commit-graph issues, switched to merge to resolve conflict, and pushed `71cb495` to `origin/develop/v3.0.0` with gitlink to submodule `18064861e`.
- 2026-12-03: floorplan-hop8-ui-align 21st hop: submodule `867e7c4ef` and parent `5b41c43` were both pushed to `develop/v3.0.0`; both ls-remote SHAs matched local HEAD; parent rebase hit a gitlink conflict because two remote commits changed the gitlink, and the descendant `867e7c4` was selected (containing remote `c5a9d34` plus the fix); `env/.env` stash was restored and left dirty/uncommitted.

## Verification and Audit
- Audit status was valid; on 2026-11-29T15:02:06+08:00, git log confirmed `2adb355` was the zhi2-web-admin bump for bug6899, `develop/v2.6.2-suzhufang` appeared in multiple places, and the parent gitlink description was true.

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "苏住房G父仓",
  "source_extraction_id": "4f1fe4216e3a48aaab843ffbf278e641",
  "version": 13,
  "memory_type": "entities"
}
-->


<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "苏住房G父仓",
  "source_extraction_id": "4f1fe4216e3a48aaab843ffbf278e641",
  "version": 13,
  "memory_type": "entities"
}
-->