# 苏州市区租赁一件事H5本地联调网关
该 H5 与苏州市房地产检测V3后端仓库（story1546 分支）本地联调时，后端实际监听 9213，不是部署面板标注的 8080；下列事实均为 2026-12-11。

## nginx 与代理
- 本地 conf `D:/nginx/conf/env-sites/苏州市区租赁一件事H5-local.conf` 监听 8202，站点根 `D:/repository/苏州市区租赁一件事H5/dist/build/h5`；已有 `location ^~ /leaseContract/ { proxy_pass http://127.0.0.1:9213; }`，文件头注释仍是过期 8080。
- 缺 `/file/appendix/` location：经 8202 访问 `/file/appendixConfig/...` 返回 405（SPA 回退）；要让上传走同源网关需补 `location ^~ /file/ { proxy_pass http://127.0.0.1:9213; }` 或按实际 context path 调整。
- 直连 9213 的跨域 OPTIONS 返回 403；浏览器验证走 8202 同源反代 `/leaseContract/`，nginx reload 在 `D:/nginx` 执行。
- conf 设置 `proxy_set_header X-Forwarded-For ""`，因网关 WAF 拒绝 XFF=127.0.0.1（本地直连会 502）。

## 注册表与同步
- conf 头标 AUTO-GENERATED，手改会被 `gen_nginx_sites.ps1` 覆盖；还须同步注册表 backend_gateway（8080→9213）。
- `upsert_env.py` 单字段同步报 `NOT NULL constraint failed: env_registry.port`，需带全字段含 port 重试；已用项目 key `suzhou-lease-h5` 成功 upsert 并把注册表 backend_gateway 同步为 9213。
- 部署面板 key=`suzhou-lease-h5`、env=`local`、port=8202、gateway=9213；查询命令 `query_env.py suzhou-lease-h5 local`（脚本 `D:/repository/skills/deploy-env/query_env.py`，Python `C:\Program Files\Python310\python.exe`）。

## 关联记录
- 附件上传后端接口与配置见 `appendix_upload_backend`；前端请求层与实施见 `appendix_upload_frontend`。
- Cend 登录 401 根因见 `cend_login_datasource`；presale 端口与接口探测结果见 `presaleC端接口探测`。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "lease_h5_gateway",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 13,
  "memory_type": "entities"
}
-->