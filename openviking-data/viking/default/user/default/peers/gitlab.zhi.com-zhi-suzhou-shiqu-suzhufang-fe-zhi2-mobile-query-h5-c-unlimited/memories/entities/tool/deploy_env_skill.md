# Deploy Env Skill（记录）
The deploy-env skill provides environment discovery and login support for projects served from one dist by access port; switching environments means switching ports with no code change or nginx restart.

## Registry
- Skill base directory is `C:\Users\Administrator\.dsh\skills\deploy-env`; relative resources resolve against it and should be loaded only as needed.
- `migrate_projects.py` is idempotent with backup and audit; `registry.sqlite` uses `projects` for authoritative project identity and display names, `env_registry` for project/environment ports and URLs, and `env_accounts` for one or more roles per environment.
- Port rule is `port = port_base + env_index`, with local=0, dev=1, test=2, uat=3, prod=4; portal base is 8090 and fdc-v3 base is 8100.
- `fdc-v3` is 苏州市房地产监测V3 with 6 environments; old local 8098 remains as `fdc-v3/local-8098`, and 榆林G bug6220 was merged into 榆林G with key `yulin-g`.
- Generated nginx snippets live in `D:\nginx\conf\env-sites\*.conf`, are included from `D:\nginx\conf\nginx.conf`, and archived snippets live in `D:\nginx\conf\sites-archive\`.

## Query and Secrets
- Query command: set `PYTHONIOENCODING='utf-8'`, then run `C:\Program Files\Python310\python.exe` with `D:\repository\skills\deploy-env\query_env.py <project> <env>`.
- `query_env.py` is read-only, requires exact project and environment, returns UTF-8 JSON with connection fields, and exits 1 with an error when not found.
- Passwords are never stored; `secret_ref` uses `{{ov_privacy:deploy_env/<project>/<env>/password}}` or the role-specific `{{ov_privacy:deploy_env/<project_key>/<env>/<role>/password}}` form.
- Real passwords are resolved through ov_privacy and injected by `POST /api/secrets/inject` into dashboard memory only with local, token, and whitelist checks; the dashboard shows `****` by default, reveals through `POST /api/account/reveal`, and returns `need_reload` when not injected.
- If `login_user` is empty, password resolution returns `password_resolved=false` and `password=null` without fabricating a password.

## Reproduction Rule
- For bug reproduction needing an address, account, or password, query `query_env.py <project> <env>` or the dashboard `/api/state` first and use `frontend_url`, `backend_gateway`, and `login_user` from the panel.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "tool",
  "name": "deploy_env_skill",
  "source_extraction_id": "2a97f6b9799344b3b472a2421b10ed8d",
  "version": 1,
  "memory_type": "entities"
}
-->