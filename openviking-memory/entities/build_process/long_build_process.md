# Long Build Process
Long builds in Huishan Phase II G require background execution and watchdog polling.

## Verification Status
- Builds over 30 seconds must run in the background with task-watchdog polling.
- As of 2026-12-09, `npm run build` verification for task 3229 started in background job `bash-a961f7b17a8b4130` and was still running in the observed logs.

<!-- MEMORY_FIELDS
{
  "category": "build_process",
  "name": "long_build_process",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 1,
  "memory_type": "entities"
}
-->