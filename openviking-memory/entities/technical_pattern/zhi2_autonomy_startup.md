# zhi2-autonomy Local Nacos Startup
Playbook for starting zhi2-autonomy locally on port 9606 and registering it to nacos namespace wuxi-xishan-benefit for user testing.
## Required Flags
- Must pass -Dfile.encoding=UTF-8, or nacos Chinese config raises MalformedInputException and all config loads empty.
- Must pass nacos credentials via --spring.cloud.nacos.username/password, or 403 makes config load empty.
- Must explicitly set both config and discovery namespace=wuxi-xishan-benefit.
- Must explicitly pass --jpush.app-key and --jpush.master-secret.
## Redis Constraints
- Do not modify local redis for local startup: no hosts entry and no netsh portproxy forwarding; user explicitly said local startup needs no local redis changes.
- The nacos shared-redis.yml in wuxi-xishan-benefit controls redis host/port/password; local CLI, JVM, and JSON overrides are suppressed by nacos shared-configs.
## Known Pitfalls
- Killing processes in MSYS: taskkill //PID is mis-escaped; use powershell -NoProfile -Command "Stop-Process -Id <pid> -Force".
- Token 401 shapes: no token = token cannot be empty; fake token = 500; session key absent from server Redis = invalid token.
- The decision-range self-check fallback code was already shipped and pushed; do not redo it.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "zhi2_autonomy_startup",
  "source_extraction_id": "7377997352ab4d3ab84153c91f4d2a10",
  "version": 1,
  "memory_type": "entities"
}
-->