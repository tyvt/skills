# gen_nginx_sites.ps1
PowerShell script that generates nginx site snippets for each project/environment from the deploy registry.

## Purpose
- Reads env_registry from D:\repository\skills\deploy-env\registry.sqlite and writes one .conf per enabled project/environment into D:\nginx\conf\env-sites.
- Skips rows whose status is not `enabled` and rows with an empty backend gateway.
- Uses the `portal` API proxy template only for project `portal`; all other projects use the `fdc` template.

## Requirements
- Must be run with PowerShell 7 (pwsh), available at C:/Program Files/PowerShell/7/pwsh.exe version 7.6.9.
- PowerShell 5.1 reads the no-BOM UTF-8 file as GBK, garbling Chinese comments and corrupting here-strings, which causes parse errors.
- Generates conf filenames as <project>-<env>.conf and removes old *.conf files before regenerating.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "tool",
  "name": "gen_nginx_sites",
  "source_extraction_id": "752720d57d624a019a1b2f92abcf25ba",
  "version": 1,
  "memory_type": "entities"
}
-->