# zhi2 web admin（实体记录）


# zhi2_web_admin
zhi2_web_admin is the Vue H5 frontend submodule of Suzhou Real Estate Monitoring V3 that carries presale and current-sale plan maintenance pages and company record workflows.

## Repository Baseline
- It is a git submodule of the parent repository "Suzhou Real Estate Monitoring V3" at path `zhi2-web-admin`, is a Vue H5 frontend, and uses main branch `develop/v3.0.0`.
- 于 2026-12-09 the working directory was `D:\repository\苏州市房地产监测V3\zhi2-web-admin`.
- It uses Vite 8.3.5, emits build output into the parent repository dist, and bug6169 was fixed in 提交 `b1bb05685`.
- The directory was once empty and missing a `.git` link, unrelated to agent worktrees; the gitdir had all 提交s and 2026-11-09 recovery used `git submodule update`.
- Relevant pages include `src/views/presale/cashsale/plan/detail.vue`, `src/views/presale/permit/plan/detail.vue`, and `src/views/commercialHousingSales/presale/exchangeContract/index.vue`.

## Rules And Relations
- AGENTS.md rule 7 requires `zs-table-column` dictionary/label columns to pass `dictUrl` (for example `BIZ_STATE`); `displayColumns` only recalculates on column signature changes, and async `getDicts` options that are not backfilled show raw codes; bug6436 提交 `7ea6073b1` changed exchangeContract business status from `options: this.bizStateOptions` to `dictUrl: 'BIZ_STATE'`.
- AGENTS.md states `public/version.json` is a build artifact that must not be 提交ted, but it is tracked; stash/restore it separately before 提交ting and stage only target files.
- Detailed bug-fix changes, 提交s, and ZenTao statuses are stored in zentao_bug entities such as `zentao_bug_6297`, `zentao_bug_6514`, `zentao_bug_6520`, and `zentao_bug_6909`.
- 于 2026-12-07 `FundPlanChangeDetailController` was checked: `@RequestMapping("/prefund/changedetail")`, `@PostMapping("/delete")`, and `deleteByIds(@RequestBody List<Long> fundPlanChangeDetailIds)` calls `fundPlanChangeDetailService.deleteByIds(...)`.
- Agency form, phone validation, routing, audit-workflow details, and the 2026-12-10 bug7389 investigation are referenced as `agency_basic_form`, `contact_phone_validation`, `agency_record_routing`, `company_record_agency_audit`, and `bug7389`.

## Component Pointers
- Institution change detail loading and form submission details are stored in the `agency_record_detail` entity.
- Agency basic information detail navigation and change-start behavior are stored in the `basic_info_detail` entity.
- Institution administrator edit constraints are stored in the `company_admin_page` entity.
- Certificate list/detail views, APIs, todo mappings, and routes are stored in the `certificate_pages` entity.
- The 2026-12-09 submodule log also included `1e238322a` (filter deleted buildings), `557f270ef` (add regulatory policy version), `fb3fcb204` (rename certificate list status header), and `a86fda43a` (remove building maintenance fields).

## Login And Agency Paths
- `src/utils/auth.js` stores `Admin-Token` and `Tmp-Token` in `sessionStorage`; `getToken`/`setToken`/`removeToken` use `Admin-Token`, and temporary-token helpers use `Tmp-Token`.
- `src/views/login.vue` imports `setToken` from `@/utils/auth` at line 154; `handleLoginSuccess(res)` at line 497 saves `data.accessToken` via `setToken(data.accessToken)`, and login flows call `handleLoginSuccess(res)` at lines 581, 595, and 609.
- `src/api/company/companyRecord.js` contains `'toB/agencyRecord/detail'` at lines 75 and 142.


<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "zhi2_web_admin",
  "source_extraction_id": "d47dcef90a6f457783dd60b0339beea6",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 26,
  "memory_type": "entities"
}
-->