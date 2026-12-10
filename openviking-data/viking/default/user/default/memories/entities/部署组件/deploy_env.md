# deploy-env（实体记录）

deploy-env is a deployment environment component in D:\repository\skills covering the dashboard, registry API, and AGENTS.md deployment panel; the skills directory contains upsert_env.py, api.py, and registry.sqlite.

## Commits
- Three commits were pushed on 2026-11-24: 28ed9a70, d72eab21, d55ae787.
- 28ed9a70 involved a plaintext dashboard password in dashboard/api.py and index.html.
- d55ae787 involved the AGENTS.md P0 deployment panel block, upsert_env.py, POST /api/registry/upsert, and two SKILL.md sections.
- Unpushed work 1a86b32b involves index.html gateway line breaks and registry.sqlite.

## Registry And Config
- registry.sqlite is the single source of project identity and environments, with three tables: projects(key/display_name/aliases/status), env_registry(project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/secret_ref/status/updated_at; UNIQUE(project_key,env) and unique port index), and env_accounts(project_key/env/role/role_label/username/secret_ref/login_selector/sort_order; UNIQUE(project_key,env,role), multiple roles per env); env_registry.project_key references projects.key.
- Dedup: fdc-v3 (display=苏州市房地产监测V3) has 6 envs; env 8098, originally "苏州市房地产监测V3/local", was reattached as fdc-v3/local-8098 preserving the site; "榆林G bug6220" was merged into "榆林G" (key=yulin-g).
- gen_nginx_sites.ps1 generates nginx sites from the registry into D:\nginx\conf\env-sites\*.conf (one server{} per project×env), with a top-level include in D:\nginx\conf\nginx.conf and archived fragments in D:\nginx\conf\sites-archive\; config is not kept in repo project directories.
- migrate_projects.py is idempotent with backup and audit.

## Query And Passwords
- Query entry: load skill("deploy-env"), set $env:PYTHONIOENCODING='utf-8', then run `C:\Program Files\Python310\python.exe D:\repository\skills\deploy-env\query_env.py <project> <env>`; exact project+env lookup returns one row as UTF-8 JSON (port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password); not found returns error with exit code 1.
- resolve_password() resolves only the privacy path deploy_env/<project>/<env>/password from secret_ref; when login_user is empty, password_resolved=false and password=null, with no fake password.
- Passwords are never stored in the DB: secret_ref holds only placeholders, {{ov_privacy:deploy_env/<project>/<env>/password}} for one env or {{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}} for multiple roles; the agent resolves the real password via ov_privacy then injects it via POST /api/secrets/inject (local+token+whitelist auth) into dashboard process memory, never on disk.
- The dashboard shows **** by default; clicking "show" fetches plaintext via POST /api/account/reveal; without injection it returns need_reload.
- For bug reproduction needing address/account/password, first check the panel via query_env.py <project> <env> or dashboard /api/state for frontend_url/backend_gateway/login_user etc.; guessing is forbidden.

<!-- MEMORY_FIELDS
{
  "category": "部署组件",
  "name": "deploy_env",
  "source_extraction_id": "821afeda77254d378faba317c9c428e8",
  "version": 3,
  "memory_type": "entities"
}
-->