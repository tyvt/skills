# HANDOFF-CHAIN-task3014-visitlog-hop12-20261202-1507（实体记录）
记录 `task3014-visitlog` 链 hop11 触顶后交接 hop12 的接续状态，写于 2026-12-02。

## 位置与链路
- 路径：`D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop12-20261202-1507.md`。
- chain_id=`task3014-visitlog`，本跳为 hop11→hop12；hop11 成本触顶（153k）且第 4 节未完成项非空，按 chain 规则继续交接（无 maxHops，不终止）。
- 排程 `schedule-15c43b42`，DTSTART=2026-12-02T15:09:04+08:00（现算 +15s），target=new_once，sessionId `session-d6e891fc...`。
- 目标：agent-browser 纯前端验证（禁止接口绕过）——G 端登录后在政策法规详情 `PolicyDetail?id=2104459757774024706&type=policy` 截图验证「阅读次数」UV 1→2；C 端同政策仅埋点不展示；禅道 #3014 / story #1558 回写。

## 本跳决定性突破（勿重跑）
- userLogin 404 根因彻底锁定：common-framework 认证服务进程未启动（9211 无 LISTENING）；网关 error.log `503 SERVICE_UNAVAILABLE "Unable to find instance for common-framework"`，时刻 `15:01:51.500` 与浏览器 404 请求（31536.296）精确吻合。
- 机制：验证码猜错→filter 拦截返回 200 业务错误；猜对→放行到 `lb://common-framework`→无实例→404「服务未找到」（网关 `GlobalErrorWebExceptionHandler.java:36`）；curl 空 body 200 从未走到路由，不能证明服务可达。
- 已排除三个旧嫌疑：验证码、nginx（`/api/v2.0/(.*)`→`/v2.0/$1` rewrite 正常）、网关路由注册。
- 关键坑：网关连 yulin Nacos(192.168.1.110:18848)，认证服务默认 dev(192.168.1.71:8848)，两套不同；启动须注册到 yulin 那套（profile=dev、namespace=suzhou-shiqu-suzhufang-v2）。

## 状态与下一步
- 本跳纯诊断+交接，未改任何源码、未跑构建（build-gate 不适用）。
- hop12 接续：启动认证服务注册到 yulin Nacos → G 端登录 → 纯前端 UV 1→2 截图验证门 → 用户确认 → 三分支提交推送 + 禅道 #3014 回写附图 → 清理产物。
- 第 3 节已完成项（验证码识别已排除、userLogin 404 根因已定位、网关/nginx visitLog 200、会话可达）不重跑，以文档为准。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "tech_doc",
  "name": "task3014_visitlog_handoff_hop12",
  "source_extraction_id": "c330333d301e45138637ba0a6ff60686",
  "version": 1,
  "memory_type": "entities"
}
-->