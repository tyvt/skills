# Summary
On 2026-12-08, the mark-read signature failure was diagnosed as a frontend sign mismatch: the delivered interceptor signed only object or string bodies, announcementRead's array msgIds body fell through as params={}, and the gateway signed body key 0.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...D:\repository\园区V2H5\src\api\property.js:266 | export function announcementRead(msgIds) {
D:\repository\园区V2H5\src\api\property.js:267 |   return api.post('/property/msg/read', msgIds)
D:\repository\园区V2H5\src\api\property.js:268 | }...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[33364.87] GET http://localhost:8201/api/v2.0/system/dictData/listByType/msg_display_location (XHR) 200
[33364.89] GET http://localhost:8201/api/v2.0/property/msg/page?pageNum=1&pageSize=5&msgType=1 (Fetch) 401
[33364.134] GET http://localhost:8201/api/v2.0/property/msg/page?pageNum=1&pageSize=10&msgType=1 (XHR) 401
[33364.142] GET http://localhost:8201/assets/msg.0308ad45.js (Script) 200
[33364.150] GET http://localhost:8201/api/v2.0/property/msg/page?pageNum=1&pageSize=10&msgType=1 (Fetch) 500
[33364.173] GET http://localhost:8201/assets/msg.0308ad45.js (Script) 200
[33364.210] GET http://localhost:8201/assets/msg.0308ad45.js (Script) 200
[33364.245] GET http://localhost:8201/api/v2.0/property/msg/page?pageNum=1&pageSize=10&msgType=1 (XHR) 200
[33364.248] POST http://localhost:8201/api/v2.0/property/msg/read (XHR) 500
[33364.258] GET http://localhost:8201/api/v2.0/property/msg/page?pageNum=2&pageSize=10&msgType=1 (XHR) 200
[33364.260] POST http://localhost:8201/api/v2.0/property/msg/read (XHR) 500

