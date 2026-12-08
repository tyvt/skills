# Deploy Env Query
Operational facts for the deploy-env skill's query_env.py in this environment.

## Query Usage
- query_env.py accepts only exact <project> <env> arguments; it has no --list flag and returns a usage error for unsupported flags.
- It reads only the registry and returns {"error": ...} with exit code 1 when no exact project and environment row is found.

## Environment
- The OPS shell is Bash, so PowerShell syntax such as $env: and & cannot be used; call Python directly.
- For bug reproduction, addresses and accounts must be queried from the deployment panel first, never guessed.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "tool_config",
  "name": "deploy_env_query",
  "source_extraction_id": "2cf39149aaa74997bd6117694e12c9f4",
  "version": 1,
  "memory_type": "entities"
}
-->