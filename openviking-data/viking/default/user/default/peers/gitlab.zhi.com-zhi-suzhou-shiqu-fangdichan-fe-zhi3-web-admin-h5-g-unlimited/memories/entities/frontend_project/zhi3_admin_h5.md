# zhi3-web-admin-h5（实体记录）
zhi3-web-admin-h5 is Suzhou Housing's frontend admin project (H5 plus portal admin web), covering enterprise access confirmation, agency personnel changes, and county todo routing.

## Project And Checks
- Pages are `.vue` components; quality checks use eslint static validation plus build verification; full lint has an existing red baseline recorded in AGENTS.md, so judge changes by whether single-file eslint adds new hits.
- On 2026-11-24, the personnel-change UI single-file eslint exited 0; `npm run build` exited 0 in 17s with gitHash `9a324be7f`, matching the submodule HEAD.
- Local tool workflow: `D:\plan` is blocked by the grep gate; use `pwsh Select-String` to locate sections, prefer `ops_inspect_local_file` for local reads, ensure grep `glob` is an array, and load tool-call-hygiene first if tool parameters look wrong.
- Execution workflow: real commands, builds, and local-file searches require orchestrate `op:full`; `op:tool` only performs text processing, and if an `op:full` file-read request fails, use a narrower request or reduce a direct command to one file/module.

## Menu And Routing
- In the 9002 menu table, `institution/agencyPersonnel/detail` has `meta.busCode=jgcyryba` (registration); the change menu `jgcyrybg` has id `2112869088935174145` and still points to the old thin shell; `cyrybg`, `jgcyrybg`, and `zlcyrybg` share that thin shell component.
- Todo resolution gives priority to busCode menu matching and backend `menuRoutes(menuId)` over the registry; changing one registry line still sends county todos to the old thin shell.
- `getId()` takes the last path segment and can parse the change ID from `personalRecordChange/:tableid`.

## Change Orders And Implementation
- Business DB has two real change orders: changeId `2113249234228731906`, recordId `2113209988734361601`, `biz_state=2`.
- Plan: dispatch rendering inside the thin shell by `meta.busCode` (`jgcyrybg` -> `AgencyPersonnelDetail`) and revert the registry change, avoiding fallback to the `busCode=jgcyryba` registration menu that would prevent change-state activation; plan document v2 includes 9002 SYS_MENU evidence.
- Route risk: `/personalRecordChange/:tableid` lacks `agencyPersonnel`, so `resolvePersonnelOrganTypeByRoutePath` misclassifies it as developer (01); rely on `auditBusCode`'s `|| ORGAN_TYPE_AGENCY` fallback and `changeActive`'s second argument forcing `ORGAN_TYPE_AGENCY`; under the thin shell `isPersonnelChangeRoute` is always true and `changeRecordId` comes from the last path segment.
- The detail API at `api/company/personnelRecord.js:195` uses `POST /company/personnelRecordChange/detail` with a bare changeId (19-digit ID sent as a quoted string); `request.js` `normalizeV3ApiUrl` does not rewrite `/detail`.
- `detail.vue` already dispatches to `AgencyPersonnelDetail` when `meta.busCode===jgcyrybg`; `todoRouteRegistry.js:141` was reverted, removing regression risk.

## Separate Records
- Local 8098 personnel-change verification, backend HTTP 400 defect findings, outstanding verification actions, and handoff documents are in the `zhi3_verify_chain` entity, previously referenced as `zhi3_local_verify_chain`.
- Bug 6962 CSS, captcha, and closure details are in the `zentao_bug_6962` entity.

<!-- MEMORY_FIELDS
{
  "category": "frontend_project",
  "name": "zhi3_admin_h5",
  "source_extraction_id": "731bf389ddac4df88fb4e5d6f9351370",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 9,
  "memory_type": "entities"
}
-->