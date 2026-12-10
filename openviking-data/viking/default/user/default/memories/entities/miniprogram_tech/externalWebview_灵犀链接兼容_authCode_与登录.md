---
audit_status: valid
last_checked: 2026-11-27T03:20:47+08:00
verdict_note: 小程序 externalWebview.vue 命中 getQueryParamsFromOptions/lingXiAutoLoginTriggered，灵犀链接兼容属实
---
# externalWebview 灵犀链接兼容 authCode 与登录
externalWebview 复用 getQueryParamsFromOptions 解析 authCode/authoCode 以触发灵犀链接；onLoad 在没有 token 时运行 startLoginFlow()。

## 触发与解析
- 复用 `getQueryParamsFromOptions` 解析 `authCode` 或 `authoCode` 并触发灵犀链接
- 在 `onLoad` 时如果没有 token，设置 `lingXiAutoLoginTriggered` 并执行 `startLoginFlow()`

## 执行链
- 在 `refreshFromServer()` 之后，调用 `maybeRunLingXiSelectMyHouse()`
- 在非 dev 构建中，当 `authCode === '0'` 时，不请求 `selectMyHouse`

## 验证与归属
- 证据：提取来源=cursor session=38603878-ea6a-4871-8ac2-8531b6c94bb4
- 文件：pages/webview/externalWebview.vue、pages/user/index/index.vue、utils/portal-user.js、pages/webview/temp.vue
- 来源 session：38603878-ea6a-4871-8ac2-8531b6c94bb4；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "miniprogram_tech",
  "name": "extwebview_lingxi_login",
  "source_extraction_id": "74400517991b4f5fbc932da6d5306cd6",
  "version": 1,
  "memory_type": "entities"
}
-->