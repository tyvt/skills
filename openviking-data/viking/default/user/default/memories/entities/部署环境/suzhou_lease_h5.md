# 苏州租赁 H5 本地部署环境
苏州租赁合同备案的 uni-app H5 站点，本地 nginx 8202 端口以 hash 路由提供。

## 注册与 Nginx
- 注册键 `suzhou-lease-h5`、env `local`、端口 8202、`port_base` `local`、启用；`dist_root` = `D:/repository/苏州市区租赁一件事H5/dist/build/h5`，前端 `http://localhost:8202/`，网关 `http://127.0.0.1:8080`；本地 env 无 `login_user`/`secret_ref`，`password_resolved=false`。
- `query_env.py` 查不到该环境：2026-12-10 `suzhou-lease local` 与“项目 `suzhou-lease-one-thing-h5` env `local`”均无结果（早期认为正确键是 `suzhou-lease-h5`），2026-12-11 `suzhou-lease-h5 local` 也返回“未找到 project='suzhou-lease-h5' env='local' 的环境记录”；不要再假定该键可通过 query_env 查询。
- `D:/nginx/conf/env-sites/苏州市区租赁一件事H5-local.conf` 由 `gen_nginx_sites.ps1` 按 `display_name` 生成，服务上述 dist、监听 8202，代理 API 到网关并拒绝隐藏文件。
- `gen_nginx_sites.ps1` 读取 `registry.sqlite` 的 `env_registry`（`project,env,port,dist_root,backend_gateway,status`），跳过非 enabled 与空网关，检查重复端口，清理旧生成片段，并以无 BOM UTF-8 写入 `D:/nginx/conf/env-sites`。

## 代理与路由
- WAF 对 `XFF=127.0.0.1` 返回 502，故清除 `X-Forwarded-For`，网关使用直连 IP。
- `/api/v2.0/`、`/api/v3.0/` 身份重写保留前缀，去掉会让远端网关返回 405。
- `/zhi2/`、`/zhi2-dev/`、`/zhi2-test/` 代理到网关；SPA 回退 `try_files $uri $uri/ /index.html`。
- 生成的 nginx 配置把 `Host` 设为网关 URL 的主机名；若传 `$host`（如 localhost）会因网关按 Host 路由而返回 500、`x-proxy-url` 为空。

## 构建验证
- 2026-12-09 基线与改后 `build:h5` 均 exit 0、`DONE Build complete`；警告含缺 Appid/uni 统计、uni-app 更新、Sass legacy JS API 弃用、uniCloud 托管推广。
- 2026-12-09 15:48 用 G1 注入重建 dist（`index.html` 5 处匹配），标题为苏州市区租赁一件事；nginx 曾 HTTP=000，重启两进程后 200；`nginx -t` 用 `D:/nginx`、`D:/nginx/conf/nginx.conf` 通过。

<!-- MEMORY_FIELDS
{
  "category": "部署环境",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "a78da96f16394614ac947aea1eee40fe",
  "source_extraction_ids": [
    "0ca9a4d168314bbeb2b36a5adf24535e",
    "8637f0cc279543868bc27e0c588db516"
  ],
  "version": 19,
  "memory_type": "entities"
}
-->