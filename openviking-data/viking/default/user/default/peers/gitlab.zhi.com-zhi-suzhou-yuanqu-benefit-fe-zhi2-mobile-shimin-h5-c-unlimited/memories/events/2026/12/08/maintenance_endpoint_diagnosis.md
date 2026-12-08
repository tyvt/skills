# Summary
On 2026-12-08, live evidence showed `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162` returned HTTP 400 with `{"code":500,"msg":"系统异常"}`; autonomy logged a Feign call to `GET http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162` returning 404 because stale maintenance instance `172.10.12.20:9605` lacked the endpoint, while local `192.168.1.129:9605` had `MiniAppController.java:112`; this replaced the hop19 401/autonomy hypothesis.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...10 |
11 | ## 已完成
12 | 1. **②③“网络异常”根因查明并消除（与 hop19 文档假设不同，以本跳实机证据为准）**：
13 |    - 真实响应是 `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162` → **HTTP 400 / body `{"code":500,"msg":"系统异常"}`**（非 hop19 记载的 401）。
14 |    - 抓 `$TEMP/../estate-manage/.task-state/autonomy-run2.log`：autonomy `PublicityOwnerServiceImpl.java:114` 的 Feign 调用 `GET http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162` → **404**（陈旧实例缺端点）。
15 |    - Nacos 查询（token 取 `bootstrap.yml` 里 nacos/{{ov_privacy:default:viking://~/privacy/credential/nacos-taicang-dev#/values/password}}）确认 maintenance 曾双实例：`172.10.12.20:9605`（陈旧、缺端点）与 `192.168.1.129:9605`（本地、有端点 `MiniAppController.java:112`）。**用户已手工下线 `172.10.12.20`**，Nacos 现只剩 `192.168.1.129:9605`(maintenance) 与 `192.168.1.129:9606`(autonomy)。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...55 |
56 | ## 已知坑与禁止重做
57 | - **②③网络异常根因是 maintenance 陈旧实例 172.10.12.20:9605 缺端点，不是 hop19 记载的 autonomy 双实例 401**；该实例已被用户下线，勿再按 401 方向排查。
58 | - **页内裸 `fetch('/api/...')` 不带 sign/nonce/timestamp 拦截器，返回 undefined/失败**；...

<!-- MEMORY_FIELDS
{
  "event_name": "maintenance_endpoint_diagnosis",
  "goal": "identify real API failure",
  "summary": "On 2026-12-08, live evidence showed `GET /api/v2.0/autonomy/publicity/owner/listProjectApply?projectId=64162` returned HTTP 400 with `{\"code\":500,\"msg\":\"系统异常\"}`; autonomy logged a Feign call to `GET http://zhi2-maintenance/v2.0/maintenance/miniapp/owner/listProjectApplyByProjectId?projectId=64162` returning 404 because stale maintenance instance `172.10.12.20:9605` lacked the endpoint, while local `192.168.1.129:9605` had `MiniAppController.java:112`; this replaced the hop19 401/autonomy hypothesis.",
  "ranges": "11-15,37-38",
  "source_extraction_id": "607894f853b14917bfb3efb737db2f55",
  "version": 1,
  "memory_type": "events"
}
-->