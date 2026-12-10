# Descoberta de instância obsoleta（记录）
Em 2026-12-08, o x-proxy-url do HAR apontou para http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156 e o Nacos listou duas instâncias saudáveis de zhi2-autonomy: 192.168.1.129:9606 e 172.10.12.20:9606; a instância remota antiga explicava os 404 do gateway, e tentativas repetidas retornaram {"code":500,"msg":"内部服务器错误"}.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
{"success":true,"data":{"headers":{"Authorization":"Bearer eyJhbGciOiJIUzUxMiJ9.eyJ1c2VyX2lkIjoxNTc3LCJ1c2VyX25hbWUiOiIxMzQ1MTk3MDM1MSIsInRva2VuX3R5cGUiOiJ1c2VyIiwidG9rZW4iOiJlZGI3MDA3ZS01YWUwLTQzZWUtOTg4Yy0zYmFhZGFmOGMwYTAifQ.72LWAOLvtrSi0LY9HVEg6t7yab3mOuZRdVYyXypJAMkA2I6-jRoTKiDoYS9WrNME227frDN08D8O_4u-q4n7tg","Referer":"http://localhost:8201/","User-Agent":"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) HeadlessChrome/158.0.0.0 Safari/537.36 Edg/158.0.0.0","nonce":"1796709273","sec-ch-ua":"\"Chromium\";v=\"158\", \"Not.A/Brand\";v=\"24\", \"Microsoft Edge\";v=\"158\"","sec-ch-ua-mobile":"?0","sec-ch-ua-platform":"\"Windows\"","sign":"1KsO+8rGEuFOkwH1m1SJqTEDASjk3DjlFJYiUMJ699M=","timestamp":"1796709273"},"lifecycle":{"effectiveLaunch":{"browserLaunched":true,"engine":"chrome","launchHash":17559524970822619141},"launched":false,"relaunchedBrowser":false,"restartedBackground":false,"restoreStatus":"not_configured","reused":true,"saveStatus":"not_attempted"},"method":"GET","mimeType":"application/json","requestId":"10388.370","resourceType":"XHR","responseHeaders":{"Connection":"keep-alive","Content-Encoding":"gzip","Content-Type":"application/json","Date":"Tue, 08 Dec 2026 05:54:33 GMT","Server":"nginx/1.27.0","Transfer-Encoding":"chunked","Vary":"Accept-Encoding, Origin, Access-Control-Request-Method, Access-Control-Request-Headers","X-ZS-TraceId":"2ba5ed61d3414e089d744601dcde3f2e","version":"1","x-proxy-url":"http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156"},"status":404,"timestamp":1796709273705,"url":"http://localhost:8201/api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156"},"error":null}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Critical clue: `x-proxy-url: http://172.10.12.20:8080/...` — the gateway routed to a **remote stale autonomy instance**, not local 9606. Let me check Nacos for all autonomy instances in the namespace.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== autonomy instances ===
count= 2
192.168.1.129 9606 healthy=True enabled=True weight=1.0
172.10.12.20 9606 healthy=True enabled=True weight=1.0

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Confirmed: two healthy autonomy instances — local `192.168.1.129:9606` and stale remote `172.10.12.20:9606`. Gateway round-robins; the stale one has no new endpoint → 404. Handoff §未完成#3 says the user is responsible for taking other-env instances offline. This is an external dependency I can't resolve by code.

Let me check whether the user has already done it — re-run the gateway call a few times to see the ratio.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
try1: {"code":500,"msg":"内部服务器错误"}
try2: {"code":500,"msg":"内部服务器错误"}
try3: {"code":500,"msg":"内部服务器错误"}
try4: {"code":500,"msg":"内部服务器错误"}
try5: {"code":500,"msg":"内部服务器错误"}
try6: {"code":500,"msg":"内部服务器错误"}

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "Descoberta de instância obsoleta",
  "goal": "Identificar rota obsoleta",
  "summary": "Em 2026-12-08, o x-proxy-url do HAR apontou para http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=156 e o Nacos listou duas instâncias saudáveis de zhi2-autonomy: 192.168.1.129:9606 e 172.10.12.20:9606; a instância remota antiga explicava os 404 do gateway, e tentativas repetidas retornaram {\"code\":500,\"msg\":\"内部服务器错误\"}.",
  "ranges": "24-33",
  "source_extraction_id": "b1e208621baf45149e284589d8013ae4",
  "version": 1,
  "memory_type": "events"
}
-->