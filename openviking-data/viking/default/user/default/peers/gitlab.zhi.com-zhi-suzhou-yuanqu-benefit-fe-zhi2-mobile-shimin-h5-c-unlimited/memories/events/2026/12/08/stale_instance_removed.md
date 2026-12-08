# Summary
On 2026-12-08, the user manually removed stale maintenance instance `172.10.12.20` from Nacos, leaving `192.168.1.129:9605` for maintenance and `192.168.1.129:9606` for autonomy; after that, four reloads showed ②Y/③J landing pages stable at HTTP 200 `{"code":200,"data":[]}` without "network anomaly", with valid screenshots `zt1497-jump-y-verify-20261208-171531.png` and the matching J screenshot and present/inline checks passed.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...java:112`）。**用户已手工下线 `172.10.12.20`**，Nacos 现只剩 `192.168.1.129:9605`(maintenance) 与 `192.168.1.129:9606`(autonomy)。
16 |    - 下线后连续 reload 4 次：②③ 落地页稳定 **HTTP 200** `{"code":200,"data":[]}`，无“网络异常”。截图 `$TEMP/zt1497-jump-y-verify-20261208-171531.png` / `-j-`（magpie 自检有效、present+内嵌完成）。...

<!-- MEMORY_FIELDS
{
  "event_name": "stale_instance_removed",
  "goal": "record service removal",
  "summary": "On 2026-12-08, the user manually removed stale maintenance instance `172.10.12.20` from Nacos, leaving `192.168.1.129:9605` for maintenance and `192.168.1.129:9606` for autonomy; after that, four reloads showed ②Y/③J landing pages stable at HTTP 200 `{\"code\":200,\"data\":[]}` without \"network anomaly\", with valid screenshots `zt1497-jump-y-verify-20261208-171531.png` and the matching J screenshot and present/inline checks passed.",
  "ranges": "15-16",
  "source_extraction_id": "607894f853b14917bfb3efb737db2f55",
  "version": 1,
  "memory_type": "events"
}
-->