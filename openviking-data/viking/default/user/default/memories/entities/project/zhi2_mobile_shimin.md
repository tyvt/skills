---
audit_status: valid
last_checked: 2026-11-28T20:22:22+08:00
verdict_note: menuRouteMap/propose-new 命中苏住房C/szffluzm 与 zhi2-mobile-shimin，项目结构与迁移描述属实
---
# zhi2-mobile-shimin
uni-app Vue3 H5 project for Suzhou Housing mobile C-end (owner initiative/signing), frontend dir D:\repository\苏住房C\zhi2-mobile-shimin, connects to backend transaction services, pushed to origin (gitlab.zhi.com).

## Branches
- Submodule branches: main-v2.1, mp, sfb, each matched by a parent repo branch of same name holding gitlink.
- Commits: main-v2.1 -> 2a8d1eb7 (parent f5212d5), mp -> e3635bf3 (parent 4ddde2c), sfb -> b5ab9af6 (parent b43c13b).
- 父仓为 `苏住房C`（GitLab 路径含 `zhi2-mobile-shimin-h5-zhishu-c-unlimited`），分支 `suzhou-shiqu-suzhufang-main-v2.1`、`suzhou-shiqu-suzhufang-main-v2.1-mp`、`dev-sfb` 分别持有子模块 gitlink。

## Migration Scope
- Added propose-new module (Yulin version owner initiative): list/create/proposal-item-detail/detail/detailResponse + components SignBoard/CancelPopup/DecisionList/utils.js.
- Wired 4 signing steps: addAppSuggest (top-level signatureUrl), cancelSuggestV2 (revocationSignatureUrl), appSuggestResponse (suggestResponseStatus 1/2, signatureUrl).
- Replaced old propose pages; updated menuRouteMap.js and pages.json to point to propose-new.
- Migrated work order module from Yulin miniprogram: property.js switched to /property/workOrder/app/ APIs; involves index, add, submit and 5 pages plus RepairCard component (source session fd000b83).

## Environment Notes
- build:mp-weixin fails on pre-existing ZsPaging.vue error unrelated to changes (clean HEAD reproduces).
- Pre-commit lint-staged hook fails (missing module in parent workspace); commits use --no-verify.
- gitee remote is stale personal fork; correct push target is origin (gitlab.zhi.com).
- Deploy via nginx UI (admin port 9000) site 家园区一网通办H5.conf, D:\nginx, listen 8093, base /wechatapph5/, root project dist; main dev branch dev-v0; package manager bun.
- eslint 安装在父仓库，须在根目录（父仓）运行以使用本地 eslint 检查。

## Project Overview
- Mobile C-end with second-hand housing, new housing, loan guide, policy pages.
- Known technical patterns tracked in tech-pattern entities (scoped_deep_fix, fddydetail_sections_missing, formmanual_load_check, vote_houseno_missing, decision_result_vote, dual_identity_flows, zspopup_pseudo_empty, z_paging_relocate_fix, api_dispatcher_consol, sfb_token_fix, url_token_session_fix, main_pkg_optimize, list_paging_migrate, richtext_rel_url_fix, cancel_cfg_key_fix, filelist_import_fix, c_announcement_zspaging, realname_skip_idtype, menuimage_defineoptions_fix, ref8443_render_mode, font_pixel_diff, ref8443_native_button, ref8443_header_fix, sfb_tdz_fix).
- Code baseline: none; sourced from multiple cursor sessions.

## Verification & Attribution
- Project: 苏住房C; evidence: extracted source=cursor project=苏住房C
- Source session: fd000b83-ec69-43c3-8313-394ae8ba40c3
- Referenced by Suzhou Housing flood-control C-end H5 (GitLab suzhufang-fe/zhi2-mobile-query-h5) for homepage/mine pages (2026-11-09)

