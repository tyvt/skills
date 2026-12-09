# Summary
On 2026-12-09, investigation found that login.vue's getCode() POSTs /code with skipCrypto via baseURL /api/v3.0. The remote gateway (openresty/1.21.4.1) returned 405 Not Allowed for all POST requests, including /api/v3.0/code and dictData/listByType, blocking login. Direct backend on port 9214 returned 400 for /code, /v3.0/code, and /api/v3.0/code.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...428 |     },
429 |     getCode() {
430 |       this.codeLoading = true
431 |       this.$post('/code', {}, { skipCrypto: true })...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...g.h5.admin.web.v3.fangdichan.shiqu.suzhou.dev.zhi.com;
49:        location / {
=== curl /code via 8098 ===
code=405
=== curl /api/v3.0/code ===
apicode=405

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...js:160:      baseURL: this.baseURL,
zhi2-web-admin/src/utils/request.js:228:              baseURL: config.baseURL,
=== direct backend 9214 ===
/code=400
/v3.0/code=400
/api/v3.0/code=400

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...(xr||(xr=Zi(ia.default.create({baseURL:"/api/v3.0",timeout:Jr.TIMEOUT_MS}))),xr):Promise.resolve()
=== api/v3 ===
n Fr(t,r){const e="/api/v3.0";if(r){const n=wr(),a=n?`&token=${encod
 r;if(Xn(r))return`/api/v3.0/file/file/previewPublicConfig?path=${en
n Fo(t,r){const e="/api/v3.0";let i;const n={};if(r&&r.ticket)i=`${e
t.create({baseURL:"/api/v3.0",timeout:Jr.TIMEOUT_MS}))),xr):Promise.

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== POST /api/v3.0/code body ===
<html>
<head><title>405 Not Allowed</title></head>
<body>
<center><h1>405 Not Allowed</h1></center>
<hr><center>openresty/1.21.4.1</center>
</body>
</html>

=== POST dictData/listByType body ===
<html>
<head><title>405 Not Allowed</title></head>
<body>
<center><h1>405 Not Allowed</h1></center>
<hr><center>openresty/1.21.4.1</center>
</body>
</html>

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The remote gateway (openresty) returns 405 for POST — including dictData, so hop18's "200" was a GET. Login itself is blocked. Let me test the gateway directly to isolate.

<!-- MEMORY_FIELDS
{
  "event_name": "gateway_blocks_post",
  "goal": "Diagnose login failure",
  "summary": "On 2026-12-09, investigation found that login.vue's getCode() POSTs /code with skipCrypto via baseURL /api/v3.0. The remote gateway (openresty/1.21.4.1) returned 405 Not Allowed for all POST requests, including /api/v3.0/code and dictData/listByType, blocking login. Direct backend on port 9214 returned 400 for /code, /v3.0/code, and /api/v3.0/code.",
  "ranges": "86,98,102,149-151,153-157",
  "source_extraction_id": "666161337bb04f15abad23213a10134f",
  "version": 1,
  "memory_type": "events"
}
-->