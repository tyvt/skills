# Summary
On 2026-12-08, a direct browser signature probe showed that signing the array body's flattened key `0=2130202032359874561` changed `/property/msg/read` from 500 signature failure to 404 Not Found, while signing `msgIds=2130202032359874561` still returned 500; the sign fix worked but a backend/routing issue remained. The working `g_push.py` and `sign_query.py` scripts used sorted query strings with HMAC-SHA256 and sign/nonce/timestamp headers.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 用户选择先修复。动手改代码前，我先用浏览器直接发一个按「数组参与加签」算法构造的请求，验证修复方案确实能让网关验签通过——避免改错后白跑一次昂贵重建。
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Updated todo list: 5 pending, 1 in progress, 0 completed.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\"status\":404,\"query\":\"0=2130202032359874561&nonce=1796716107&timestamp=1796716107\",\"body\":\"{\\\"timestamp\\\":\\\"2026-12-08T15:48:28.883+08:00\\\",\\\"status\\\":404,\\\"error\\\":\\\"Not Found\\\",\\\"path\\\":\\\"/v2.0/property/msg/read\\\"}\"}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The verification fetch returned 404 (backend routing), not the earlier 500. Let me check whether the endpoint state changed and retry with a fresh request captured from the page itself.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\"signed\":{\"path\":\"/api/v2.0/property/msg/read\",\"status\":404,\"dbg\":\"0=2130202032359874561&nonce=1796716119&timestamp=1796716119\",\"body\":\"{\\\"timestamp\\\":\\\"2026-12-08T15:48:40.652+08:00\\\",\\\"status\\\":404,\\\"error\\\":\\\"Not Found\\\",\\\"path\\\":\\\"/v2.0/property/msg/read\\\"}\"},\"objSigned\":{\"path\":\"/api/v2.0/property/msg/read\",\"status\":500,\"dbg\":\"msgIds=2130202032359874561&nonce=1796716119&timestamp=1796716119\",\"body\":\"{\\\"code\\\":500,\\\"msg\\\":\\\"签名校验失败\\\"}\"}}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Key finding: with a correct sign over the array's flattened key `0=...`, the 500 became a **404** — meaning the sign fix works, but there's a separate backend/routing issue. Let me determine the authoritative gateway sign behavior from the working push script and probe the backend `/read` endpoint directly.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== g_push.py sign logic ===
1:import sys,os,time,hmac,hashlib,base64,urllib.parse,urllib.request,json
8:def sign(params):
10:    q='&'.join(f'{k}={jv(clean[k])}' for k in sorted(clean))
11:    return base64.b64encode(hmac.new(KEY,q.encode(),hashlib.sha256).digest()).decode()
18:    signed['timestamp']=ts; signed['nonce']=ts
19:    headers={'sign':sign(signed),'nonce':ts,'timestamp':ts,'Authorization':TOKEN}

=== sign_query.py ===
1:import sys, os, time, hmac, hashlib, base64, urllib.parse, urllib.request
6:def sign(params):
7:    q = '&'.join(f'{k}={params[k]}' for k in sorted(params))
8:    return base64.b64encode(hmac.new(KEY, q.encode(), hashlib.sha256).digest()).decode()
13:    allp['timestamp'] = ts
14:    allp['nonce'] = ts
21:    req.add_header('nonce', ts)
22:    req.add_header('timestamp', ts)

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "read_sign_probe",
  "goal": "probe gateway signing",
  "summary": "On 2026-12-08, a direct browser signature probe showed that signing the array body's flattened key `0=2130202032359874561` changed `/property/msg/read` from 500 signature failure to 404 Not Found, while signing `msgIds=2130202032359874561` still returned 500; the sign fix worked but a backend/routing issue remained. The working `g_push.py` and `sign_query.py` scripts used sorted query strings with HMAC-SHA256 and sign/nonce/timestamp headers.",
  "ranges": "67-80",
  "source_extraction_id": "2b7b9a84d1904e588175b3cf73b8e3bb",
  "version": 1,
  "memory_type": "events"
}
-->