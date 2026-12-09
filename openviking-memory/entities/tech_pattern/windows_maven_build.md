# Windows Maven Build
On Windows, the estate-manage Java build requires a cmd wrapper because mvn is a .cmd shim, not a Unix executable.

## Failure Pattern
- On 2026-12-08, `nohup mvn ...` in `D:\repository\estate-manage` wrote to `maint-build.log` (95 bytes): "nohup: ignoring input" then "nohup: failed to run command 'mvn': %1 is not a valid Win32 application."
- No Maven/JVM process appeared in `jps` (only sun.tools.jps.Jps), confirming the build never started.

## Working Approach
- The Maven bin directory contained `mvn`, `mvn.cmd`, `mvnDebug`, `mvnDebug.cmd`, `mvnyjp`, and `m2.conf`; use `cmd /c` or a `.cmd` batch script (`maint-build.cmd`).
- A `cmd /c` echo test printed `HELLO_FROM_BATCH` with rc=0, confirming cmd execution works.
- Background job `bash-10370f6e813d4a3f` ("Run maintenance maven build in background") ran the build with log redirection to `task-state/maint-build.log`.

## Result
- On 2026-12-08T14:04:55+08:00, `BUILD SUCCESS` with `EXIT=0` and total time 25.648 s.
- Reactor modules all SUCCESS: common-utils, common-framework, common-framework-api, zhi2-external, zhi2-external-api, data-property, data-property-api, zhi2-maintenance, zhi2-maintenance-api, and zhi2-maintenance-server.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "windows_maven_build",
  "source_extraction_id": "ee1d50125ce847adb56f2a9d1c0c3a0e",
  "version": 1,
  "memory_type": "entities"
}
-->