# dashboard/api.py
A Python HTTP API for the deploy-env dashboard that serves registry state and accepts authenticated local POSTs for events, secrets, and registry upserts.
## Endpoints
- GET / serves dashboard/index.html; GET /api/state returns registry state, nginx three-state scan, health probes, and recent events.
- POST /api/event writes deploy_events and requires a local source plus an X-Auth-Token matching dashboard/.token.
- POST /api/secrets/inject accepts project_key, env, role, and password, and requires an existing env_accounts row.
- POST /api/account/reveal reads from the in-memory secret cache and returns need_reload when no injected value exists.
- POST /api/registry/upsert is accepted by the POST router.
## Configuration
- DB defaults to DEPLOY_ENV_DB or registry.sqlite under the skill root.
- The token file is dashboard/.token.
- nginx config directories are D:\nginx\conf\env-sites and D:\nginx\conf\sites-enabled.
- NGINX executable is D:\nginx\nginx.exe.
- Preferred dashboard ports are 18098 and fallback 18099, avoiding 8090-8110 site ports.
## Security
- POST requests are accepted only from 127.0.0.1 with a matching X-Auth-Token.
- The secret inject handler requires a non-empty string password and stores it in env_accounts and the in-memory cache.
- The reveal handler checks env_accounts first, then falls back to the in-memory cache.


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