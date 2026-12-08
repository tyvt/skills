# zhi2-mobile-shimin
The zhi2-mobile-shimin project is a Suzhou Housing owner-initiative and signature C-end H5 uni-app Vue3 app with frontend at `D:\repository\苏住房C\zhi2-mobile-shimin` and transaction/push backend services on `gitlab.zhi.com`.

## Identity And Attribution
- Submodules `main-v2.1`, `mp`, and `sfb` matched paired branches with gitlinks: `main-v2.1 -> 2a8d1eb7` (parent `f5212d5`), `mp -> e3635bf3` (parent `4ddde2c`), and `sfb -> b5ab9af6` (parent `b43c13b`).
- The parent repository was 苏住房C; the GitLab path contained `zhi2-mobile-shimin-h5-zhishu-c-unlimited`; gitlinks were `suzhou-shiqu-suzhufang-main-v2.1`, `suzhou-shiqu-suzhufang-main-v2.1-mp`, and `dev-sfb`.
- The C-end covered second-hand houses, new houses, loan guides, and policy pages; baseline was none, origin was multiple Cursor sessions including `fd000b83-ec69-43c3-8313-394ae8ba40c3`, verification was in project 苏住房C, and evidence was `extracted source=cursor project=苏住房C`.
- On 2026-11-09, Suzhou Housing flood-prevention H5 C-end `suzhufang-fe/zhi2-mobile-query-h5` referenced this project for home and "Mine" pages; audit was valid on 2026-11-28T20:22:22+08:00, confirming `menuRouteMap/propose-new` pointed to Su Housing C/szffluzm and zhi2-mobile-shimin and the structure/migration description was true.

## Migration And Environment
- Added propose-new for Yulin owner initiatives: `list`, `create`, `proposal-item-detail`, `detail`, `detailResponse`, plus `SignBoard`, `CancelPopup`, `DecisionList`, and `utils.js`.
- Four signature steps were reported: `addAppSuggest` with top-level `signatureUrl`, `cancelSuggestV2` with revocation `signatureUrl`, and `appSuggestResponse` with `suggestResponseStatus` 1/2 and `signatureUrl`.
- Old propose pages were replaced and `menuRouteMap.js`/`pages.json` pointed to propose-new; the service-order module was migrated from the Yulin miniprogram and `property.js` moved to `/property/workOrder/app/` APIs covering index, add, submit, five pages, and the `RepairCard` component.
- `build:mp-weixin` failed from a pre-existing `ZsPaging.vue` error reproduced on clean HEAD; pre-commit lint-staged failed because a module was missing from the parent workspace, so commits used `--no-verify`.
- The Gitee remote was an obsolete personal fork and the correct target was origin (`gitlab.zhi.com`); deployment used nginx UI/admin port 9000, site `家园区一网通办H5.conf`, `D:\nginx`, listen 8093, base `/wechatapph5/`, and root at the project dist; main dev branch was `dev-v`, package manager was bun, and eslint was installed in the parent repo so it had to run from the parent root.

## Visit Log And Paths
- `src/api/visitLog.js:4` called `POST /api/v2.0/article/visitLog/record?bizType&bizId`; `:11` called `GET .../count`; `src/utils/syncVisitStat.js:5` reported only when `publishState === '1'` and used `catch(() => {})` to avoid blocking pages.
- Call sites were `detail.vue:36` news, `PolicyDetail.vue:54` policy, `QuestionDetail.vue:34` question, and `ClassDetail.vue:52` video; `visitBizType.js:11-38` mapped news=1, policy regulations=2, guides=3, online course/video=4, typical case=5, and FAQ=6.
- Coverage on 2026-12-02: H5 and MP already had visitLog, SFB/苏服办 was absent and migrated, and all three then had PV/UV and `getVisitCount`.
- News H5/SFB was at `src/pages/news/detail.vue` (`pages/news`, not `pages_main`), news MP at `pages_main/news/detail.vue`, and the rest under `pages_my/onlineService/*`.
- Uncommitted `main-v2.1` local changes were the visit-log-only version without count query saved in `git stash` `wip-main`; the committed remote branch was `createVisitStatState` plus `getVisitCount`; comparisons had to use `git show branch:path`, not the dirty worktree, and commit/push results were in event memories.

## Related Issues And Patterns
- Known technical patterns were tracked as tech-pattern entities: `scoped_deep_fix`, `fddydetail_sections_missing`, `formmanual_load_check`, `vote_houseno_missing`, `decision_result_vote`, `dual_identity_flows`, `zspopup_pseudo_empty`, `z_paging_relocate_fix`, `api_dispatcher_consol`, `sfb_token_fix`, `url_token_session_fix`, `main_pkg_optimize`, `list_paging_migrate`, `richtext_rel_url_fix`, `cancel_cfg_key_fix`, `filelist_import_fix`, `c_announcement_zspaging`, `realname_skip_idtype`, `menuimage_defineoptions_fix`, `ref8443_render_mode`, `font_pixel_diff`, `ref8443_native_button`, `ref8443_header_fix`, and `sfb_tdz_fix`.
- ZenTao 7172, duplicate repair photo on 2026-12-02, was tracked in the watermark tech-pattern entity and related events.
- ZenTao 7174, repair upload with broken images/database paths, was tracked separately in `bug7174_repair_upload`; the 2026-12-03 signing-form face-recognition regression was tracked in `signing_face_recognition`.


<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "d261c4c8e86440f898e51cf73e0efdf9",
  "version": 27,
  "memory_type": "entities"
}
-->