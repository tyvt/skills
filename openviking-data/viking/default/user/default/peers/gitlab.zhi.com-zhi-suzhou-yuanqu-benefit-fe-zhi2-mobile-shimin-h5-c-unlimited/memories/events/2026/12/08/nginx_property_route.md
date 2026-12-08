# Summary
On 2026-12-08, a temporary nginx location was inserted at D:/nginx/conf/env-sites/园区V2H5-local.conf:25-30 marked TEMP-LOCAL-PROPERTY, rewriting /api/v2.0/property/ to proxy_pass http://127.0.0.1:9604; nginx -t and nginx -s reload succeeded, and this route must be removed and reloaded during cleanup.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...必须开启 discovery 但 `register=false`，否则 Feign 找不到 `common-framework`（/page 报 503）。
18 | 6. **本地路由已加（临时，必须还原）**：`D:/nginx/conf/env-sites/园区V2H5-local.conf:25-30` 插入 `location ^~ /api/v2.0/property/ { rewrite ^/api/(.*)$ /$1 break; proxy_pass http://127.0.0.1:9604;...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...23 | 3. **[P0] 前端验证门**：重出**有效**截图（当前 4 张均为「服务器异常」无效图，见第 7 节）→ magpie 自检 → 同正文 present + 内嵌 `<C:/Users/Administrator/AppData/Local/Temp/....

<!-- MEMORY_FIELDS
{
  "event_name": "nginx_property_route",
  "goal": "record temporary nginx route",
  "summary": "On 2026-12-08, a temporary nginx location was inserted at D:/nginx/conf/env-sites/园区V2H5-local.conf:25-30 marked TEMP-LOCAL-PROPERTY, rewriting /api/v2.0/property/ to proxy_pass http://127.0.0.1:9604; nginx -t and nginx -s reload succeeded, and this route must be removed and reloaded during cleanup.",
  "ranges": "16-17,53",
  "source_extraction_id": "e5615bf70e654ae184accc5aa0c3b504",
  "version": 1,
  "memory_type": "events"
}
-->