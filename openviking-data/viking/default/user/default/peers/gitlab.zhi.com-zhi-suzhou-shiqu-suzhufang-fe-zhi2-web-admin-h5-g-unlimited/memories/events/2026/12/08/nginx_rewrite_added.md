# Summary
On 2026-12-08, D:\nginx\conf\env-sites\zz-bug7346-verify.conf was updated to rewrite /undefined/* requests to /api/v2.0/* so the zhi2-web-admin browser login flow could use the working API prefix.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Root cause found: the test-mode build has `VITE_APP_BASE_API=undefined`, so the app calls `/undefined/code` (returns SPA HTML → captcha `undefined`). The HTTP login proves `/api/v2.0/*` works. I'll add an nginx rewrite `/undefined/* → /api/v2.0/*` in the temp conf so the app's own login flow works fully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: The file D:\nginx\conf\env-sites\zz-bug7346-verify.conf has been updated successfully.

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