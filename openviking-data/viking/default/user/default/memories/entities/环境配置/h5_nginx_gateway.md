# 租赁H5 网关与 nginx 配置
2026-12-12 租赁H5 通用字典接口的网关直调与 nginx `/system/` 代理配置进展及未生效原因。

## 字典路由配置
- nginx `/system/` 路由已从仅验证 `/leaseContract/c/` 推进到配置生成：2026-12-12 `gen_nginx_sites.ps1` 的 `$leaseH5Api` 增加 `/system/ proxy_pass http://127.0.0.1:9211`。
- 用户给出 `9211 via gateway path check: does presale have a route?`，返回 380。
- 生成的 `suzhou-lease-h5-local.conf`（listen 8202）包含 `/system/ location proxy_pass http://127.0.0.1:9211`。
- `/leaseContract/` 和 `/file/` 仍代理 `http://127.0.0.1:9213`。

## 生成器与注册表
- 注册表列=`['id','project','env','port','port_base','dist_root','backend_gateway','frontend_url','login_user','login_selector','secret_ref','status','updated_at','nginx_conf','last_health','last_health_at','display_name','project_key','sort_order','password_plain']`，无 api_paths 列。
- 生成器按项目硬编码 location 模板：portal→`$portalApi`，项目匹配「租赁一件事」或 `suzhou-lease-h5`→`$leaseH5Api`，否则→`$fdcApi`。

## 验证与进程状态
- `nginx -t` syntax is ok 且 test is successful；经 8202 调接口仍 HTTP=405、`ConvertFrom-Json` 因收到 HTML 失败，405 页显示 nginx/1.27.0。
- 排查确认只有一个 conf listen 8202（`suzhou-lease-h5-local.conf`），但旧 worker 13128 仍服务旧配置。
- 无 supervisor；35276 继承监听 socket 成为无 worker 的 master，用户已开始停旧树与占用 pid，结束前旧进程仍在。


<!-- MEMORY_FIELDS
{
  "category": "环境配置",
  "name": "h5_nginx_gateway",
  "source_extraction_id": "f45031adcbb34bda9f57a06e11abd3b7",
  "version": 1,
  "memory_type": "entities"
}
-->