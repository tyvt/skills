# 苏州市区租赁一件事H5本地联调网关现状
该 H5 项目与 苏州市房地产检测V3后端仓库（story1546 分支）本地联调时，后端实际监听 9213，而非部署面板标注的 8080。

## 网关与端口
- 后端 jar `zhi3-presale-3.0.0-SNAPSHOT.jar` 实际监听 9213，不是 8080
- 交接/部署面板中的 8080 地址已过期，据此判定“网关未启动”是误判
- C 端接口在 9213 上返回 code=200：loginByTicket、mine、detail、verificationInfo、certificate
- mine 有真实数据，可用 leaseContractId 2109628820558536706 做 detail/verificationInfo/certificate 联调

## nginx 代理配置
- 本地 conf `苏州市区租赁一件事H5-local.conf` 监听 8202，站点根 `D:/repository/苏州市区租赁一件事H5/dist/build/h5`
- conf 头注释仍写 gateway=http://127.0.0.1:8080（过期），但 `location ^~ /leaseContract/` 已手工改为 proxy_pass http://127.0.0.1:9213
- conf 头标 AUTO-GENERATED，手改会被 gen_nginx_sites.ps1 重生成覆盖；须同步改注册表 backend_gateway（8080→9213）
- 缺少 `/file/appendix/` 代理：经 8202 访问返回 405（落入 SPA 静态回退），是上传链路缺口
- conf 设置 `proxy_set_header X-Forwarded-For ""`，因网关 WAF 拒绝 XFF=127.0.0.1（本地直连会 502）

## 上传接口与前端
- 后端存在 `/file/appendix/upload` 与 `/file/appendix/uploadAnonymous`，交接中“无上传接口”的前提错误
- 附件配置查询 `/file/appendixConfig/listByBusCode` 用 `@RequestBody String`（裸 JSON 字符串如 `"zlhtba"`）；实测 HTTP 400、响应体 code=500 服务器异常
- 前端 `.env` 中 `VITE_BASE_API` 为空，`request.js` 不附加 token 请求头
- 静态文案复查 clean：无 demo 假姓名/假地址

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_h5_gateway",
  "source_extraction_id": "f8f7eb6162984471b34ee5fca6521064",
  "version": 2,
  "memory_type": "entities"
}
-->