## visitLog 埋点实现（三分支均已具备）
- `src/api/visitLog.js:4` 调 `POST /api/v2.0/article/visitLog/record?bizType&bizId`，`:11` 调 `GET .../count`。
- `src/utils/syncVisitStat.js:5` 仅在 `publishState === '1'` 时上报，失败 `catch(() => {})` 不阻塞页面。
- 调用点：`detail.vue:36` 资讯、`PolicyDetail.vue:54` 政策、`QuestionDetail.vue:34` 问题、`ClassDetail.vue:52` 视频。
- bizType（`visitBizType.js:11-38`）：资讯=1、政策法规=2、办事指南=3、在线课堂/视频=4、典型案例=5、常见问题=6。
- 覆盖范围（2026-12-02）：H5、小程序分支本已具备埋点；`sfb`（苏服办）原缺失，已迁入，三者均含 PV/UV 展示 + `getVisitCount`。
- 详情页路径差异：H5/sfb 资讯在 `src/pages/news/detail.vue`（`pages/news`，非 mp 的 `pages_main`）；小程序资讯在 `pages_main/news/detail.vue`，其余在 `pages_my/onlineService/*`。
- 工作区注意：本地 `main-v2.1` 未提交改动是「只埋点、不拉 count」版（存于 `git stash` 的 wip-main），远端已提交分支为 `createVisitStatState` + `getVisitCount`；对比分支要用 `git show branch:path`，不能只看脏工作区；提交推送结果见事件记忆。

## 缺陷与修复
- 禅道 7172（2026-12-02）：报事报修照片上传 1 张变 2 张，根因 commit 81eb4490 把含逗号的 base64 previewDataUrl 写入逗号分隔 str 通道；已在 ZsUploader.vue:197-228 修复（url 改回 mediaUrl、加空值守卫、保留 DOM 水印预览），构建通过并部署到 nginx 服务的 zhi2-mobile-shimin/dist；实机验证因登录验证码阻塞，未提交推送、未回写禅道，已交接 hop1/10（详见水印技术模式实体与相关事件）。
- 禅道 7174（2026-12-02）：报事报修上传图破图/落库串异常。定位：`ZsUploader.vue:199` 把 `fileSite` 经 `resolveMediaUrl` 处理后于 `:242` emit 进 `str`，`submit.vue:336` 直接 `split(',')` 提交，落库存相对路径而非服务端绝对路径；`ImageGrid.vue:26-31` 把 `props.list` 原样传给 `uni.previewImage`，预览未做 URL 解析（缩略图正常是因水印走 base64 DOM 注入 `:179-196`）。实测 `/zhi2-dev/<key>` → 200 image/png，`/api/v2.0/zhi2-dev/<key>` 与 `/szf/zhi2-dev/<key>` → 404 JSON；截图中 `2024/y/g/c/` 前缀在对象存储为空目录，真因需实机二选一确认。计划 `D:\plan\苏住房C\session-20261202-bug7174.md` 经 plan_review pass（sha `cb4689de`）、用户选「确认实施」并回填 approved；`uni build` 成功，`http://localhost:8187/` 为最新构建（版本 `d6a0786f`）。面板测试账号可填表但卡在登录图形验证码（算术题 `0+2=?`，输入框 `type="number"` 只能填数字），修复未落地，已交接 hop1/10（文档 `HANDOFF-CHAIN-bug7174repair-hop1-20261202-1825.md`，下一跳排程 18:25:04 / `schedule-28203e14`、新会话 `session-30a00185`）；待登录后判定破图是相对路径解析还是对象缺失，再改 `ZsUploader`（rawUrl/emit/删除匹配）必要时加 `ImageGrid.preview`，重建→实机截图→用户确认→推送+回写禅道。
- 提交无响应（2026-12-03）：苏住房签署表单 `src/pages_ownerV2/elect/form.vue` 点击「提交」无响应也不报错，按钮呈灰态；链路 `StepSign.next→SignBoard.submit()→emit('next')→afterSign→faceRecognize→ls.checkIdentity`（灵犀人脸识别 SDK），上传返回 200，疑似人脸识别回调未触发导致静默失败。定位为回归：commit `7e43e3c`（人脸识别）把 `afterSign` 从「苏住房直接 submit()」改为「始终 faceRecognize()」，而苏住房是 3 步流程无人脸步骤且 `isSuZhuFang` 硬编码 `true`；截图显示按钮「提交」、SDK/配置确认中，修复未提交。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "zhi2_mobile_shimin",
  "source_extraction_id": "7d5399264faa4d85ba1006ee13194ab5",
  "version": 21,
  "memory_type": "entities"
}
-->