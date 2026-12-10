
# 门户票据回跳门控
手持端登录流程只有在票据交换成功后才持久化门户回跳 URL。

## 代码行为
- 在 login/index.vue:263-269 中，只有 portalTokenByTicket(urlTicket) 成功并返回有效 token 字符串后，才会调用 savePortalReturnUrl()。
- 伪造票据会返回 HTTP 400，因此不会写入 portal-return-url。
- 本链禁止 mock-token 绕过；合法 token 必须来自真实登录。

## 已验证路径
- 分支 A 从 t1 门户标签页通过 window.open 携带 ticket 打开新标签页，使门户成为 referrer。
- 随后票据交换链写入 portal-return-url，登出验证前必须用 eval 确认。
- 分支 B 已在 hop22 验证，hop23 明确不得重跑。

## 来源背景
- 该模式在 hop23 从 bug7120 交接文档、hop13 真实票据交换笔记、hop22 交接文档及定向代码读取中恢复。
- 适用于 zhi2-mobile-shimin-h5-b-unlimited 手持端的禅道 7120。
- 评审时，t2/t4 仍是 user=mock-token-z7120，不具备合法登录状态。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "technical_pattern",
  "name": "portal_ticket_return",
  "source_extraction_id": "3c033e58f37c4f68ab07f816ce50104e",
  "version": 1,
  "memory_type": "entities"
}
-->