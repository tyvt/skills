# HANDOFF-CHAIN-task3014-visitlog-hop3-20261202-1622（实体记录）
记录 `task3014-visitlog` 链 hop3 触顶后交接 hop4 的状态，写于 2026-12-02。

## 位置与链路
- 路径：`D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop3-20261202-1622.md`（九节）。
- chain_id=`task3014-visitlog`，本跳为 hop3→hop4；成本触顶（cost-meter 超预算 + watchdog 多次告警）且第 4 节未完成项非空，按 chain 规则继续交接（无 maxHops，不终止）。
- 排程 `schedule-42ff57fa...`，target=new_once，触发 16:23:47（+13s）。
- 目标（第 2 节）：G 端详情页走菜单入口进入，纯前端验证同一 bizId `2104459757774024706` 的 UV 1→2；C 端仅埋点、不展示数字；service-expand 注册 nacos（dev namespace `suzhou-shiqu-suzhufang-v2`）、本地部署、前端代理到公司环境，禁直接调接口绕过（curl 仅诊断）；禅道 #3014 / story 1558。

## 方案①证伪（勿重跑；hop4 纠正：结论仅对 test 网关成立，dev 网关 visitLog 可路由）
- 用户裁决方案①「让本地服务被公司网关发现」；取证：经 8167→公司测试网关的 404 来自应用层（Spring Boot 404 JSON，`x-proxy-url: http://172.10.1.2:8080/v2.0/article/visitLog/count`），非 nginx 层；yulin nacos public namespace 服务列表为空。
- 方案①要生效需远端公司网关发现并网络可达本地 `192.168.1.129:9610` 且 namespace 对齐，与交接文档「网关 yulin / 服务 dev namespace 勿混」硬约束冲突；改 service-expand 的 nacos 配置属后端源码改动，P0 要求计划 + 人工确认，故成新阻塞点。
- 用户提示「我看到已经有了，但是」并要求重试：dev nacos `service-expand`（DEFAULT_GROUP）已有 3 实例（含本地 `192.168.1.129:9610`、`172.10.1.1:9610`）。
- 重试结果：经 8167→公司网关仍 404；本地 9610 直连 200 `{"uv":"0","pv":"1"}`；注册与否不改变 404。
- 结论：公司网关把 `/v2.0/article/visitLog/*` 固定转发到 `172.10.1.2:8080`（article 主服务，无 visitLog 路由），不按 nacos 发现 service-expand 路由；方案①证伪。

## 口径冲突（按文档优先）
- 文档 frontmatter `maxHops: 10`、第 5 节「hop≥10 终止」；AGENTS.md P0（2026-11-23）规定无跳数上限、仅第 4 节清空为终止条件。
- 本跳为 hop3，未完成项非空，两口径均不触发终止，故继续；接近 hop10 前若冲突仍在，以用户裁决为准。

## 状态与下一步（交 hop4）
- 待办（第 4 节非空）：走「公共查询」菜单进详情页（直接改 hash 会被弹回 `/#/index`）；UV 1→2 纯前端验证 + 截图；验证门（截图自检五检 + 用户确认）→ 三分支提交推送 + 禅道 #3014 回写附图 → 清产物；hop1 低优遗留（8150 smoke、ProcessDetail）。
- 阻塞点需在方案②（nginx 定向本地 9610 + 改生成器 targeted 分支）与方案③（后端部署公司测试环境）间重新裁决；路由通后再做 UV 验证与禅道回写。
- 已完成不重跑：G 业务登录 8167→公司网关实测通过；service-expand 9610 启动 + nacos healthy；本地 `count` 诊断正常；两份 nginx conf（8167 恒等保前缀转发公司网关、8165 strip `/api`→`/v2.0` 本地 8080）全文已探查，404 根因已坐实。
- 本跳未改任何源码、未跑 build（纯文档交接，build-gate 不适用）、无前端产物需清理；无遗留后台任务。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "task3014_visitlog_handoff_hop3",
  "source_extraction_id": "8a15fa8e62a8447dbb910b30e953618c",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->