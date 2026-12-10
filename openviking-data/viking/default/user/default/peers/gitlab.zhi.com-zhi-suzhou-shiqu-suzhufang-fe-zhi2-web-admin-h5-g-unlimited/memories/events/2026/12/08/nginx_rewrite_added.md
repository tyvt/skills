
# 摘要
2026-12-08，D:\nginx\conf\env-sites\zz-bug7346-verify.conf 被更新，把 /undefined/* 请求重写到 /api/v2.0/*，使 zhi2-web-admin 的浏览器登录流程能使用可用的 API 前缀。
# 2026-12-08（星期二）ChatLog：
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**：找到根本原因：测试模式构建带有 `VITE_APP_BASE_API=undefined`，因此应用调用 `/undefined/code`（返回 SPA HTML——验证码 `undefined`）。HTTP 登录证明 `/api/v2.0/*` 可用。我会在临时 conf 里加一条 nginx 重写 `/undefined/* → /api/v2.0/*`，让应用自身的登录流程完整可用。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**：文件 D:\nginx\conf\env-sites\zz-bug7346-verify.conf 已成功更新。


<!-- MEMORY_FIELDS
{
  "event_name": "nginx_rewrite_added",
  "goal": "support login verification",
  "summary": "On 2026-12-08, D:\\nginx\\conf\\env-sites\\zz-bug7346-verify.conf was updated to rewrite /undefined/* requests to /api/v2.0/* so the zhi2-web-admin browser login flow could use the working API prefix.",
  "ranges": "119-120",
  "source_extraction_id": "fca4bc671dd44f3eb55bdd25ea233a98",
  "version": 1,
  "memory_type": "events"
}
-->