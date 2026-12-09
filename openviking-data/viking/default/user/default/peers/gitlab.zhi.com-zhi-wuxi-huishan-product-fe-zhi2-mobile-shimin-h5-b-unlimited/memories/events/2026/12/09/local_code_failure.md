# Summary
On 2026-12-09, the local `/code` captcha endpoint returned HTTP 502 Bad Gateway with a 157-byte nginx/1.27.0 HTML error page.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: Let me test the `/code` captcha endpoint via HTTP and check password encryption.
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
=== captcha endpoint ===
HTTP=502 size=157
<html>
<head><title>502 Bad Gateway</title></head>
<body>
<center><h1>502 Bad Gateway</h1></center>
<hr><center>nginx/1.27.0</center>
</body>
</html>

=== password encrypt ===
import CryptoJS from 'crypto-js'...

<!-- MEMORY_FIELDS
{
  "event_name": "local_code_failure",
  "goal": "Check local captcha",
  "summary": "On 2026-12-09, the local `/code` captcha endpoint returned HTTP 502 Bad Gateway with a 157-byte nginx/1.27.0 HTML error page.",
  "ranges": "11-14",
  "source_extraction_id": "30c00044c7634214b9a43c8954ce37d9",
  "version": 1,
  "memory_type": "events"
}
-->