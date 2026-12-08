# upsert_env.py
A Python script in D:\repository\skills\deploy-env\upsert_env.py that idempotently writes deploy panel registry records in one transaction with a write lock.
## Constraints
- Allowed env values are local, dev, test, uat, and prod.
- Port values must be globally unique, excluding the same project and env on repeated upserts.
- secret_ref must be a {{ov_privacy:...}} placeholder; the script has no --password argument.
- It uses BEGIN IMMEDIATE for a single transaction and write lock.
## CLI
- Required arguments are --project and --env; --role accepts values such as admin, operator, or viewer.
- DB path comes from --db or DEPLOY_ENV_DB, allowing tests to target a temporary copy.
- It supports --project-display, --detail, --role-label, --username, --sort-order, --aliases, and generated flags for environment, account, and project fields.
- It maps --project to project_key and --project-display to the project display name.
## Behavior
- It upserts projects, env_registry rows, and env_accounts, then inserts a registry_upsert deploy_event.
- CLI output is JSON, with exit status 0 on success and 1 on failure.
- Validation can return missing project_key, bad env, bad port, empty role, and invalid placeholder errors.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "deployment_script",
  "name": "upsert_env_py",
  "source_extraction_id": "b33e1d4f9ab64555a891e7647b420398",
  "version": 1,
  "memory_type": "entities"
}
-->