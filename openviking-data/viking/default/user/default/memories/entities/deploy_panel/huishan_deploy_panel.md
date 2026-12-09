# Huishan Deploy Panel
The Huishan Phase II G deploy panel on port 18098 managed environment registration and credentials.

## Environment Registration
- Before 2026-11-24 the environment was unregistered and generic registry admin credentials were used; prod (5777, port_base 5773) and local (8119) were registered, then migrated to unique dev slot 8120.
- Username privacy reference was `{{ov_privacy:default:viking://~/privacy/credential/deploy_env-huishan-g-dev#/values/username}}`; credential reference `deploy_env-huishan-g-dev` was injected and reveal succeeded, but the panel still showed `listen_ports:[8119]` and health=down due to stale port cache.

## Scripts
- `gen_nginx_sites.ps1` would overwrite all projects and was not used; the sync-script null-index bug is recorded in "Deploy Panel".

<!-- MEMORY_FIELDS
{
  "category": "deploy_panel",
  "name": "huishan_deploy_panel",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 1,
  "memory_type": "entities"
}
-->