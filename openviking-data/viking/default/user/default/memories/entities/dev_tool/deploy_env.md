# Deploy Env（记录）
deploy-env is a DSH multi-environment deployment query and login skill: one dist build switches API targets by access port, with a same-origin frontend and zero environment awareness; switching environments changes ports without code changes or nginx restart.

## Registry And Identity
- `registry.sqlite` is the source of truth: `projects` stores `key/display_name/aliases/status` as project identity; `display_name` is the governed clean name used for board grouping and titles.
- `env_registry` stores `project_key/display_name/project/env/port/port_base/dist_root/backend_gateway/frontend_url/login_user/login_selector/secret_ref/status/updated_at`, has `UNIQUE(project_key,env)` and a unique port index, and `project_key` references `projects.key`.
- `env_accounts` stores `project_key/env/role/role_label/username/secret_ref/login_selector/sort_order` with `UNIQUE(project_key,env,role)`, so one environment supports multiple roles.
- Deduplication set fdc-v3, display 苏州市房地产监测V3, to 6 envs; old 8098 local was moved to `fdc-v3/local-8098` to preserve the site, and 榆林G bug6220 was normalized to 榆林G with key `yulin-g`.
- `migrate_projects.py` is idempotent and performs backup and audit.

## Ports And Nginx
- Port rule is `port = port_base + env_index` with local=0, dev=1, test=2, uat=3, prod=4; portal base=8090 gives 8090/8091/8092/8093/8094 and fdc-v3 base=8100 gives 8100/8101/8102/8103/8104.
- `gen_nginx_sites.ps1` generates one nginx `server{}` fragment per project×env under `D:/nginx/conf/env-sites/` and includes it from `D:/nginx/conf/nginx.conf`, not repo project dirs.
- Archived nginx fragments live in `D:/nginx/conf/sites-archive/`.
- Relative deploy-env resources resolve against `C:\Users\Administrator\.dsh\skills\deploy-env` and should be loaded only as needed.

## Query And Secrets
- Query with `$env:PYTHONIOENCODING='utf-8'; & 'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-env\query_env.py' <project> <env>`; the equivalent short form is `PYTHONIOENCODING=utf-8 python D:/repository/skills/deploy-env/query_env.py <project> <env>`.
- `query_env.py` reads only `registry.sqlite`, requires an exact project+env match, returns UTF-8 JSON with `port/frontend_url/backend_gateway/login_user/secret_ref/secret_ref_path/password_resolved/password`, and returns `{"error":...}` with exit code 1 on a miss.
- Passwords are never stored: `secret_ref` holds only placeholders such as `{{ov_privacy:deploy_env/<project>/<env>/password}}` or the `/<role>/password` variant; real secrets are resolved via ov_privacy and injected into dashboard process memory via `POST /api/secrets/inject` with local+token+allowlist auth, never written to disk.
- The dashboard shows `****` by default; clicking show calls `POST /api/account/reveal`, and an uninjected password returns `need_reload`.
- `resolve_password()` derives only the privacy path; if `login_user` is empty it returns `password_resolved=false` and `password=null` with no fake password, and invalid `secret_ref` format is reported as a resolve note.

## Workflow
- For bug reproduction requiring addresses, accounts, or passwords, first query `query_env.py <project> <env>` or dashboard `/api/state` for `frontend_url`, `backend_gateway`, and `login_user`; use those values rather than guessing.

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "deploy_env",
  "source_extraction_id": "adbaf3165f5443798a902f8e15d2ceb7",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 4,
  "memory_type": "entities"
}
-->