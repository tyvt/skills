# Summary
On 2026-12-08, announcementRead posted a message-ID array to /property/msg/read; src/api/index.js signed only object/string bodies, so the array serialized as {"0":"..."} but was signed with empty params, and the gateway returned 500 with the error 签名校验失败 (signature verification failed). Signed probes with the flattened "0=..." key changed the 500 to 404, while object-style msgIds=... signing still returned 500.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...- On 2026-12-08, announcementRead posted an array body to `/property/msg/read`; `src/api/index.js:40-90` signed only object/string bodies, so the array was serialized as `{"0":"..."}` but signed with empty params and the gateway returned 500 `签名校验失败`. Direct probes signed with the flattened `0=...` key changed the 500 to 404, while object-style `msgIds=...` signing still returned 500.

## Debug Account and Data (2026-12-08)...

<!-- MEMORY_FIELDS
{
  "event_name": "read_signature_failure",
  "goal": "Diagnose gateway signature failure",
  "summary": "On 2026-12-08, announcementRead posted a message-ID array to /property/msg/read; src/api/index.js signed only object/string bodies, so the array serialized as {\"0\":\"...\"} but was signed with empty params, and the gateway returned 500 with the error 签名校验失败 (signature verification failed). Signed probes with the flattened \"0=...\" key changed the 500 to 404, while object-style msgIds=... signing still returned 500.",
  "ranges": "19-21",
  "source_extraction_id": "39bb749284a34a9ba7279d0e5ac95412",
  "version": 1,
  "memory_type": "events"
}
-->