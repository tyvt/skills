# Deploy Env System（记录）
Shared deployment-query workflow in which one dist target switches API backends by access port across a project/environment matrix.

## Registry And Routing
- A single `dist` switches API targets by access port: same-origin front end, zero environment awareness; switching environments means changing ports without code changes or nginx restart.
- `registry.sqlite` projects table stores key/display_name/aliases/status as the source of project identity; display_name is the governed clean name used for board grouping and titles.
- `env_registry` stores project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/secret_ref/status/updated_at with UNIQUE(project_key,env) and a unique port index; project_key references projects.key.
- `env_accounts` stores project_key/env/role/role_label/username/secret_ref/login_selector/sort_order with UNIQUE(project_key,env,role), allowing multiple roles per environment.
- Port rule is `port = port_base + env_index` with local=0, dev=1, test=2, uat=3, prod=4; portal base is 8090 and fdc-v3 base is 8100.
- Deduplication set fdc-v3, display 苏州市房地产监测V3, to 6 envs; old 8098 local was moved to fdc-v3/local-8098 to preserve the site, and 榆林G bug6220 was normalized to 榆林G with key yulin-g.
- `gen_nginx_sites.ps1` generates one nginx `server{}` fragment per project×env under `D:/nginx/conf/env-sites/` and includes it from `D:/nginx/conf/nginx.conf`; archived fragments are under `D:/nginx/conf/sites-archive/`.
- `migrate_projects.py` is idempotent and performs backup and audit.

## Passwords And Query Workflow
- Passwords are never stored in the registry: `secret_ref` only holds placeholders such as `{{ov_privacy:deploy_env/<project>/<env>/password}}` or `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}`.
- Real passwords are resolved by the agent through ov_privacy and injected into dashboard process memory via `POST /api/secrets/inject` with local+token+allowlist authentication; nothing is written to disk.
- The dashboard shows `****` by default; clicking "show" calls `POST /api/account/reveal`, and an uninjected password returns `need_reload`.
- Query with `PYTHONIOENCODING=utf-8` and `python D:/repository/skills/deploy-env/query_env.py <project> <env>`; the script reads only the registry, requires an exact project+env match, returns UTF-8 JSON with connection fields, and returns an error with exit code 1 when not found.
- If `login_user` is empty, `resolve_password()` returns only the privacy path, `password_resolved=false`, and `password=null`; it never returns a fake password.
- For bug reproduction requiring addresses, accounts, or passwords, first query `query_env.py <project> <env>` or the dashboard `/api/state` for frontend_url/backend_gateway/login_user; do not guess.

<!-- MEMORY_FIELDS
{
  "category": "deploy_env",
  "name": "deploy_env_system",
  "source_extraction_id": "d6feb231dbbe45b683c32518436f79a5",
  "version": 1,
  "memory_type": "entities"
}
-->