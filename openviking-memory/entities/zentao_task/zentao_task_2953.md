# ZenTao Task 2953 Workbench Entries And Jumps

ZenTao task 2953/story1548 requires four entry, filtering, and jump changes in the workbench and H5; code and validation were completed, but commit and writeback remained pending.

## Requirements
- Workbench "常用功能" added 5 entries (巡检记录/巡查填报/隐患上报/物业自查/汛中巡检) and 3 groups (电动车巡检/项目检查/防台防汛); common shortcuts and group entries must point to the same H5 link.
- The 物业自查 start page must set the management area default to the current top selected area.
- Four check types (物业自查/街镇/区县/市级) must remove the first "行政区划" option in "更多筛选"; 街镇/区县/市级 must remove the "发起检查" button.
- Completion criteria were four requirements landed, user-confirmed validation images, two-repo commit/push, and ZenTao 2953 screenshot writeback.

## Code And Environment
- `audit_status=valid`; frontmatter `last_checked=2026-11-29T10:17:53+08:00` with verdict notes that `h5RouteMap`, `openH5`, `workbench`, and `from=handheld` were hit and the ZenTao 2953 workbench entry/jump description was true; body `last_checked=2026-11-28T13:29:37+08:00` also confirmed `h5RouteMap`, `openH5`, `workbench` (4 places), and matching code anchors.
- The property handheld B end is a uni-app project with only `src/pages/workbench/index.vue` and no "项目检查" page; git initially had only untracked `bun.lock`.
- Requirements 2-4 project-check pages were in sibling repos `苏住房防汛C端` and `苏住房G`; the requirement document gave no new H5 URL and the repo had no link configuration, so the user confirmed both repos must change and reuse sibling routes.
- Authoritative spec: common shortcuts and group entries share the same H5 link; only project check and typhoon/flood prevention have dedicated sibling routes, while patrol fill and hazard report reuse the closest sibling routes.
- Top selected area was identified as `userStore.projectId`/`projectName` and carried into the H5 start page via `from=handheld`; `openH5` appends the H5 base and `from=handheld`, H5 uses `window.open`, and mini-program uses webview navigation; code anchor was `src/pages/workbench/index.vue:197-256`.

## Progress
- Plan review scored 84/100, three gray areas were confirmed and locked, `approved_sha256=02e249cc8b…`; the B-end workbench expanded to 6 groups, `pages.json` registered the webview route, H5 changes were completed, and both repositories passed `npm run build` with `EXIT=0`.
- Earlier work included ZenTao evidence collection, two-repo location, approved SHA backfill, expansion of common functions from 3 to 8 entries, and adding 3 groups.
- B-end `localhost:8180` login credentials were once unavailable; they were registered and verified in the deploy panel: the password is stored in the privacy DB with no plaintext, account `601117997` and password from the privacy DB were filled and read back correctly with single quotes, roles included property/admin and H5 gateway, the `secret_ref` mismatch was fixed, and the `login_user=601117997` property role had been overwritten by the admin ref.
- Login root cause and resolution: `POST /api/v2.0/security/auth/userLogin` once returned 400 with "用户名或密码错误" while captcha passed; hop13 used eval to click a single `uni-button`, then URL changed to `/#/pages/home/index`, `user`/`permission`/`msg` returned 200, token was in localStorage (42,259 chars), current area was `嘉樾时代花园` (`projectId=667585159348728`), and the workbench loaded 6 groups.

## Commit Status
- The user confirmed validation and authorized commit/push and ZenTao writeback without a second question, but commit and writeback remained pending.
- Cost-threshold handoff details were stored in the chain entity.


<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_2953",
  "source_extraction_id": "95f7b07f8eb44075a8213556daf61a45",
  "version": 10,
  "memory_type": "entities"
}
-->