[exit code: 0]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...{"success":true,"data":{"headers":{"Authorization":"Bearer eyJhbGciOiJIUzUxMiJ9.eyJ1c2VyX2lkIjoxNTc3LCJ1c2VyX25hbWUiOiIxMzQ1MTk3MDM1MSIsInRva2VuX3R5cGUiOiJ1c2VyIiwidG9rZW4iOiJlZGI3MDA3ZS01YWUwLTQzZWUtOTg4Yy0zYmFhZGFmOGMwYTAifQ.72LWAOLvtrSi0LY9HVEg6t7yab3mOuZRdVYyXypJAMkA2I6-jRoTKiDoYS9WrNME227frDN08D8O_4u-q4n7tg","Content-Type":"application/json","Referer":"http://localhost:8201/","User-Agent":"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) HeadlessChrome/158.0.0.0 Safari/537.36 Edg/158.0.0.0","nonce":"1796715662","sec-ch-ua":"\"Chromium\";v=\"158\", \"Not.A/Brand\";v=\"24\", \"Microsoft Edge\";v=\"158\"","sec-ch-ua-mobile":"?0","sec-ch-ua-platform":"\"Windows\"","sign":"UIWC5EG5KGdT2OqxY4MjU6pzs/0JLYYrrAX3u2z9TgQ=","timestamp":"1796715662"},"lifecycle":{"effectiveLaunch":{"browserLaunched":true,"engine":"chrome","launchHash":17559524970822619141},"launched":false,"relaunchedBrowser":false,"restartedBackground":false,"restoreStatus":"not_configured","reused":true,"saveStatus":"not_attempted"},"method":"POST","mimeType":"application/json","postData":"{\"0\":\"2130202032359874561\"}","requestId":"33364.248","resourceType":"XHR","responseBody":"{\"code\":500,\"msg\":\"签名校验失败\"}","responseHeaders":{"Connection":"keep-alive","Content-Length":"39","Content-Type":"application/json","Date":"Tue, 08 Dec 2026 07:41:02 GMT","Server":"nginx/1.27.0","version":"1","x-proxy-url":"http://172.10.12.20:8080/v2.0/property/msg/read"},"status":500,"timestamp":1796715662075,"url":"http://localhost:8201/api/v2.0/property/msg/read"},"error":null}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The mark-read fails with **500 `签名校验失败`** (signature verification failed). The POST body is `{"0":"2130202032359874561"}` (array serialized with numeric keys), and nonce==timestamp. Let me check the sign generation to understand the mismatch.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\园区V2H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\园区V2H5\src\utils\sign.js (Lines 1-102 of 102) ===
[Notice: revision=847084d010130a5adab5ae3aaf53c0f9526ea96d1e86022a4c591642aa948e00; bytes=2698.]
1 | import CryptoJS from 'crypto-js'
2 |
3 | export function getType(params) {
4 |   return Object.prototype.toString.call(params).slice(8, -1).toLocaleLowerCase()
5 | }
6 |
7 | export function jsLikeJavaParamString(params) {
8 |   const tempParams = { ...params }
9 |   let keys = Object.keys(tempParams)
10 |   for (const key of keys) {
11 |     const value = tempParams[key]
12 |     delete tempParams[key]
13 |     try {
14 |       tempParams[String(decodeURIComponent(key))] = value
15 |     } catch (e) {
16 |       tempParams[String(key)] = value
17 |     }
18 |   }
19 |   keys = keys.map(e => {
20 |     try {
21 |       return String(decodeURIComponent(e))
22 |     } catch (err) {
23 |       return String(e)
24 |     }
25 |   }).sort()
26 |   const parts = []
27 |
28 |   for (const key of keys) {
29 |     const value = tempParams[key]
30 |     parts.push(`${key}=${toJavaStyle(value)}`)
31 |   }
32 |
33 |   return parts.join("&")
34 |
35 |   // 递归模拟 Java 的 toString()
36 |   function toJavaStyle(val) {
37 |     if(val === null) {
38 |       return "null"
39 |     }
40 |     if (val === undefined) {
41 |       return ""
42 |     }
43 |
44 |     if (Array.isArray(val)) {
45 |       // 判断是否是数组对象
46 |       const elements = val.map((item) => {
47 |         if (typeof item === "object" && item !== null) {
48 |           return `{${Object.entries(item)
49 |             .map(([k, v]) => `${k}=${toJavaStyle(v)}`)
50 |             .join(", ")}}`
51 |         } else {
52 |           return toJavaStyle(item)
53 |         }
54 |       })
55 |       return `[${elements.join(", ")}]`
56 |     }
57 |
58 |     if (typeof val === "object") {
59 |       return `{${Object.entries(val)
60 |         .map(([k, v]) => `${k}=${toJavaStyle(v)}`)
61 |         .join(", ")}}`
62 |     }
63 |
64 |     try {
65 |       return String(decodeURIComponent(val))
66 |     } catch (e) {
67 |       return String(val)
68 |     }
69 |   }
70 | }
71 | export function getSign(params, key) {
72 |   const query = jsLikeJavaParamString(JSON.parse(JSON.stringify(params)))
73 |   const signature = CryptoJS.HmacSHA256(query, key).toString(CryptoJS.enc.Base64)
74 |   return signature
75 | }
76 | export function getHeader(params) {
77 |   const dateStr = String(Date.now())
78 |   const sign = getSign({ ...params, timestamp: dateStr.slice(0, 10), nonce: dateStr.slice(0, 10) }, 'WEXL6R2P7S3Q9T4V8Y1U5Z0OAICBHDGE')
79 |   return {
80 |     timestamp: dateStr.slice(0, 10),
81 |     nonce: dateStr.slice(0, 10),
82 |     sign: sign,
83 |   }
84 | }
85 | export function parseQueryString(queryString) {
86 |   if (!queryString) return
87 |   let obj = {}
88 |   let pairs = queryString.split('&')
89 |   for (let pair of pairs) {
90 |     let [key, value] = pair.split('=')
91 |     if (obj.hasOwnProperty(key)) {
92 |       if (getType(obj[key]) == 'string') {
93 |         obj[key] = [obj[key], value]
94 |       } else {
95 |         obj[key] = [...obj[key], value]
96 |       }
97 |     } else {
98 |       obj[key] = value
99 |     }
100 |   }
101 |   return obj
102 | }
[Notice: 102 items displayed; complete=true; TruncatedBy: none; nextOffset=103; omitted=0; matched=102; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: The mark-read signature fails because the POST body is an **array** (`["2130202032359874561"]` → `{"0":"..."}`), but the interceptor only signs `object` or `string` bodies — arrays fall through with `params={}`, so sign excludes the body key. Let me check the backend controller's expected param shape to determine the correct fix.

<!-- MEMORY_FIELDS
{
  "event_name": "array_sign_bug",
  "goal": "diagnose array body signing",
  "summary": "On 2026-12-08, the mark-read signature failure was diagnosed as a frontend sign mismatch: the delivered interceptor signed only object or string bodies, announcementRead's array msgIds body fell through as params={}, and the gateway signed body key 0.",
  "ranges": "6-7,46-53,72-75,76-105",
  "source_extraction_id": "5f860855ed414a7ca161d0e0bca2c002",
  "version": 1,
  "memory_type": "events"
}
-->