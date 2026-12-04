# HANDOFF-CHAIN-task3014-visitlog-hop4-20261202-1626
记录 `task3014-visitlog` 链 hop3 触顶后交接 hop5 的状态，写于 2026-12-02；含 dev 网关关键纠正。

## 位置与链路
- 路径：`D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop4-20261202-1626.md`（九节）。
- chain_id=`task3014-visitlog`，hop=3→hop4；文档 frontmatter 与第 5 节均为 hop=3/maxHops=10，reminder「第4跳」即 hop4，非冲突；第 4 节未完成项非空且 hop4<10 → 链路继续。
- 成本触顶（cost-meter 3k/4k + reasoning-watchdog 告警），按 session-handoff 硬交接 hop5。
- 排程 `16:27:19`（new_once，10 秒内启动），新会话 `session-70984d55…` 已建。
- 目标（第 2/5 节）：禅道 #3014 / story 1558；G 详情同 bizId `2104459757774024706` 纯前端 UV 1→2；C 端仅埋点不展示；service-expand 经网关可路由 visitLog 且本地部署可代理。

## dev 网关关键纠正（勿沿 hop3 结论）
- hop3 的 404 是在 test 网关（8167）下测得，与 dev 无关；文档第 5 节权威口径是「visitLog 用 dev 网关」，hop3 用错网关。
- 面板 `suzhufang-g` 只有 test（8167→`suzhufang.shiqu.suzhou.test.zhi.com`）、无 dev 记录；nginx 只有 local(8165) 与 test(8167) 两个 conf、无 dev 站点。
- 实测 dev 网关 `suzhufang.shiqu.suzhou.dev.zhi.com/api/v2.0/article/visitLog/count?bizType=2&bizId=2104459757774024706` → 200 `{"code":200,"data":{"uv":"0","pv":"1"}}`，`x-proxy-url: http://172.10.1.1:8080/v2.0/article/visitLog/count`（公司 dev 侧，非本地 `192.168.1.129:9610`）。
- 坑：漏 `/api` 前缀时 dev 网关当静态路由回退 index.html；按 G 前端实际 `/api/v2.0/...` 路径才判定成功。
- 结论：dev 网关能路由 visitLog，用户方向正确；hop3「方案①证伪」只对 test 成立、dev 下不成立；阻塞点可用 dev 网关绕过，无需改后端路由/nginx 定向。

## 用户裁决与待办
- 用户裁决：新增本地 G-dev 站点；dev 端口按规则 = port_base+1 = 8166，核查 8166 空闲。
- 待办（第 4 节）：本地 G-dev 站点走 dev 网关完成 UV 1→2 纯前端验证 + 截图；验证门（TEMP 图→自检→present+内嵌→用户确认）→ 提交推送 + 禅道 #3014 回写附图 → 清产物。
- 入口须走「公共查询」菜单进 `PolicyDetail?id=2104459757774024706&type=policy`（直接改 hash 会被弹回）；低优遗留 8150 防汛 smoke、ProcessDetail visitLog。
- 冲突说明：方案③（后端部署公司测试环境）与第 8 节「禁远程部署」相冲突，以裁决为准。
- 本会话未落地配置/源码改动；按 P0 须下一跳出 Markdown 计划→plan_review→人工确认；无源码改动，build 基线不适用。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "task3014_visitlog_handoff_hop4",
  "source_extraction_id": "6b0869d035bb496ba725eda1484b716a",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->