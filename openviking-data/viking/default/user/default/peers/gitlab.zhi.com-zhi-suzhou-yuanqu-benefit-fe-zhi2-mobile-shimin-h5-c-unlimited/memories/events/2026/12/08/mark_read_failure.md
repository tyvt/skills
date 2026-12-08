# Summary
On 2026-12-08, the 园区V2H5 announcement mark-read request POST http://localhost:8201/api/v2.0/property/msg/read returned HTTP 500 with {"code":500,"msg":"签名校验失败"}; its body was {"0":"2130202032359874561"}, nonce and timestamp were both 1796715662, and the proxy target was http://172.10.12.20:8080/v2.0/property/msg/read. Later analysis attributed the failure to `announcementRead` sending an array body while `src/api/index.js:40-90` signed only object/string bodies, so the array was signed with empty params.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...File "<string>", line 1, in <module>
  File "C:\Program Files\Python310\lib\json\__init__.py", line 293, in load
    return loads(fp.read(),
  File "C:\Program Files\Python310\lib\json\__init__.py", line 346, in loads
    return _default_decoder.decode(s)
  File "C:\Program Files\Python310\lib\json\decoder.py", line 337, in decode
    obj, end = self.raw_decode(s, idx=_w(s, 0).end())
  File "C:\Program Files\Python310\lib\json\decoder.py", line 353, in raw_decode
    obj, end = self.scan_once(s, idx)
json.decoder.JSONDecodeError: Expecting property name enclosed in double quotes: line 1 column 1149 (char 1148)

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The `listProjectApply` returns empty `data:[]` (200) then a 400 on duplicate — confirming the documented real-project limitation. The deep-link routing itself works. Let me retake a cleaner deep-link screenshot (avoiding the duplicate-call "网络异常" state).
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=64162&stage=Y
url: "http://localhost:8201/#/pages_sinking_fund/apply-list?projectId=64162&stage=Y"...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
"{\"signed\":{\"path\":\"/api/v2.0/property/msg/read\",\"status\":404,\"dbg\":\"0=2130202032359874561&nonce=1796716119&timestamp=1796716119\",\"body\":\"{\\\"timestamp\\\":\\\"2026-12-08T15:48:40.652+08:00\\\",\\\"status\\\":404,\\\"error\\\":\\\"Not Found\\\",\\\"path\\\":\\\"/v2.0/property/msg/read\\\"}\"},\"objSigned\":{\"path\":\"/api/v2.0/property/msg/read\",\"status\":500,\"dbg\":\"msgIds=2130202032359874561&nonce=1796716119&timestamp=1796716119\",\"body\":\"{\\\"code\\\":500,\\\"msg\\\":\\\"签名校验失败\\\"}\"}}"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Key finding: with a correct sign over the array's flattened key `0=...`, the 500 became a **404** — meaning the sign fix works, but there's a separate backend/routing issue. Let me determine the authoritative gateway sign behavior from the working push script and probe the backend `/read` endpoint directly.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== g_push.py sign logic ===...

<!-- MEMORY_FIELDS
{
  "event_name": "mark_read_failure",
  "goal": "record mark-read failure",
  "summary": "On 2026-12-08, the 园区V2H5 announcement mark-read request POST http://localhost:8201/api/v2.0/property/msg/read returned HTTP 500 with {\"code\":500,\"msg\":\"签名校验失败\"}; its body was {\"0\":\"2130202032359874561\"}, nonce and timestamp were both 1796715662, and the proxy target was http://172.10.12.20:8080/v2.0/property/msg/read. Later analysis attributed the failure to `announcementRead` sending an array body while `src/api/index.js:40-90` signed only object/string bodies, so the array was signed with empty params.",
  "ranges": "46-53,72-74",
  "source_extraction_id": "2b7b9a84d1904e588175b3cf73b8e3bb",
  "version": 2,
  "memory_type": "events"
}
-->