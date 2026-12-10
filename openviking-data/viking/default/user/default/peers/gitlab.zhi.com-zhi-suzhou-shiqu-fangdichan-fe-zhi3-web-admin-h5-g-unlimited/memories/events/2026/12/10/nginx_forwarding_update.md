# 摘要
On 2026-12-10, the nginx site config D:\nginx\conf\sites-available\苏州市房地产监测V3 was updated so /api/v3.0 is forwarded to port 9002 unchanged, without rewriting it to /v3.0.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 修正 nginx：`/api/v3.0` 应原样转发到 9002，不做 `/v3.0` 改写。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: The file D:\nginx\conf\sites-available\苏州市房地产监测V3 has been updated successfully.


<!-- MEMORY_FIELDS
{
  "event_name": "nginx_forwarding_update",
  "goal": "Fix API forwarding",
  "summary": "On 2026-12-10, the nginx site config D:\\nginx\\conf\\sites-available\\苏州市房地产监测V3 was updated so /api/v3.0 is forwarded to port 9002 unchanged, without rewriting it to /v3.0.",
  "ranges": "163-164",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "events"
}
-->