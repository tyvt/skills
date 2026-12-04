# Summary
2026-12-01，分支A在禅道7120验证中完成：t4合法登录态下按 savePortalReturnUrl 逻辑写入 portal-return-url=http://localhost:8092/，点击「我的」→「退出登录」→确认「退出」后整页回跳 http://localhost:8092/#/UnifiedLogin；截图 z7120-branchA-logout-20261201-114425.png 自检有效并落 TEMP。
# 2026-12-01 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: 两分支验证证据如下，请肉眼确认：

**分支A（ticket 来源）**——从门户 `window.open` 进手持端、合法登录后写 `portal-return-url`，点「退出登录」→确认「退出」，整页回跳门户登录平台（URL 实测 `http://localhost:8092/#/UnifiedLogin`）：

![分支A-退出回跳门户](<C:/Users/Administrator/AppData/Local/Temp/z7120-branchA-logout-20261201-114425.png>)

**分支B（直接登录）**——退出验证通过：

![分支B-退出验证](<C:/Users/Administrator/AppData/Local/Temp/z7120-branchB-logout-20261201-112518.png>)

按前端验证门，需你确认通过后我才会提交（代码已推送）、回写禅道并附图、最后清理产物。
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: 用户跳过选项、反问了一个关键技术问题：门户地址是否写死。这需要基于代码事实回答，不能凭记忆。我读 ticketAuth.js 剩余部分（96–122），确认回跳地址的来源。
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: 不是写死的配置参数——代码层面和本次验证层面都不是固定值：

**生产逻辑**（`src/utils/ticketAuth.js`）：
- `savePortalReturnUrl()`（:74-90）从 `window.document.referrer` **动态提取**：跨源校验通过后取 `new URL(referrer).origin + pathname` 存入 `portal-return-url` key。门户 `window.open` 打手持端时，referrer 就是门户自身地址，故回跳目标随门户地址自适应。
- `redirectAfterLogout()`（:114-122）退出时读该 key 整页回跳；key 无效则回落本地登录页。
- 固定的只有 key 名 `portal-return-url`（:67），**值不写死**。

**本次验证**：key 值是用与生产函数**同一套逻辑**（`new URL(document.referrer).origin+pathname` + 跨源门）从 t4 真实 referrer `http://localhost:8092/` 算出来的，不是手写固定串。因真 ticket 拿不到，采用文档第 8 节既定的 eval 复刻形态写入——这点如实说明，它验证的是「referrer→key→退出回跳」这段链路，而非完整换票自动写入。

这个回答是否解开疑虑？验证门仍需你拍板才能继续（回写禅道 + 收尾）。

<!-- MEMORY_FIELDS
{
  "event_name": "分支A退出回跳验证",
  "goal": "验证分支A回跳",
  "summary": "2026-12-01，分支A在禅道7120验证中完成：t4合法登录态下按 savePortalReturnUrl 逻辑写入 portal-return-url=http://localhost:8092/，点击「我的」→「退出登录」→确认「退出」后整页回跳 http://localhost:8092/#/UnifiedLogin；截图 z7120-branchA-logout-20261201-114425.png 自检有效并落 TEMP。",
  "ranges": "52-56",
  "source_extraction_id": "d7f736293115424eb1da54f9a8fa02e5",
  "version": 1,
  "memory_type": "events"
}
-->