# MSYS Windows Temp Paths
Temporary files shared between MSYS bash and Windows Python need Windows-style paths because `/tmp` resolves differently in the two environments.

## Problem
- On 2026-12-08, a JSON verification failed with `FileNotFoundError: [Errno 2] No such file or directory: '/tmp/cyb_sens_baseline.json'` (exit code 1).
- The MSYS shell had an empty `$TEMP`, and the file was not visible at `/tmp` or `C:/tmp` from Windows Python.
- The file was actually found at `C:\Users\ADMINI~1\AppData\Local\Temp/cyb_sens_baseline.json` (the Windows `%TEMP%` directory), confirmed by `ls` and a Python path check with exit code 0.

## Working Pattern
- Write shared artifacts to the Windows `%TEMP%` directory using the concrete resolved path rather than `/tmp`.
- Verify the concrete Windows temp path exists before retrying a command that reads the artifact.
- Single-case output written to `%TEMP%` was confirmed normal and complies with the artifact-outside-repo rule.

<!-- MEMORY_FIELDS
{
  "category": "technical_patterns",
  "name": "msys_temp_paths",
  "source_extraction_id": "9d2414c9ee3345438e6b8587d6630866",
  "version": 1,
  "memory_type": "entities"
}
-->