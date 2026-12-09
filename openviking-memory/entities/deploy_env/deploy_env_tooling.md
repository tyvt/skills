# deploy-env Tooling Notes
The deploy-env skill's scripts and registry are used to register projects and generate nginx site fragments on this Windows machine.

## Registry and queries
- `registry.sqlite` exists at both `D:/repository/skills/deploy-env/registry.sqlite` and `C:/Users/Administrator/.dsh/skills/deploy-env/registry.sqlite`.
- On 2026-12-09 `query_env.py` could not find the registered `suzhou-lease-h5/local` entry even though it was present in registry.sqlite; the lookup failure is a dashboard/API-layer issue, not missing registration.

## Fragment generation
- `gen_nginx_sites.ps1` writes `D:/nginx/conf/env-sites/*.conf` fragments named by the project's display_name (Chinese), not by the registry project key.
- `nginx -t` must run with prefix `D:/nginx` (config `D:/nginx/conf/nginx.conf`), otherwise nginx reports a CreateFile path error.

## nginx process behavior
- On Windows, starting nginx from the shell stays attached; the start command moved to background job `bash-17dedf0c736b454f`, and job_kill would terminate the nginx daemons in its process tree.

<!-- MEMORY_FIELDS
{
  "category": "deploy_env",
  "name": "deploy_env_tooling",
  "source_extraction_id": "2299892cd3154f37a0b41152e525e147",
  "version": 1,
  "memory_type": "entities"
}
-->