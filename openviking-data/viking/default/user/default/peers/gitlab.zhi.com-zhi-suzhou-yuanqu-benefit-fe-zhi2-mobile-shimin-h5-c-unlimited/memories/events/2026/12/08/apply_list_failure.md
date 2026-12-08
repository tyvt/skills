# Summary
On 2026-12-08, the Y-stage maintenance apply-list page at http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=64162&stage=Y showed a network retry error, and HAR capture showed GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162 returned HTTP 400 with body code 500 system exception and x-proxy-url http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...✓ Request log cleared
"http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=64162&stage=Y"
=== URL ===
http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=64162&stage=Y
=== listProjectApply ===
No requests captured
=== ALL XHR/FETCH ===
No requests captured

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: URL is correct now but no XHR captured yet. The API may fire on a tab click or need more load time. Let me check the page content.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== SNAPSHOT ===
- generic [ref=e16] clickable [cursor:pointer]
=== REQ COUNT ===
No requests captured

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The page seems to render almost nothing and no requests captured — network monitoring may only start after `har start`, or the SPA loaded from cache. Let me take a screenshot to see actual state and try HAR recording.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ Screenshot saved to C:/Users/Administrator/AppData/Local/Temp/zt1497-diag-y-20261208-171000.png
=== BODY TEXT ===
"维修申请\n网络异常，请点击重试"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The page shows "网络异常，请点击重试" (the 401 symptom). Let me start HAR recording, then reload to capture the actual API calls and their status/x-proxy-url.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ HAR recording started
undefined
=== REQUESTS ===
[33364.883] GET http://localhost:8201/api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162 (XHR)

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ HAR saved to C:/Users/Administrator/AppData/Local/Temp/zt1497-har-20261208-1710.har (21 requests)
METHOD GET
URL http://localhost:8201/api/v2.0/autonomy/publicity/owner/listProjectApply
STATUS 0
---REQ HEADERS (names only)--- ['Authorization', 'Referer', 'User-Agent', 'nonce', 'sec-ch-ua', 'sec-ch-ua-mobile', 'sec-ch-ua-platform', 'sign', 'timestamp']

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: HAR shows status 0 (no response captured with `--content none`). Let me re-record with full content and inspect response + error fields.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
✓ HAR recording started
undefined
✓ HAR saved to C:/Users/Administrator/AppData/Local/Temp/zt1497-har2-20261208-1711.har (22 requests)
STATUS 400 Bad Request
RESP_KEYS ['bodySize', 'content', 'cookies', 'headers', 'headersSize', 'httpVersion', 'redirectURL', 'status', 'statusText']
BODY {"code":500,"msg":"�������쳣","data":null}
RESP_HEADERS {'content-type': 'application/json', 'server': 'nginx/1.27.0', 'x-proxy-url': 'http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162'}
ERROR None None
TIMINGS 74.8750001027584

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Now I have the root cause evidence: `listProjectApply` returns **HTTP 400 / body `{"code":500,"msg":"系统异常"}`** with `x-proxy-url: http://172.10.12.20:8080/...` (the old instance gateway). Let me verify the Nacos autonomy instances to confirm the routing hypothesis.

<!-- MEMORY_FIELDS
{
  "event_name": "apply_list_failure",
  "goal": "Diagnose apply-list failure",
  "summary": "On 2026-12-08, the Y-stage maintenance apply-list page at http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=64162&stage=Y showed a network retry error, and HAR capture showed GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162 returned HTTP 400 with body code 500 system exception and x-proxy-url http://172.10.12.20:8080/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162.",
  "ranges": "55-63,72-79",
  "source_extraction_id": "906e62b21fef4a70a47199ac7e57bd79",
  "version": 1,
  "memory_type": "events"
}
-->