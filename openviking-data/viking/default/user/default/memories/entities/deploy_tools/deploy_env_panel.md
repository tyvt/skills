# Deploy Environment Panel (deploy-env)（记录）
The deploy-env panel serves one dist build per project and switches the API target by access port, so changing environments needs no rebuild or nginx restart.

## Registry And Ports
- `registry.sqlite` is the source of truth: `projects` (key/display_name/aliases/status), `env_registry` (project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at; UNIQUE(project_key,env) plus a unique port index; project_key references projects.key), and `env_accounts` (project_key/env/role/role_label/username/secret_ref/login_selector/sort_order; UNIQUE(project_key,env,role)).
- Port rule: `port = port_base + env_index` with local=0, dev=1, test=2, uat=3, prod=4; portal base=8090 (8090-8094) and fdc-v3 base=8100 (8100-8104); each project owns a port segment, so switching environments is just changing ports.
- Deduplication: `fdc-v3` (display 苏州市房地产监测V3) has 6 envs and 8098 was remapped to `fdc-v3/local-8098`; `榆林G bug6220` was renamed to `榆林G` (key `yulin-g`).
- `migrate_projects.py` is idempotent with backup and audit.

## Site Generation And Secrets
- `D:\nginx\conf\env-sites\*.conf` fragments are generated from the registry by `gen_nginx_sites.ps1` (one server{} per project×env) and included from nginx.conf; archived fragments live in `D:\nginx\conf\sites-archive\`.
- Passwords are never stored: `secret_ref` holds placeholders such as `{{ov_privacy:deploy_env/<project>/<env>/password}}` (multi-role adds /<role>/); real values are resolved through ov_privacy and injected into the dashboard process memory via POST /api/secrets/inject, and POST /api/account/reveal returns need_reload when not injected.

## Query Flow
- `query_env.py <project> <env>` (Python 3.10) returns UTF-8 JSON with port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password; it matches project+env exactly, reads the registry only, and returns an error with exit code 1 when not found.
- `resolve_password()` only produces the privacy path `deploy_env/<project>/<env>/password`; when login_user is empty, password_resolved=false and password=null with no fake password.
- For bug reproduction, always query the panel first (`query_env.py` or dashboard `/api/state`) for address/account/password instead of guessing.

<!-- MEMORY_FIELDS
{
  "category": "deploy_tools",
  "name": "deploy_env_panel",
  "source_extraction_id": "08ffa6e640ad401696363f6df18b01b9",
  "version": 1,
  "memory_type": "entities"
}
-->