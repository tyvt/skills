# Summary
Em 2026-12-08, após a sessão encerrada no aplicativo 物业手持B端, o acesso à aba Trabalho (工作台) redirecionou para a página de autenticação em http://localhost:8182/#/; a tentativa de alterar diretamente o hash para #/pages/workbench/index também foi redirecionada para a página de autenticação.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: 退出后停留我的页显示「点击登录」（7120 行为保持）。现在关键验证：点底部「工作台」tab，看守卫是否拦截。
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
✓ Done
---URL---
http://localhost:8182/#/
---SNAP---
- textbox [ref=e15]
- textbox [ref=e16]
- textbox [ref=e14]
- generic "立即登录" [ref=e13] clickable [cursor:pointer]

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: 点工作台 tab 已被 `useAuthPage` 的 onShow 守卫拦到登录页。但 bug 原始路径是「返回页面→工作台→点功能项」，需验证绕过 onShow（直接切 hash 到工作台）后，新增的**入口守卫**是否也能拦住功能项点击。这是本次修复的核心。

直接改 hash 到工作台，看是否渲染、点报修工单是否被 ensureLogin 拦截。
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
"#/pages/workbench/index"
---URL---
http://localhost:8182/#/
---SNAP---
- textbox [ref=e19]
- textbox [ref=e20]
- textbox [ref=e18]
- generic "立即登录" [ref=e17] clickable [cursor:pointer]

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: 直接切 hash 也被 onShow 守卫弹回登录页。为精确验证**新增的入口守卫**（独立于 onShow），我要构造：登录后停在工作台（功能项已渲染）→ 页面内清除 token（模拟退出的登录态）→ 点报修工单，观察 ensureLogin 是否拦截。

重新登录（当前在登录页），先取验证码。

<!-- MEMORY_FIELDS
{
  "event_name": "Redirecionamento da página de trabalho para autenticação",
  "goal": "verificar redirecionamento",
  "summary": "Em 2026-12-08, após a sessão encerrada no aplicativo 物业手持B端, o acesso à aba Trabalho (工作台) redirecionou para a página de autenticação em http://localhost:8182/#/; a tentativa de alterar diretamente o hash para #/pages/workbench/index também foi redirecionada para a página de autenticação.",
  "ranges": "56-62",
  "source_extraction_id": "55ff1da8b7ba460c8f4b9e8caae4f69a",
  "version": 1,
  "memory_type": "events"
}
-->