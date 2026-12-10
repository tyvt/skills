# deploy-env skill（记录）
The deploy-env skill provides multi-environment deployment lookup and login by mapping one dist build to backend targets based on access port.

## Design
- One dist build switches API targets by access port; the frontend has no environment awareness.
- Switching environments requires only a port change, with no code change and no nginx restart.
- Projects and environments form a two-dimensional registry, and each project has an exclusive port segment.
- Port rule is `port = port_base + env_index`, with local=0, dev=1, test=2, uat=3, prod=4; portal base is 8090 and fdc-v3 base is 8100.

## Registry
- `registry.sqlite` has `projects`, `env_registry`, and `env_accounts` tables for project identity, environment details, and role accounts.
- `env_registry` has UNIQUE(project_key,env) and a unique port index; `env_accounts` has UNIQUE(project_key,env,role) and supports multiple roles per environment.
- Deduplicated entries include fdc-v3 with display name 苏州市房地产监测V3 and six environments; original 苏州市房地产监测V3/local on 8098 was moved to fdc-v3/local-8098 while keeping the site.
- 榆林G bug6220 was renamed to 榆林G with key yulin-g.
- Migration script `migrate_projects.py` is idempotent with backup and audit.

## Access
- Generated nginx fragments live in `D:\nginx\conf\env-sites\*.conf`; the top-level include is in `D:\nginx\conf\nginx.conf`, and archived fragments are in `D:\nginx\conf\sites-archive\`.
- Passwords are never stored in the registry: secret_ref holds placeholders such as `{{ov_privacy:deploy_env/<project>/<env>/password}}` or role-specific paths.
- Real passwords are resolved through ov_privacy and injected into dashboard memory via `POST /api/secrets/inject`; the dashboard masks them by default and reveals via `POST /api/account/reveal`, returning `need_reload` when not injected.
- Query with `C:\Program Files\Python310\python.exe D:\repository\skills\deploy-env\query_env.py <project> <env>` after setting `PYTHONIOENCODING=utf-8`; the script reads exact project/env rows, returns JSON error with exit code 1 when missing, and `resolve_password()` only derives the privacy path.
- For bug reproduction requiring address, account, or password, first query `query_env.py <project> <env>` or dashboard `/api/state`; do not guess addresses, accounts, or passwords.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "skill_tool",
  "name": "deploy_env_skill",
  "source_extraction_id": "7c6dbcb64bd34a33bb67c3aefe30289e",
  "version": 1,
  "memory_type": "entities"
}
-->