# Resposta vazia da API de edifícios（记录）
Em 2026-12-09, a requisição `POST /api/v3.0/prefund/regBuild/selectListByFundPlan` para o plano `2130550332687302658` retornou status 200 com corpo `{"total":"0","rows":[]}`, confirmando que a lista de edifícios disponíveis estava vazia.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...[38484.868] GET http://127.0.0.1:8098/assets/zs-pagination-CCySlSyQ.css (Stylesheet) 200
[38484.869] POST http://127.0.0.1:8098/api/v3.0/prefund/versionDetail/page (XHR) 200
[38484.870] POST http://127.0.0.1:8098/api/v3.0/prefund/planDetail/page (XHR) 200
[38484.871] POST http://127.0.0.1:8098/api/v3.0/system/zone/list (XHR) 200
[38484.872] POST http://127.0.0.1:8098/api/v3.0/system/subdistrict/list (XHR) 200
[38484.873] POST http://127.0.0.1:8098/api/v3.0/system/community/list (XHR) 200
[38484.874] POST http://127.0.0.1:8098/api/v3.0/prefund/regBuild/selectListByFundPlan (XHR) 200
[38484.875] GET http://127.0.0.1:8098/version.json?t=1796798126844 (Fetch) 200
[38484.876] GET http://127.0.0.1:8098/version.json?t=1796798156842 (Fetch) 200
[38484.877] GET http://127.0.0.1:8098/version.json?t=1796798186853 (Fetch) 200

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== filtered ===
{"success":true,"data":{"lifecycle":{"effectiveLaunch":{"browserLaunched":true,"engine":"chrome","launchHash":17559524970822619141},"launched":false,"relaunchedBrowser":false,"restartedBackground":false,"restoreStatus":"not_configured","reused":true,"saveStatus":"not_attempted"},"requests":[{"headers":{"Accept":"application/json, text/plain, */*","Authorization":"Bearer eyJhbGciOiJIUzUxMiJ9.eyJ1c2VyX2lkIjoxLCJ1c2VyX25hbWUiOiJ6c2Jhc2UiLCJ0b2tlbl90eXBlIjoidXNlciIsInRva2VuIjoiZDE4ZDhjZGMtN2E2OC00YTU3LWIyZjktNDcwNmQzM2JlN2JkIn0.gp9emUGHGBoUWW9Kxf93Vu4n73MZNNv29m6xCoxE50klI16wYwURVZLuxWiorzDNSZxDz-rTXpNZ72xplYmLkQ","Content-Type":"application/json;charset=UTF-8","Desensitize-Flag":"0","Referer":"http://127.0.0.1:8098/","User-Agent":"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) HeadlessChrome/158.0.0.0 Safari/537.36 Edg/158.0.0.0","sec-ch-ua":"\"Chromium\";v=\"158\", \"Not.A/Brand\";v=\"24\", \"Microsoft Edge\";v=\"158\"","sec-ch-ua-mobile":"?0","sec-ch-ua-platform":"\"Windows\""},"method":"POST","mimeType":"application/json","postData":"{\"pageNum\":1,\"pageSize\":10,\"bizState\":2,\"deliveryType\":\"1\",\"projectId\":\"990000000000000200\",\"regulatorProjectId\":\"2128384430206263298\",\"fundPlanId\":\"2130550332687302658\"}","requestId":"38484.874","resourceType":"XHR","responseHeaders":{"Access-Control-Allow-Credentials":"true","Access-Control-Allow-Origin":"http://127.0.0.1:8098","Access-Control-Expose-Headers":"Authorization, X-Sec-IV, X-Sec-Sign, X-Sec-Key-Id","Connection":"keep-alive","Content-Encoding":"gzip","Content-Type":"application/json","Date":"Wed, 09 Dec 2026 06:35:26 GMT","Server":"nginx/1.27.0","Transfer-Encoding":"chunked","Vary":"Accept-Encoding, Origin, Access-Control-Request-Method, Access-Control-Request-Headers","X-ZS-TraceId":"8f0d7437fa1842a4a5d257adcdabb43c","version":"1","x-proxy-url":"http://192.168.10.10:8080/v3.0/prefund/regBuild/selectListByFundPlan"},"status":200,"timestamp":1796798126471,"url":"http://127.0.0.1:8098/api/v3.0/prefund/regBuild/selectListByFundPlan"}]},"error":null}

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
"data":{"headers":{"Accept":"application/json
"lifecycle":{"effectiveLaunch":{"browserLaunched":true
"relaunchedBrowser":false
"postData":"{\"pageNum\":1
"responseBody":"{\"total\":\"0\"
\"rows\":[]
"responseHeaders":{"Access-Control-Allow-Credentials":"true"
"x-proxy-url":"http://192.168.10.10:8080/v3.0/prefund/regBuild/selectListByFundPlan"}
"url":"http://127.0.0.1:8098/api/v3.0/prefund/regBuild/selectListByFundPlan"}

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "Resposta vazia da API de edifícios",
  "goal": "Verificar resposta da API",
  "summary": "Em 2026-12-09, a requisição `POST /api/v3.0/prefund/regBuild/selectListByFundPlan` para o plano `2130550332687302658` retornou status 200 com corpo `{\"total\":\"0\",\"rows\":[]}`, confirmando que a lista de edifícios disponíveis estava vazia.",
  "ranges": "82-86,103-106,117-120",
  "source_extraction_id": "6f80eab0d1d4463ea6088a9e94c01adb",
  "version": 1,
  "memory_type": "events"
}
-->