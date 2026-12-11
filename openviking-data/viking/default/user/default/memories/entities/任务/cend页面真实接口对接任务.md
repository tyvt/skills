# 取消 Mock 全页真实接口任务
Story1546 租赁 H5 的 `cend-real-api-all-pages` 任务，目标是把租赁相关页面从 Mock/静态稿切到 C 端真实接口。

## 目标与计划
- 用户原话：「取消Mock状态，所有页面都对接真实接口」；「对照 Story1546 后端接口定义，补齐各页面真实数据对接方案。」
- 计划 `D:\plan\苏州市区租赁一件事H5\cend-real-api-all-pages.md` 已批准：status=approved、human_confirmed=true、approved_version=1、approved_sha256=bc869aac2f926309f0d598335e42528851e41cad3f83fe206fb924c46c7756d4。
- 交接链 chain_id=`cend-real-api-all-pages`，hop=1，maxHops=10；交接原因是本会话等效成本 1.00M、档位 mid。
- 2026-12-11 用户确认接续，按 P0 先做 `certificate.vue` 模板和 `stepLeaser.vue` 真实 save。
- 计划证据：仓内无 `VITE_*MOCK` 开关，问题在多页静态 HTML 迁移稿；`request.js` 与 `leaseContract.js` 已封装真实请求；后端证据包括 `LeaseContractCendController.java:100-134` 的 `verificationInfo`/`detail` 返回 C 端 VO，`LeaseContractSaveDto.java:89-103` 的 `attachmentList`、`lessorList`、`lesseeList`。

## 已完成
- 已完成 `src/utils/leaseContractForm.js`：详情格式化、`buildLeaseSavePayload`、共有人/当事人映射、`applicantType` 修正（`applicantIdentity`→`applicantType`）。
- 已新建 `src/composables/useLeaseContractDetail.js`，提供只读 `detail({ id })` 状态；`detailLeaser.vue`/`detailTenantry.vue` 脚本已接 composable，模板已绑 `houseAddressDisplay`、当事人、租期、驳回/证明按钮条件渲染。
- `certificate.vue` 仅 script 已完成 `onLoad`→`detail`+`certificate`、`download()`；证书 URL 字段为 `certificateUrl`（`CendCertificateVo.java:22`），模板当时仍是 base64 占位图，未绑 `previewUrl`/`@click`。
- `stepHouseInfo.vue` 已接 `verificationInfo` 与 `coOwnerList`，核验区 `:value` 绑 API，`next`/`confirmSave` 保存共有人；暂存弹窗确认按钮可能未绑 `confirmSave`；`propertyVerify.vue` 和 mine 页 `index.vue` 此前已对接。
- 2026-12-11 开工快照：前端工作区 `D:\repository\苏州市区租赁一件事H5` 在 master，dirty=12，HEAD `117b843f73e2`。

## 待办与完成判定
- P0 `certificate.vue` 模板：接 `:src="previewUrl"`、`@click="download"`，删除 base64 占位图；第 58 行是 403627 字符 base64，第 62 行按钮缺少 `@click`，已用 pwsh 按行替换，工具输出显示下载按钮已带 `@click="download"`，仍需复核。
- P0 `stepLeaser.vue`：从 `draft.leaseInfo` 回填，`next`/`confirmSave` 调 `buildLeaseSavePayload` + `save`。
- P0 `stepTenantry.vue`：用 `partyListQuery` 拉 `lessor.list`/`lessee.list`，去 Mock，`next`/`confirmSave` 可按整组 `save` 带 parties；P0 `addPersonInfo.vue`：`onLoad` 读取 kind 与 `draft.leaseContractId`，用 `mapPersonalPartyAddPayload`，接 lessor/lessee.add。
- P0 `stepAnnex.vue`：空附件列表，`submit` 对齐 `SubmitInfoDto`（非 `attachmentIds`），补齐 `t_appendix` 上传 URL；P1 `repeatRecord.vue`：`onLoad` 使用源 `id`，查看已有申请跳 detail；各步暂存弹窗统一绑 `confirmSave`（house/leaser/tenantry/annex）。
- P1 执行 `npm run build:h5` → agent-browser 验证并截图到 `$env:TEMP` → 用户确认后才提交推送；P2 查清 jar 内 `SubmitInfoDto` 字段与前端 submit body；完成判定：build:h5 通过、browser 证据齐、无页面硬编码 demo 文案、用户确认后再推送。

## 约束与坑
- `detail`/`verificationInfo`/`certificate` body 用 `{ id }`（`LeaseContractIdDto`）；list/CRUD 用 `leaseContractId`。
- 后端 `LeaseContractSaveDto` 使用 `attachmentList`、`applicantType`；附件先 `t_appendix`，busCode=zlhtba。
- 仅改 `D:\repository\苏州市区租赁一件事H5`；后端只读参考 `苏州市房地产检测V3后端仓库-wt-story1546-cend`；未 browser 确认前不推送。
- 宽目录 `grep path=src` 会触发 orchestrator-gate，需窄到单文件；后端仓库根 glob/grep 易 gate，用 read 已知 controller 路径。
- 勿整页读 483 行 Vue，使用 grep 行号 + offset read；`detailLeaser` 已删除 duplicate 静态 progress，勿恢复；`buildPropertyDraftSavePayload` 必须用 `applicantType`。


<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "cend页面真实接口对接任务",
  "source_extraction_id": "7afdf53ae4ba49af9a5b2c817966feb1",
  "version": 1,
  "memory_type": "entities"
}
-->