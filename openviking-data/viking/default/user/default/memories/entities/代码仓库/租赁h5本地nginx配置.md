# 租赁H5本地 nginx 配置
苏州市区租赁一件事H5 本地开发站点由 `gen_nginx_sites.ps1` 自动生成（AUTO-GENERATED，勿手改），env=local。

## 监听与代理
- 监听端口 8202，`server_name _`，root 为 `D:/repository/苏州市区租赁一件事H5/dist/build/h5`，index index.html，charset utf-8
- `client_max_body_size 100m`；上游网关 gateway=`http://127.0.0.1:8080`，全局 `proxy_set_header Host 127.0.0.1`
- `location ^~ /leaseContract/` 代理到 `http://127.0.0.1:9213`
- 网关 WAF 拒绝 `XFF=127.0.0.1`（本地访问会 502），故 `proxy_set_header X-Forwarded-For ""` 清空该头，由网关按直连 IP 处理
- `proxy_set_header X-Forwarded-Proto $scheme`；超时：connect 60s、send/read 120s

## 静态与回退
- 静态资源（js/css/图片/字体/map/json/xlsx）缓存 7d + `Cache-Control "public"`
- SPA history 回退到 `/index.html`；`location ~ /\.` 禁止访问隐藏文件

<!-- MEMORY_FIELDS
{
  "category": "代码仓库",
  "name": "租赁H5本地nginx配置",
  "source_extraction_id": "b0fa018feeee4fc6b466a4367b2a64b8",
  "version": 1,
  "memory_type": "entities"
}
-->