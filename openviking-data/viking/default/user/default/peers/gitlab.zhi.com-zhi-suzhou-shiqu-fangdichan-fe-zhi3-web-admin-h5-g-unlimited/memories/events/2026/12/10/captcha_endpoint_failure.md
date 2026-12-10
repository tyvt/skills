# 摘要
On 2026-12-10, calls to http://58.210.252.230:9002/v3.0/security/auth/code and /v3.0/code returned HTTP 405 Not Allowed; localhost:8098 `/zhi2-test/v3.0/code` and `/api/v3.0/security/auth/getCode` also errored; POST /api/v3.0/code returned HTTP 200 with a base64 captcha image.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: http://58.210.252.230:9002/v3.0/security/auth/code -> fail Response status code does not indicate success: 405 (Not Allowed).
http://58.210.252.230:9002/v3.0/code -> fail Response status code does not indicate success: 405 (Not Allowed).
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: http://localhost:8098/zhi2-test/v3.0/code err
http://localhost:8098/api/v3.0/security/auth/getCode err
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 405
<html>
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: POST /api/v3.0/code -> 200 {"msg":"操作成功","code":200,"data":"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
[token-guard] 结果已截断；logRef=73a047486b4c49659cef5ef0d63de129，用 p0_log_read 窄读（2000字符/40行）。


<!-- MEMORY_FIELDS
{
  "event_name": "captcha_endpoint_failure",
  "goal": "Diagnose captcha endpoint failures",
  "summary": "On 2026-12-10, calls to http://58.210.252.230:9002/v3.0/security/auth/code and /v3.0/code returned HTTP 405 Not Allowed; localhost:8098 `/zhi2-test/v3.0/code` and `/api/v3.0/security/auth/getCode` also errored; POST /api/v3.0/code returned HTTP 200 with a base64 captcha image.",
  "ranges": "0-1,95,160,162",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "events"
}
-->