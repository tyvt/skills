# Summary
On 2026-12-08, a route probe for the 园区V2H5 property message API returned HTTP/1.1 200 through nginx on port 8201 with Server nginx/1.27.0, while direct port 9604 returned code=404.
# 2026-12-08 (Tuesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Let me directly probe the route and check which backend serves it.
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== via nginx 8201 ===
HTTP/1.1 200
Server: nginx/1.27.0
=== direct 9604 ===
code=404

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "local_route_probe",
  "goal": "verify local backend route",
  "summary": "On 2026-12-08, a route probe for the 园区V2H5 property message API returned HTTP/1.1 200 through nginx on port 8201 with Server nginx/1.27.0, while direct port 9604 returned code=404.",
  "ranges": "23-24",
  "source_extraction_id": "cb163c3e86d645f6914f8b2dbd4b0117",
  "version": 1,
  "memory_type": "events"
}
-->