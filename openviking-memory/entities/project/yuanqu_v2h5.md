# Yuanqu V2H5（记录）
Yuanqu V2H5 is the local C-end H5 property-service frontend in `D:\repository\园区V2H5`, used for maintenance-fund application screens and announcement pages.

## Pages and Routes
- The `pages_sinking_fund` root includes `index` ("维修资金使用"), `apply-list` ("维修申请"), `detail` ("维修资金使用详情"), and `publicity`.
- Announcement routes include `about/privacyPolicy` ("隐私协议"), `announcement/detail` ("公告内容"), `announcement/index` ("公示公告"), `committee/application/announcement`, `community/announcement/index`, `project/announcement/index`, and `subdistrict/announcement/index`.
- On 2026-12-08, `http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=1` loaded with title "维修申请", and a full-page screenshot was saved to `C:/Users/ADMINI~1/AppData/Local/Temp/zt1497-applylist-20261208-115939.png`.

## Local Environment and Login
- The app is served locally by nginx on port 8201; nginx had died with HTTP 000 and curl exit 7, then HTTP 200 and nginx.exe processes were observed after restart.
- Unauthenticated access to `apply-list` redirected to login; the login page showed phone number, graphic captcha, SMS code fields, agreement controls, a login button, and an "账号密码登录" option.
- A single query parameter such as `?projectId=1` worked for direct navigation, while ampersands and quoted URLs caused shell or DNS-style navigation failures.

## Verification and Data-Chain Logic
- On 2026-12-08, `selectHousePage` and `selectMaintenanceApplyPage` were identified as the maintenance-fund-usage chain keyed by `houseId`; announcement deep links `apply-list?projectId=&stage=Y/J` call `fetchProjectApplyList`/`listProjectApply` keyed by `projectId`, so the house's 10 applications cannot verify those deep links.
- `apply-list.vue` loads `projectId` and `stage` from the URL; with `projectId` it calls `fetchProjectApplyList`, otherwise `fetchApplyList`; one returned application auto-navigates, and multiple applications open an action sheet.
- `goDetail` navigates to `/pages_sinking_fund/detail?applyId=<id>&stage=<Y|J>`; `detail.vue` onLoad reads `applyId`, sets `currentStage` only when `options.stage` is one of G/Y/J, then calls `loadDetail()`.
- `api.js` maps frontend stages G/Y/J to businessType 3/0/1 and amount suffixes G/Y/J; stage detail calls pass `applyNo: applyId` and `businessType: stageMeta(stage).businessType`.
- `selectPrintFileList` and `selectDecisionDetail` also take `applyNo` and `businessType`; `externalId=SHARE_SCOPE` means printing by sharing scope for this repair object.

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "yuanqu_v2h5",
  "source_extraction_id": "911bc39cb37a4f3790b57b6fb4dab16f",
  "version": 2,
  "memory_type": "entities"
}
-->