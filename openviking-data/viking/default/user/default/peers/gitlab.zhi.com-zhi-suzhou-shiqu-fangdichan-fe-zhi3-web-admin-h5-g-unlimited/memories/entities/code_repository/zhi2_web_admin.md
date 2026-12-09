# zhi2_web_admin
zhi2_web_admin is a frontend H5 admin submodule of Suzhou Real Estate Monitoring V3, carrying presale and cash-sale plan maintenance pages.
## Repository Baseline
- It is a git submodule of the parent "Suzhou Real Estate Monitoring V3" repository at path zhi2-web-admin, is a Vue-based H5 frontend, and has main branch develop/v3.0.0.
- The working directory shown on 2026-12-09 was D:\repository\苏州市房地产监测V3\zhi2-web-admin.
- It was built with Vite 8.3.5; output goes to the parent repo dist; the bug6169 fix commit is b1bb05685.
- The submodule directory was once empty with a missing .git link, a pre-existing uninitialized/damaged state unrelated to agent worktrees; its gitdir had all commits and could be restored with git submodule update on 2026-11-09.
- Related pages include src/views/presale/cashsale/plan/detail.vue, src/views/presale/permit/plan/detail.vue, and src/views/commercialHousingSales/presale/exchangeContract/index.vue.
## Repository Rules and Relations
- AGENTS.md rule 7 requires zs-table-column dictionary/tag columns to pass dictUrl, for example dictUrl: 'BIZ_STATE'; displayColumns recomputes only on column-signature changes, so async options from getDicts do not backfill and show raw codes; bug 6436, commit 7ea6073b1, changed the exchangeContract business state column from options: this.bizStateOptions to dictUrl: 'BIZ_STATE'.
- AGENTS.md says public/version.json is a build artifact that must not be committed; it is tracked, so stash/restore it separately before commit and stage only target files.
- Detailed bug-fix changes, commits, and Zentao status are stored in corresponding zentao_bug entities such as zentao_bug_6297, zentao_bug_6514, zentao_bug_6520, and zentao_bug_6909.
- On 2026-12-07, FundPlanChangeDetailController was checked: it has @RequestMapping("/prefund/changedetail"), @PostMapping("/delete"), and deleteByIds(@RequestBody List<Long> fundPlanChangeDetailIds) calls fundPlanChangeDetailService.deleteByIds(...).
## Related Component Cards
- Registration banner and component-fix details previously in this card are stored in register_page_header, content_scroll_fix, v_dialog_drag, and appropriate_table entities.

## Certificate Pages
- Certificate list/detail views are under src/views/projectManagement/certificate/consLic/ and src/views/projectManagement/certificate/stateLandLic/, each with index.vue, detail.vue, changeDetail.vue, and components/ (LicTable, StateTable, ConsLicBuildTable).
- Certificate APIs: consLic page uses /presale/consLic/page; stateLandLic uses /presale/stateLandLic/detail, /presale/stateLandLic, /presale/stateLandLic/selectOneByLand, and /presale/stateLandLic/delete (delete takes stateLandLicIds with permission presale:stateLandLic:remove).
- src/constants/todoRouteRegistry.js maps todo codes to certificate detail routes: 060601 -> projectManagement/certificate/consLic/detail, 060604 -> stateLandLic/detail, 060605 -> stateLandLicChange/detail, 060608 -> consLicChange/detail.
- Certificate list page routes are backend-menu driven through meta.filePath and /system/menu/getRouters; direct hash navigation uses /#/projectmanage/certificate/consLic for consLic and /#/projectmanage/certificate/stateLandLic for stateLandLic.

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "zhi2_web_admin",
  "source_extraction_id": "19ed0cf7d7e047c7b195eaec833ff46a",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "version": 15,
  "memory_type": "entities"
}
-->