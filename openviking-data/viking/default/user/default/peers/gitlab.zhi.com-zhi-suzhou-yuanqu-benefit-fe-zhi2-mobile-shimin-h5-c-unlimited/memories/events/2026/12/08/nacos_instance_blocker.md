# Summary
On 2026-12-08, the zt1497 chain identified the ②③ gateway 401 on x-proxy-url 172.10.12.20:8080 as requiring Nacos instance checks, with 192.168.1.129:9606 considered good and 172.10.12.20:9606 suspected old.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...25 | 1. **[P0·当前] 补验②③数据**：用户明确选择「不通过，继续补验②③数据」。需查清 `listProjectApply?projectId=64162` 网关 401（`x-proxy-url: http://172.10.12.20:8080/v2.0/...`）根因——记忆记载 Nacos 有双实例 `192.168.1.129:9606`（好）与 `172.10.12.20:9606`（老、致网关路由 401），疑似负载到老实例；据实取证能否让 ②③ 申请列表出数据/进入详情 tab。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...勿再为列表数据重启/改此服务。
59 | - 网关 401 `x-proxy-url: 172.10.12.20:8080`：Nacos 双 autonomy 实例，老实例致路由问题；查 401 时先确认命中的实例。...

<!-- MEMORY_FIELDS
{
  "event_name": "nacos_instance_blocker",
  "goal": "Diagnose gateway 401",
  "summary": "On 2026-12-08, the zt1497 chain identified the ②③ gateway 401 on x-proxy-url 172.10.12.20:8080 as requiring Nacos instance checks, with 192.168.1.129:9606 considered good and 172.10.12.20:9606 suspected old.",
  "ranges": "20-21,41",
  "source_extraction_id": "dbf4ebdf811a4efa8b2aa3ccf1029680",
  "version": 1,
  "memory_type": "events"
}
-->