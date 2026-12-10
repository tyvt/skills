# deploy-env（实体记录）


# deploy-env
一个通过访问端口切换 API 目标的部署查询与登录 skill，使同一份 `dist` 无需改代码或重启 nginx。

## 数据模型
- `registry.sqlite` 的 `projects` 表存储 `key/display_name/aliases/status`，作为项目身份的唯一来源，使用 `display_name` 作为看板上的整洁标签。
- `env_registry` 存储 `project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at`，具有 `(project_key, env)` 唯一约束和端口约束。
- `env_accounts` 存储 `project_key/env/role/role_label/username/secret_ref/login_selector/sort_order`，具有 `(project_key, env, role)` 唯一约束，并支持每个环境多个角色。
- 注册表去重将 `榆林G bug6220` 映射为 `榆林G`，键为 `yulin-g`。
- `migrate_projects.py` 是幂等的，并提供备份与审计行为。

## 端口规则
- 每个项目拥有一个端口段；`port = port_base + env_index`，环境索引为 local=0、dev=1、test=2、uat=3、prod=4。
- portal 项目使用端口基数 8090，产生端口 8090/8091/8092/8093/8094。
- `D:\nginx\conf\env-sites\*.conf` 由 `gen_nginx_sites.ps1` 生成，从 `D:\nginx\conf\nginx.conf` 引入，并归档于 `D:\nginx\conf\sites-archive`。

## 凭据
- 密码绝不存入注册表；`secret_ref` 包含诸如 `{{ov_privacy:deploy_env/<project>/<env>/password}}` 的占位符。
- 多角色账户使用 `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}`。
- 真实密码通过 `ov_privacy` 解析，并以 local+token+白名单认证通过 `POST /api/secrets/inject` 注入看板内存，不写入磁盘；看板显示 `****`，直到调用 `POST /api/account/reveal`，若未注入密码则返回 `need_reload`。

## 查询流程
- `query_env.py <project> <env>` 只读取注册表，返回包含 port、frontend_url、backend_gateway、login_user、secret_ref、secret_ref_path、password_resolved 和 password 的 UTF-8 JSON；文档中的命令设置 `PYTHONIOENCODING='utf-8'`，并运行 `C:\Program Files\Python310\python.exe` 执行 `D:\repository\skills\deploy-env\query_env.py <project> <env>`。
- 若无匹配行，`query_env.py` 返回 `{"error": ...}` 并以退出码 1 结束；未解析的密码返回 `password_resolved=false` 和 `password=null`。
- 对于需要地址、账户或密码的 bug 复现，第一步是用 `query_env.py <project> <env>` 或 `/api/state` 查询面板。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "developer_tool",
  "name": "deploy_env",
  "source_extraction_id": "bc369d299e3c4f2e98efc947900427c7",
  "version": 1,
  "memory_type": "entities"
}
-->