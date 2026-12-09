# Nginx Conf Generator
The deploy-env nginx conf generator rebuilds all site configurations from registry.sqlite and must be run with PowerShell 7.

## Configuration Workflow
- The generator wipes all `*.conf` files and regenerates them from `registry.sqlite`, deleting any conf absent from the registry (line 119); a hand-written dev conf would be wiped.
- The durable way to add an environment site is a registry upsert, not a hand-written conf or a generator source edit.
- The default `fdcApi` template already produces the identity (no-op) rewrite for every non-local suzhufang-g environment; only `suzhufang-g/local` uses the strip-rewrite branch (lines 130-132), all others use identity rewrite (lines 64-84).
- The handoff item to add a "gen_nginx_sites.ps1 targeted branch to prevent overwrite" was confirmed unnecessary; no generator source was changed.
- A full regeneration produces one conf per enabled registry row (31 confs generated, versus 18 previously present on disk).

## Runtime Requirement
- Under PowerShell 5.1, the generator fails at parse time with garbled Chinese because UTF-8-no-BOM files are read as GBK, breaking here-strings; parse errors mean nothing executes and confs stay intact.
- Run the generator with `pwsh` (PowerShell 7, UTF-8 default) to succeed.

## Dev Site Landing
- On 2026-12-02, `suzhufang-g/dev` was upserted to port 8166 pointing at the dev gateway (172.10.1.1:8080), and `suzhufang-g-dev.conf` was regenerated with identity rewrite and listen 8166.
- After regeneration, `nginx -t` passed, nginx was hot-reloaded, and 8166 was LISTENING; local/test confs stayed intact and the local strip-rewrite of `/v2.0` survived.
- A diagnostic curl through 8166 to visitLog with the `/api` prefix returned 200 `{"uv":"0","pv":"1"}` with x-proxy set to the dev gateway (172.10.1.1:8080).
- The landing plan `D:/plan/苏住房防汛C端/session-67b39b48b147.md` passed review (88/100, 0 P0 blockers) and was user-confirmed; the handoff doc is `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop5-20261202-1632.md`.


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "nginx_conf_generator",
  "source_extraction_id": "1fc54c344e0547b3ade7c302d36e7d0e",
  "version": 1,
  "memory_type": "entities"
}
-->