# dashboard/api.py（实体记录）


# dashboard/api.py
部署环境看板的 Python HTTP API，提供注册表状态，并接受经认证的本地 POST 请求，用于事件、密钥和注册表更新。
## 端点
- GET / 提供 dashboard/index.html；GET /api/state 返回注册表状态、nginx 三态扫描、健康探测和最近事件。
- POST /api/event 写入 deploy_events，要求本地来源以及匹配 dashboard/.token 的 X-Auth-Token。
- POST /api/secrets/inject 接受 project_key、env、role 和 password，要求 env_accounts 中已有对应行。
- POST /api/account/reveal 从内存密钥缓存读取，无注入值时返回 need_reload。
- POST /api/registry/upsert 由 POST 路由接受。
## 配置
- 数据库默认为 DEPLOY_ENV_DB 或技能根目录下的 registry.sqlite。
- 令牌文件为 dashboard/.token。
- nginx 配置目录为 D:\nginx\conf\env-sites 和 D:\nginx\conf\sites-enabled.
- NGINX 可执行文件为 D:\nginx\nginx.exe.
- 看板首选端口 18098，回退 18099，避开 8090-8110 站点端口。
## 安全
- POST 请求仅接受来自 127.0.0.1 且带匹配 X-Auth-Token 的请求。
- 密钥注入处理器要求非空字符串密码，并存入 env_accounts 和内存缓存。
- reveal 处理器先查 env_accounts，再回退到内存缓存。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "dashboard_api",
  "name": "dashboard_api_py",
  "source_extraction_id": "b33e1d4f9ab64555a891e7647b420398",
  "version": 1,
  "memory_type": "entities"
}
-->