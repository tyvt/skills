# Summary
On 2026-12-09 06:35:26 GMT, a POST request to http://127.0.0.1:8098/api/v3.0/prefund/regBuild/selectListByFundPlan was captured with HTTP status 200 and request body {"pageNum":1,"pageSize":10,"bizState":2,"deliveryType":"1","projectId":"990000000000000200","regulatorProjectId":"2128384430206263298","fundPlanId":"2130550332687302658"}. The response was application/json, and X-ZS-TraceId was 8f0d7437fa1842a4a5d257adcdabb43c.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: ...{"success":true,"data":{"lifecycle":{"effectiveLaunch":{"browserLaunched":true,"engine":"chrome","launchHash":17559524970822619141},"launched":false,"relaunchedBrowser":false,"restartedBackground":false,"restoreStatus":"not_configured","reused":true,"saveStatus":"not_attempted"},"requests":[{"headers":{"Accept":"application/json, text/plain, */*","Authorization":"Bearer eyJhbGciOiJIUzUxMiJ9.eyJ1c2VyX2lkIjoxLCJ1c2VyX25hbWUiOiJ6c2Jhc2UiLCJ0b2tlbl90eXBlIjoidXNlciIsInRva2VuIjoiZDE4ZDhjZGMtN2E2OC00YTU3LWIyZjktNDcwNmQzM2JlN2JkIn0.gp9emUGHGBoUWW9Kxf93Vu4n73MZNNv29m6xCoxE50klI16wYwURVZLuxWiorzDNSZxDz-rTXpNZ72xplYmLkQ","Content-Type":"application/json;charset=UTF-8","Desensitize-Flag":"0","Referer":"http://127.0.0.1:8098/","User-Agent":"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) HeadlessChrome/158.0.0.0 Safari/537.36 Edg/158.0.0.0","sec-ch-ua":"\"Chromium\";v=\"158\", \"Not.A/Brand\";v=\"24\", \"Microsoft Edge\";v=\"158\"","sec-ch-ua-mobile":"?0","sec-ch-ua-platform":"\"Windows\""},"method":"POST","mimeType":"application/json","postData":"{\"pageNum\":1,\"pageSize\":10,\"bizState\":2,\"deliveryType\":\"1\",\"projectId\":\"990000000000000200\",\"regulatorProjectId\":\"2128384430206263298\",\"fundPlanId\":\"2130550332687302658\"}","requestId":"38484.874","resourceType":"XHR","responseHeaders":{"Access-Control-Allow-Credentials":"true","Access-Control-Allow-Origin":"http://127.0.0.1:8098","Access-Control-Expose-Headers":"Authorization, X-Sec-IV, X-Sec-Sign, X-Sec-Key-Id","Connection":"keep-alive","Content-Encoding":"gzip","Content-Type":"application/json","Date":"Wed, 09 Dec 2026 06:35:26 GMT","Server":"nginx/1.27.0","Transfer-Encoding":"chunked","Vary":"Accept-Encoding, Origin, Access-Control-Request-Method, Access-Control-Request-Headers","X-ZS-TraceId":"8f0d7437fa1842a4a5d257adcdabb43c","version":"1","x-proxy-url":"http://192.168.10.10:8080/v3.0/prefund/regBuild/selectListByFundPlan"},"status":200,"timestamp":1796798126471,"url":"http://127.0.0.1:8098/api/v3.0/prefund/regBuild/selectListByFundPlan"}]},"error":null}

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "regbuild_request_captured",
  "goal": "capture request result",
  "summary": "On 2026-12-09 06:35:26 GMT, a POST request to http://127.0.0.1:8098/api/v3.0/prefund/regBuild/selectListByFundPlan was captured with HTTP status 200 and request body {\"pageNum\":1,\"pageSize\":10,\"bizState\":2,\"deliveryType\":\"1\",\"projectId\":\"990000000000000200\",\"regulatorProjectId\":\"2128384430206263298\",\"fundPlanId\":\"2130550332687302658\"}. The response was application/json, and X-ZS-TraceId was 8f0d7437fa1842a4a5d257adcdabb43c.",
  "ranges": "4-7",
  "source_extraction_id": "ed27fade1f0548089b99a615e92bcf1e",
  "version": 1,
  "memory_type": "events"
}
-->