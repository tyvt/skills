# Summary
On 2026-12-08, frontend src/api/index.js:60 was changed to include POST array bodies in signing (getType(data)=='object' || 'array'); node --check passed, and a real browser POST to http://localhost:8201/api/v2.0/property/msg/read changed from 500 to 404, confirming the gateway signature check passed.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...11 |
12 | ## 已完成
13 | 1. **数组 body 加签修复**：`src/api/index.js:60` 把 POST `array` body 纳入加签（`getType(data)=='object' || 'array'`），签名 params 为数字键 `0=<msgId>`，与网关口径一致。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...dist 已更新。
16 | 4. **签名修复生效实证**：修第 1 项后、未修第 2 项时，浏览器真实请求 `POST http://localhost:8201/api/v2.0/property/msg/read`（XHR）从 **500 变为 404**（签名通过网关、到达后端）；请求 postData `{"0":"...","9":"..."}`，后端当时无 /read 报 404。
17 | 5. **本地 property 服务已构建并启动**：`mvn -pl zhi2-property-server -am clean package -DskipTests -q` 成功（必须 clean，否则 target 残留 `PubLedgerMapper....
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...直接本地 /read 在修复前为 1104，修复后未测。
46 | - 已读未读 UI：**失败/未验证** —— 页面显示「服务器异常」，`.unread-dot=0` 因列表未加载（截图 `zt1497-final-before-20261208-160220.png` 等 4 张均无效，勿作证据）。...

<!-- MEMORY_FIELDS
{
  "event_name": "array_signing_fix",
  "goal": "record signing fix",
  "summary": "On 2026-12-08, frontend src/api/index.js:60 was changed to include POST array bodies in signing (getType(data)=='object' || 'array'); node --check passed, and a real browser POST to http://localhost:8201/api/v2.0/property/msg/read changed from 500 to 404, confirming the gateway signature check passed.",
  "ranges": "6,10-11,31",
  "source_extraction_id": "e5615bf70e654ae184accc5aa0c3b504",
  "version": 1,
  "memory_type": "events"
}
-->