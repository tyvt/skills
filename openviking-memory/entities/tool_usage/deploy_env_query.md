# 摘要
# Deploy Env Query
Operational facts for the deploy-env skill's query_env.py in this environment.

## Query Usage
- `query_env.py` accepts only exact `<project> <env>` arguments; it has no `--list` flag and returns a usage error for unsupported flags.
- It reads only the registry and returns `{"error": ...}` with exit code 1 when no exact project and environment row is found.

## Environment
- The OPS shell is Bash, so PowerShell syntax such as `$env:` and `&` cannot be used; call Python directly.
- For bug reproduction, addresses and accounts must be queried from the deployment panel first, never guessed.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tool_usage",
  "name": "deploy_env_query",
  "source_extraction_id": "fc2a4516bbdd4beebb4baefe9428e670",
  "version": 1,
  "memory_type": "entities"
}
-->