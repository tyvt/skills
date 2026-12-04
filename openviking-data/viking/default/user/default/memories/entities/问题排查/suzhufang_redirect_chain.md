# 苏住房手持端回跳链路排查
这是 2026-12-03 对苏住房手持端接收与门户 dev 回跳路径的排查记录。

## 接收端状态
- 2026-12-03 确认手持端接收逻辑提交 `3edd58c` 此前已推送且未改动，接收逻辑正确；门户 dev 域名 `…zhishusz.com` 已命中手持端白名单。
- 2026-12-03 带缓存绕过检查确认手持端 test 当前 build-commit 为 `3edd58c`（不带缓存参数亦一致），已更新成功；早先 `build-commit=0de6b75` 的判断已过时。

## 前端 bundle 排查
- 2026-12-03 门户 dev 入口 bundle 从 `index-BDYgmR6_.js` 变为 `index-DXw2o-ag.js`，主 bundle 中 `returnUrl`/`searchParams`/`sso/jump` 命中均为 0，`systems/index` 命中 2 次。
- 实际 `systems/index` 页面代码在异步 chunk `assets/pages-systems-index.DlJSrr1j.js` 中，之前只查主 bundle 导致误判。

## 验证受阻
- 2026-12-03 用户实测仍不行且看到跳转 URL 没有 `returnUrl`；已进入 P0 前端验证门，但门户 dev 与手持端 test 在 agent-browser 中均被强制升级 https 并命中 SSL VPN 登录页，浏览器侧无 VPN 会话，实机复现受阻。

## 待定位
- 2026-12-03 当前待定位：门户跳转路径为 `enter()`→`jumpToPortalApp()`→`openRedirect()`→`window.location.href`，代码含 `searchParams.set("returnUrl",...)`；怀疑 `/sso/jump` 返回的 redirectUrl 结构复杂或 `new URL(url).searchParams.set` 抛异常走 catch 回退直跳，计划用 curl 获取真实 redirectUrl。


<!-- MEMORY_FIELDS
{
  "category": "问题排查",
  "name": "suzhufang_redirect_chain",
  "source_extraction_ids": [
    "c8bbf425d48247e496d0f81cbbf93354",
    "d8e6401ac0de4bcda940b88f5e81ecbf"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->