# OpenViking Server（记录）
OpenViking Server is a daemon that exposes MCP tool interfaces, including rule_search, and the DSH memory plugin calls it through /mcp passthrough.

## Role and architecture
- Exposes MCP tools as a daemon; the DSH MCP proxy (mcp-proxy.mjs) purely passes through OPENVIKING_MCP_URL.
- dsh-memory-plugin 0.5.33 only proxies; the available tool list is determined by the server build.
- After a server upgrade, the tool list resynchronizes automatically; no plugin release is required.
- Startup chain: line 22 of start-server.bat calls start-server-bat-hidden.vbs through wscript.exe (window style 0) to launch hidden; from 2026-11-24 the entire launch has no cmd window.

## Installation and configuration
- Server executable: C:\Program Files\Python310\Scripts\openviking-server.exe (Python package openviking); CLI executable: C:\Program Files\Python310\Scripts\ov.exe.
- Default local server endpoint: http://127.0.0.1:1933; config home reported as ~/.
- Config file: C:\Users\Administrator\.openviking\ov.conf; server-level settings must be placed under the server section.
- Data directory: ~/.openviking/data, including memory/rule/context vector stores and the usage_audit database.
- rule_search requires the server build to advertise it on /mcp; 0.5.3 lacked it, 0.5.5 defines it at mcp_endpoint.py:814, and the server was upgraded from 0.5.3 to 0.5.5 on 2026-11-14.

## Known issues and fixes
- Public 0.5.x usage_audit SQLite schema is v5; if the on-disk audit database is already v6, startup is refused.
- Fix: set observability.usage_audit.enabled=false under the server section in ov.conf; this disables only usage-audit telemetry and leaves memory/rule data untouched.

## Retrieval helpfulness telemetry
- 于 2026-11-27 the v6 to v7 migration completed: `_schema_meta.version=7`, a `retrieval_help_audit` table was added with 10 columns including uri/score/adopted/reworked, and old data was not reset (request_audit had 2311 rows).
- HTTP `POST /api/v1/search/search` (not `/api/v1/search`) triggers auditing: the search handler writes `request.state.retrieval_result_uris/scores`, middleware persists them, and a probe wrote 3 rows (request_id + viking:// URI + score≈0.82).
- MCP tool calls go through the `src.jsonbridge` process and do not traverse the patched HTTP audit chain, so they do not emit telemetry.
- Six telemetry patch files were committed as `4d4bc2af` and pushed to origin/main on 2026-11-27; the push first failed because github.com DNS was hijacked to 57.155.223.240 and later succeeded after network recovery. The service returned HTTP 200 from `/health`, ran v0.5.5, and had a single instance on port 1933.
- Pending: the plugin adopted/reworked reporting loop is unfinished; server projection hardcodes 0, there is no signal ingestion path, and a new plan (server endpoint + plugin reporting + idempotency) with manual confirmation was handed off at hop3.


<!-- MEMORY_FIELDS
{
  "category": "openviking_system",
  "name": "openviking_server",
  "source_extraction_id": "9e7049504be64603958a100afcd2d5a7",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->