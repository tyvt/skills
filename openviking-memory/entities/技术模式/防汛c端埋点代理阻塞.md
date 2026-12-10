---
audit_status: valid
last_checked: 2026-12-10T15:14:53+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# 防汛C端埋点代理阻塞
防汛 C 端本地/测试站点访问日志埋点代理的阻塞根因、真实路径与注册表更正方案。

## 本地代理阻塞
- 防汛 C 端本地站点 8150 在线，其 nginx 埋点代理指向 `127.0.0.1:8080`；test 站点为 8152（公司测试网关 `h5-zhishu...test.zhi.com`，hop1 证实其 visitLog 返回 404）。
- 2026-12-02 09:27–09:33：`127.0.0.1:8080` 本地网关未监听（curl 000），导致 8150 埋点代理 502；service-expand（9610）实际在监听。这是当时真正的阻塞，而非账号问题。
- service-expand 真实 count 路径为 `/v2.0/article/visitLog/count`（此前漏 `/v2.0` 前缀才 404）。

## 注册表更正
- 生成器 `proxy_pass` 来自注册表 `backend_gateway` 字段。
- 用户已明示方案：把防汛 C 端 local 的 `backend_gateway` 从失效的 `127.0.0.1:8080` 改指向公司 dev 网关（`api/v2.0` 恒等 rewrite 匹配），再重生成片段+reload，而非手改 AUTO-GENERATED conf 或生成器；2026-12-02 09:33 先备份注册表再更正该字段。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "防汛C端埋点代理阻塞",
  "source_extraction_id": "89f3eedec5ed47c1a1896b089223549b",
  "version": 1,
  "memory_type": "entities"
}
-->