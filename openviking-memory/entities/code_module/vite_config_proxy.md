# vite.config.js 代理配置（门户/zhi2-web-admin）

门户/zhi2-web-admin 的 vite.config.js 中 createProxyConfig 函数按目标地址决定 /api 前缀剥离策略。

## 剥离策略
- 直连本机/局域网后端或本地网关：只剥掉 /api 段，保留 /v2.0、/v3.0 版本前缀。
- 走环境网关域名：保留 /api/v3.0/...，不剥掉 /api。
- shouldStripApiPrefix 要求 proxyContext 以 /api 开头。
- isLocalTarget 用正则判定本地目标：localhost、127.0.0.1、[::1]、192.168. 网段。

## 设计原因
- 网关 RoutingFunction 与 Nacos 路由都按版本路径挂载（如 /v2.0/secret/key），连版本一起剥掉会 404。
- 网关入口必须带 /api，剥掉会落到静态站并对 POST 返回 405。

<!-- MEMORY_FIELDS
{
  "category": "code_module",
  "name": "vite_config_proxy",
  "source_extraction_id": "6cb54853e6c24ae4a16d8fb0a5fee73f",
  "version": 1,
  "memory_type": "entities"
}
-->