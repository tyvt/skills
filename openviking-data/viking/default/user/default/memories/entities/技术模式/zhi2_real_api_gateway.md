---
audit_status: valid
last_checked: 2026-11-28T18:48:05+08:00
verdict_note: 苏住房防汛C端 vite.config.ts-6 含真实网关 c.h5-zhishu...suzhufang，VITE_API_PROXY_TARGET/flood-token-v1 均在代码中，描述吻合。
---
# 苏住房防汛C端真实接口网关与代理配置
苏住房防汛C端H5（zhi2-mobile-query-h5-c-unlimited，来源会话 2026-11-11）切到真实接口测试时探明的网关地址、代理坑与接口鉴权状态。

## 真实网关地址与代理坑
- 真正 API 网关：`c.h5-zhishu.shimin.mobile.v2.suzhufang.shiqu.suzhou.test.zhi.com`（去掉 `unlimited.` 前缀）
- `vite.config.ts` 默认 `VITE_API_PROXY_TARGET` 指向 `unlimited.c.h5-zhishu...`，实为前端 SPA 本身，`/api` 返回 404，dev 下到不了后端
- 修正：本地 `src/.env` 把 `VITE_API_PROXY_TARGET` 改为真正的网关，保留 `VITE_API_BASE_URL=/api`、`VITE_PROJECT_ID=suzhufang`、`VITE_DATA_MODE=remote`
- `src/.env` 已被 `.gitignore` 忽略（第 11 行），本地切真实接口安全、不入库

## 接口存活与鉴权
- `GET/POST /api/v3.0/portal/appLogin/apps` 在网关返回 500（路由存在、能到后端），说明接口是活的
- 无 token 或假 Bearer 均 500，需有效登录态 Bearer token 才能返回数据
- `portal/appLogin/captcha` 无 token 也 500，疑似网关边缘拒 plain http，需 https 复测
- 2026-11-25：test 环境登录接口 `/v2.0/security/auth/login` 正常（图形验证码强制开启 captchaOnOff=True），返回 accessToken 及 roles=[admin]、roleKeys=[admin]、deptId=1；但带 Bearer token 的 getInfo/treeInPermission/getKeyData/getBenefitData 全部 500「内部服务器错误」，免登录 `region/list` 返回 200 真实数据
- 2026-11-25：前端 token 存 `flood-token-v1`、登录用户存 `flood-login-user-v1`，注入后请求头带 `Bearer <token>` + projectId（`getProjectId` 取 `suzhufang`）

## 本地埋点代理与阻塞（2026-12-02）
- 防汛 C 端本地站点 8150 在线，其 nginx 埋点代理指向 `127.0.0.1:8080`；test 站点为 8152（公司测试网关 `h5-zhishu...test.zhi.com`，hop1 证实其 visitLog 返回 404）。
- 2026-12-02 09:27–09:33：`127.0.0.1:8080` 本地网关未监听（curl 000），导致 8150 埋点代理 502；service-expand（9610）实际在监听。这是当时真正的阻塞，而非账号问题。
- service-expand 真实 count 路径为 `/v2.0/article/visitLog/count`（此前漏 `/v2.0` 前缀才 404）。

## dev 网关与 backend_gateway 更正
- 防汛 C 端注册表无 dev 记录，只有 test；G 端 dev 网关域名为 `unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.dev.zhi.com`。
- 公司 dev 网关 `/v2.0/...` 返回前端 HTML（SPA fallback），`/api/v2.0/...` 才是后端 API；实测 `/api/v2.0/article/visitLog/count` 返回 200（uv=1/pv=2）。
- 生成器 `proxy_pass` 来自注册表 `backend_gateway` 字段；用户已明示方案：把防汛 C 端 local 的 `backend_gateway` 从失效的 `127.0.0.1:8080` 改指向公司 dev 网关（`api/v2.0` 恒等 rewrite 匹配），再重生成片段+reload，而非手改 AUTO-GENERATED conf 或生成器；2026-12-02 09:33 先备份注册表再更正该字段。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "zhi2_real_api_gateway",
  "source_extraction_id": "4e23462ef3a8486c8dd727f75866f825",
  "version": 7,
  "memory_type": "entities"
}
-->