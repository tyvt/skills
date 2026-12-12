# 园区V2H5
园区V2H5 是位于 `D:\repository\园区V2H5` 的本地 C 端物业服务 H5 前端，用于维修资金申请页面和公告页面。

## 页面与路由
- `pages_sinking_fund` 根包含 `index`（“维修资金使用”）、`apply-list`（“维修申请”）、`detail`（“维修资金使用详情”）和 `publicity`。
- 公告路由包括 `about/privacyPolicy`（“隐私协议”）、`announcement/detail`（“公告内容”）、`announcement/index`（“公示公告”）、`committee/application/announcement`、`community/announcement/index`、`project/announcement/index`、`subdistrict/announcement/index`。
- 2026-12-08，`http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=1` 以标题“维修申请”加载，整页截图保存到 `C:/Users/ADMINI~1/AppData/Local/Temp/zt1497-applylist-20261208-115939.png`。

## 本地环境与登录
- 应用由 nginx 在 8201 端口本地提供；nginx 曾以 HTTP 000 和 curl exit 7 失效，重启后观察到 HTTP 200 和 nginx.exe 进程。
- 未登录访问 `apply-list` 会跳转登录页；登录页显示手机号、图形验证码、短信验证码、协议控件、登录按钮和“账号密码登录”选项。
- 单个查询参数如 `?projectId=1` 可用于直接导航；& 号和带引号 URL 会导致 shell 或类似 DNS 的导航失败。

## 验证与数据链逻辑
- 2026-12-08 确认 `selectHousePage` 和 `selectMaintenanceApplyPage` 是以 `houseId` 为键的维修资金使用链；公告深链 `apply-list?projectId=&stage=Y/J` 调用 `fetchProjectApplyList`/`listProjectApply` 并以 `projectId` 为键，因此房屋的 10 条申请无法验证这些深链。
- `apply-list.vue` 从 URL 加载 `projectId` 和 `stage`；有 `projectId` 时调用 `fetchProjectApplyList`，否则调用 `fetchApplyList`；返回一条申请时自动跳转，多条申请时打开操作面板。
- `goDetail` 跳转到 `/pages_sinking_fund/detail?applyId=<id>&stage=<Y|J>`；`detail.vue` 的 `onLoad` 读取 `applyId`，仅当 `options.stage` 为 G/Y/J 之一时设置 `currentStage`，然后调用 `loadDetail()`。
- `api.js` 将前端阶段 G/Y/J 映射到业务类型 3/0/1 和金额后缀 G/Y/J；阶段详情调用传递 `applyNo: applyId` 和 `businessType: stageMeta(stage).businessType`。
- `selectPrintFileList` 和 `selectDecisionDetail` 也接收 `applyNo` 与 `businessType`；`externalId=SHARE_SCOPE` 表示按该维修对象的共享范围打印。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "yuanqu_v2h5",
  "source_extraction_id": "a44a39afad344478ae89d52664194464",
  "version": 3,
  "memory_type": "entities"
}
-->