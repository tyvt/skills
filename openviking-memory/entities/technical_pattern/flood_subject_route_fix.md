# Flood Subject Route Matching Fix（记录）
The flood inspection dynamic entry and subject jump failed for super admins because route matching used short `path` values; 2026-12-04 diagnosis, fix, build, and push completed.

## Symptoms and Root Cause
- Super admin login still showed only one menu and the form subject stayed `property`; the workbench "防台防汛" tab had no dynamic pre-inspection card and showed only mid/post inspection, rescue, and inspection records.
- Super admin `/v2.0/system/menu/listRouters` returned `{code:200, data:[...]}` with all five menus (property/subdistrict/community/district/city housing), so this was not missing backend permission; each node had `path="propertyPre"` and `component="flood/inspection/propertyPre"`.
- `flattenPaths()` (`floodSubject.ts:51`) collected only `node.path`, while whitelist `routePath` values were component full paths (`:23-27`); `paths.some(p => p.includes(s.routePath))` (`:83`) compared a short string with a long string, so `subjectsFromRouters()` always returned null.
- Backend `MenuUtil.getRouterPath()` returned `SYS_MENU.PATH` short name `propertyPre`; DB checks showed five menus with `PATH=propertyPre` and `COMPONENT=flood/inspection/propertyPre`. User-provided super-admin routes and DB records both supported the diagnosis.
- Super-admin role fallback also failed because roleKeys keywords were `wyqy/property/subdistrict/...` (`:60-70`) and admin did not match, so `subjectsFromRoles()` returned empty.
- Workbench `resolveMySubjects({fallback:false})` (`workbench/index.vue:42`) returned `[]`; the form `resolveMySubjects({fallback:true})` (`inspection/index.vue:288`) returned `[DEFAULT_SUBJECT]=['property']`.

## Fix and Delivery
- The first implementation commit `c8db5bc` "fix(flood): 汛前检查入口按菜单权限动态展示并带subject跳转" was pushed to origin/dev on 2026-12-04 from starting HEAD `42cc982`; no pull was needed (ahead=0/behind=0), local and remote SHA matched `c8db5bc3bf63ef11e90458b03bb9482879a5f4fe`, and the worktree was clean.
- That implementation changed only `src/utils/floodSubject.ts` (calling `/v2.0/system/menu/listRouters`) and `src/pages/workbench/index.vue` (dynamic pre-inspection entry by menu permission plus subject jump); `npm run build` exited 0.
- The follow-up fix made `flattenPaths()` also collect `node.component` (adding a `component` field to simplify type assertions) and compare against component full paths, and added a super-admin zero-match fallback; false includes matches were ruled out because detail nodes use `flood/inspection/detail`.
- The approved plan covered only the `/v2.0` prefix and workbench dynamic entry as a separate change point; review passed with 84/100 and zero blockers. Unit tests were skipped because the repo had no test framework; real super-admin nodes verified five-of-five matches instead of zero.
- Build exited 0 with `DONE Build complete.`; commit `bcc2471` "fix(flood): 汛前主体路由匹配改用component全路径修复超管无入口" was pushed to origin/dev on 2026-12-04, with local=remote, clean worktree, and temporary artifacts removed.

## Pending
- ZenTao 7252/7253 screenshot write-back remained pending: the frontend verification gate forbade write-back without verification screenshots; the user needed to redeploy, self-test five entries, and send screenshots, or explicitly confirm no write-back.
- The component/path fix was outside the original plan; the assistant first produced a concise plan and waited for user confirmation before implementation, and review and delivery were subsequently completed.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "flood_subject_route_fix",
  "source_extraction_id": "2f0a37c2c8ff42ffaa4987d0420e48a3",
  "version": 2,
  "memory_type": "entities"
}
-->