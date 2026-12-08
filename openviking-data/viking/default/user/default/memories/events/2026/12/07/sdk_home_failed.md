# Summary
On 2026-12-07, the hvigor release build failed twice with configuration error 00303217 because DEVECO_SDK_HOME was invalid; the assistant concluded that a Windows-format SDK path was needed.
# 2026-12-07 (Monday) ChatLog:
**user**: ...[39m
> hvigor [32mHvigor Daemon started in 392 ms[39m
> hvigor [91mERROR: [31m00303217 Configuration Error
[31mError Message: Invalid value of 'DEVECO_SDK_HOME' in the system environment path.
[31m
* Try the following:
  > Correct the value, run hvigorw --stop-daemon to stop the daemon process, and then try again.
[39m

[31m* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --debug option to get more log output.
[39m
> hvigor [91mERROR: BUILD FAILED in 1 s 353 ms [39m

0 task in total: 0 executed, 0 up-to-date.
EXIT=-1

[exit code: 0]
**assistant**: Root cause: missing `DEVECO_SDK_HOME` env var. Let me set it and rebuild.
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
started background job bash-5576f208483a485a ("Rebuild APP with DEVECO_SDK_HOME set")
**user**: [31m* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --debug option to get more log output.
[39m
> hvigor [91mERROR: BUILD FAILED in 1 s 294 ms [39m

0 task in total: 0 executed, 0 up-to-date.
EXIT=-1
[status: running]
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
> hvigor [32mhvigor client: Starting hvigor daemon.[39m
> hvigor [32mHvigor Daemon started in 408 ms[39m
> hvigor [91mERROR: [31m00303217 Configuration Error
[31mError Message: Invalid value of 'DEVECO_SDK_HOME' in the system environment path.
[31m
* Try the following:
  > Correct the value, run hvigorw --stop-daemon to stop the daemon process, and then try again.
[39m

[31m* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --debug option to get more log output.
[39m
> hvigor [91mERROR: BUILD FAILED in 1 s 294 ms [39m

0 task in total: 0 executed, 0 up-to-date.
EXIT=-1

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "sdk_home_failed",
  "goal": "Resolve SDK path error",
  "summary": "On 2026-12-07, the hvigor release build failed twice with configuration error 00303217 because DEVECO_SDK_HOME was invalid; the assistant concluded that a Windows-format SDK path was needed.",
  "ranges": "30-46",
  "source_extraction_id": "f225ec2e3ae845a6afe93b4497749133",
  "version": 1,
  "memory_type": "events"
}
-->