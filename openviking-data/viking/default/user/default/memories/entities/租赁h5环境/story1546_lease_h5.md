# 苏州租赁一件事 H5 story1546 环境
story1546 租赁一件事 H5 的本地集成环境和验证记录，与苏房V3通用集成环境分开。

## 本地环境
- 前端仓库为 `D:/repository/苏州市区租赁一件事H5`；`src/api/request.js` 读取 `VITE_BASE_API`，2026-12-09 已创建 `.env` 并启动后台 `build:h5` 以嵌入 API base。
- 2026-12-09 UI 验证 URL 为 `http://127.0.0.1:8202/?cb=1653#/pages/leaseContract/index`，agent-browser viewport 为 390x844。
- 2026-12-09 因未注入 `VITE_BASE_API`，首页出现请求失败 toast；可见 Vue 字面量和该 toast 被判定为数据绑定缺口，不是布局缺陷。
- 2026-12-09 的登录/405 改路由结论当时尚未记录；story1546 的独立截图在当天稍后生成。

## 滚动穿透修复
- 2026-12-10 在 `src/pages/leaseContract` 的 6 个遮罩上全局加入 `@touchmove.stop.prevent` + `@wheel.stop.prevent`：index.vue:152、propertyVerify.vue:114、stepAnnex.vue:239、stepHouseInfo.vue:170、stepLeaser.vue:165、stepTenantry.vue:143；未改接口/身份逻辑。
- 2026-12-10 发现仅改变 hash 内 `?t=` 不会刷新 SPA，旧构建会残留弹窗并阻断点击；需在 hash 前放 cache-buster 并用 `?cb=202612103900#/pages/leaseContract/index` 做真刷新。
- 2026-12-10 新构建通过 `npm run build`（exit 0）；实机弹窗打开时 `wheel`/`touchmove` 均 `defaultPrevented=true`，真实滚轮 `scrollY` 保持 100，关闭后恢复为 100→350；截图保存/展示后用户确认「验证通过」。
- 截图 `C:\Users\Administrator\AppData\Local\Temp\lease-scrollfix-final-20261210-164029.png` 已用于验证，随后与 `lease-scrollfix-modal-open-20261210-162958.png` 及 `lease-scrollfix-task-state` 目录一起删除并复核。

## 提交与清理
- 2026-12-10 本地提交 `a5f1205`：`fix(lease): 全局修复弹窗打开时背景滚动穿透（遮罩拦截 wheel/touchmove）`，6 个 tracked 页面文件共 6 行变更。
- 仓库无远端，提交仅保留本地；预存 untracked 文件 `certificate.vue`、`detailLeaser.vue`、`detailTenantry.vue`、`repeatRecord.vue`、`selectIdentity.vue` 未触碰。
- 2026-12-10 清理后项目 `.task-state` 为 False、tracked 工作区干净；todo 为 0 pending、0 in progress、5 completed。

## 待办
- 2026-12-10 用户新增全局修改要求：弹窗点击「确定」进入下一页前必须先关闭；当前后退返回时弹窗仍打开，需全局修复（尚未实现）。


<!-- MEMORY_FIELDS
{
  "category": "租赁H5环境",
  "name": "story1546_lease_h5",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 2,
  "source_extraction_id": "ee18edd1e494464ab733c70a8666fe63",
  "memory_type": "entities"
}
-->