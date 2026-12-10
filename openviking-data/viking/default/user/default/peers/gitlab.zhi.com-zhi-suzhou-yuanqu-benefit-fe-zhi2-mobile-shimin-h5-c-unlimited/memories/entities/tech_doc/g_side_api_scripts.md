# G-Side API Scripts（记录）
The G-side admin API scripts in TEMP sign requests with HMAC-SHA256 and read a Bearer token from a file.

## Query Script
- `C:\Users\Administrator\AppData\Local\Temp\g_query.py` (68 lines) targets the G-side admin web base `http://unlimited.g.h5.admin.web.v2.benefit.yuanqu.suzhou.dev.zhi.com`.
- Usage: `python g_query.py METHOD PATH [k=v ...]`; GET passes k=v as query parameters, POST builds a JSON body and parses values starting with `[` or `{` as JSON.

## Announcement Script
- `C:\Users\Administrator\AppData\Local\Temp\push_announcement.py` (73 lines) targets `http://localhost:8201`.
- Actions: `add` (POST `/api/v2.0/system/msg`), `publish` (POST `/api/v2.0/system/msg/publish/{msg_id}`), `page` (GET `/api/v2.0/property/msg/page`, pageNum 1, pageSize 5, msgType 1).
- `add` defaults: project_id 64162, stage Y; deep link `/pages_sinking_fund/apply-list?projectId={id}&stage={stage}`; msgType 1, displayLocation 1, useRange 0, rangeType 0, sourceType maintenance, effective window 7 days.
- Test title "东湖大郡花园一期维修资金预算公示(测试深链)" with publish unit 东湖大郡花园一期; content describes 东湖大郡花园一期维修资金预算公示.

## Signing and Auth
- Signature key bytes `WEXL6R2P7S3Q9T4V8Y1U5Z0OAICBHDGE`; signature = base64(HMAC-SHA256(key, '&'.join(sorted non-empty `k=v`))) with booleans rendered `true`/`false`.
- Request headers `sign`, `nonce`, `timestamp` (10-digit epoch seconds) plus `Authorization` token read from `%TEMP%/token.txt`; nonce equals timestamp and empty values are dropped before signing.

## Login Files in TEMP
- Login-related files noted: `ab-hop16-login.mjs`, `applogin.js`, `dologin.js`, `clicklogin.js`, `decode_captcha.py`, `crop_captcha.py`, plus CAPTCHA images such as `cap-login.png` and `captcha-*.png/jpg/gif`.
- A Bearer JWT token already exists at `%TEMP%/token.txt` (user_id 1577); the current investigation concerns the G-side login password encryption algorithm.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "tech_doc",
  "name": "g_side_api_scripts",
  "source_extraction_id": "13a4eb1fbd8147a7a7f0bf23ca72acc7",
  "version": 1,
  "memory_type": "entities"
}
-->