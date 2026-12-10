
# xishan-owner-h5（本地）
xishan-owner-h5 本地环境是一个由 nginx 提供服务的 H5 部署，其 API 请求被代理到远端网关而非本地后端。

## 部署
- 项目键 `xishan-owner-h5`, 环境 `local`, 端口 8194, port_base 8194, 状态为 enabled。
- backend_gateway 和 frontend_url 均使用 `http://unlimited.c.h5.shimin.mobile.v0.wuguan.xishan.wuxi.dev.zhi.com`.
- Login selector `#username`; login_user 和 password 是 ov_privacy 秘密引用，在 2026-12-09 的查询中未解析（password_resolved=false）。
- dist_root 和 nginx root 指向 `D:/repository/无锡锡山业主决策H5/dist`.

## Nginx 路由
- Config `D:/nginx/conf/env-sites/xishan-owner-h5-local.conf` 由 gen_nginx_sites.ps1 自动生成。
- `/api/v2.0/` and `/api/v3.0/` 使用原样重写并代理到远端网关； `/zhi2/`, `/zhi2-dev/`, and `/zhi2-test/` 也代理到那里。
- `X-Forwarded-For` 被清除，因为网关 WAF 会以 502 拒绝 XFF=127.0.0.1。

## 401 诊断
- 2026-12-09，该环境上所有 API 在对部署的网关域用 Bearer 调用时都返回 401 token ；这是网关侧的令牌校验失败，而非 zhi2-autonomy 业务代码问题。
- 不带令牌时网关返回 `{"code":401,"msg":"令牌不能为空"}`; 一个哑元 Bearer token 返回 HTTP 500；用户的真实 Bearer token 返回 `{"code":401,"msg":"无效的Token"}` ，对 listDecisionView 和 getMaintainResult 均是如此。
- x-proxy-url 显示后端 `http://172.10.6.1:8080/v2.0/autonomy/AppDecision/...`，确认请求到达了远端网关而非本地服务。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "project",
  "name": "xishan_owner_h5",
  "source_extraction_id": "39cd884283594abb8ae5d1d436d54589",
  "version": 1,
  "memory_type": "entities"
}
-->