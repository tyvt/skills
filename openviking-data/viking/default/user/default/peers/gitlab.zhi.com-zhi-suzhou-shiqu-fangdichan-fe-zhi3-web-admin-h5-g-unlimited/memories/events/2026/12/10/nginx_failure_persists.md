
# 摘要
On 2026-12-10, nginx reported that the configuration file syntax was OK and the test was successful, but Invoke-RestMethod still returned 405 Not Allowed and exited with code 1.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [stderr]
nginx: the configuration file D:\nginx/conf/nginx.conf syntax is ok
nginx: configuration file D:\nginx/conf/nginx.conf test is successful
Invoke-RestMethod:
405 Not Allowed

405 Not Allowed
nginx

[exit code: 1]


<!-- MEMORY_FIELDS
{
  "event_name": "nginx_failure_persists",
  "goal": "Confirm nginx result",
  "summary": "On 2026-12-10, nginx reported that the configuration file syntax was OK and the test was successful, but Invoke-RestMethod still returned 405 Not Allowed and exited with code 1.",
  "ranges": "165",
  "source_extraction_id": "41529fb69d9f437bbfed0c0a4bef6502",
  "version": 1,
  "memory_type": "events"
}
-->