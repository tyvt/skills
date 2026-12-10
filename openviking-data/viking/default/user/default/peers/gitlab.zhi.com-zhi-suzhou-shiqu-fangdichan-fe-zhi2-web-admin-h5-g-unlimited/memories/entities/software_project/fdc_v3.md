# Suzhou Real Estate Monitoring V3（记录）
Suzhou Real Estate Monitoring V3 is the deployment project keyed `fdc-v3` and displayed as 苏州市房地产监测V3.

## Deployment
- The deploy registry marks `fdc-v3` as enabled and lists six environments.
- The environment index mapping is `local=0`, `dev=1`, `test=2`, `uat=3`, `prod=4`, with `port = port_base + env_index`.
- `fdc-v3` uses `port_base=8100`, so local, dev, test, uat, and prod map to ports 8100, 8101, 8102, 8103, and 8104.
- Prod uses frontend URL `http://localhost:8104`, backend gateway `http://127.0.0.1:8080`, and dist root `D:/repository/苏州市房地产监测V3/dist`.
- Local uses frontend URL `http://localhost:8100`, backend gateway `http://127.0.0.1:8080`, and dist root `D:/repository/苏州市房地产监测V3/dist`.

## Access and migration
- Both prod and local had empty `login_user` and empty `secret_ref`; the query reported `password_resolved=false`.
- Port 8098 was formerly `苏州市房地产监测V3/local` and was remapped to `fdc-v3/local-8098` while keeping the site.
- Passwords are not stored in the registry; secrets use placeholders such as `deploy_env/<project_key>/<env>/password` and are injected into memory through the secrets API.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "software_project",
  "name": "fdc_v3",
  "source_extraction_id": "b09cdb0b1f404a69a669f0989805d502",
  "version": 1,
  "memory_type": "entities"
}
-->