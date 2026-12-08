# Summary
On 2026-12-07, the release build still failed at SignHap with error 00303116 after .sign\sign-config.json5 was removed and the directory was empty; the assistant concluded DevEco required encrypted signing passwords of at least 32 characters and began investigating the encryption method.
# 2026-12-07 (Monday) ChatLog:
**user**: > hvigor [33mWARN: A configuration with the same name 'default' exists in sign-config.json5. The configuration in sign-config.json5 takes precedence.[39m
> hvigor [91mERROR: Failed :entry:default@SignHap... [39m
> hvigor [91mERROR: [31m00303116 Configuration Error
[31mError Message: The length of the storePassword or keyPassword field in the signature configuration is less than 32. At file: D:\repository\suxiaofu\.sign\sign-config.json5
[31m
* Try the following:
  > Re-execute sign your app/atomic service automatically：clear the signingConfigs field in the D:\repository\suxiaofu\.sign\sign-config.json5 file and go to Project Structure > Project > Signing Configs and apply the signature material
  > Verify if signingConfigs is overridden in the project-level and module-level hvigorfile.ts. If so, use the error message to ensure the configuration is correct.
[39m

[31m* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --debug option to get more log output.
[39m
> hvigor [91mERROR: BUILD FAILED in 117 ms [39m

32 tasks in total: 14 executed, 18 up-to-date
EXIT=-1
[status: completed, exit code: 0]
**assistant**: The `.sign/sign-config.json5` file requires DevEco-encrypted passwords (≥32 chars); plain passwords aren't accepted there. Since I have a backup, I'll remove this stale auto-sign file so the correct `build-profile.json5` config takes effect.
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
started background job bash-d7016023ceca4fb2 ("Rebuild APP after removing stale sign config")
**user**: removed stale sign-config (backup exists at /tmp/suxiaofu-build-backup/sign-config.json5.bak)
> hvigor [32mFinished :entry:default@PackingCheck... after 2 ms [39m
> hvigor [91mERROR: Failed :entry:default@SignHap... [39m
> hvigor [91mERROR: [31m00303116 Configuration Error
[31mError Message: The length of the storePassword or keyPassword field in the signature configuration is less than 32. At file: D:\repository\suxiaofu\.sign\sign-config.json5
[31m
* Try the following:
  > Re-execute sign your app/atomic service automatically：clear the signingConfigs field in the D:\repository\suxiaofu\.sign\sign-config.json5 file and go to Project Structure > Project > Signing Configs and apply the signature material
  > Verify if signingConfigs is overridden in the project-level and module-level hvigorfile.ts. If so, use the error message to ensure the configuration is correct.
[39m

[31m* Try:
> Run with --stacktrace option to get the stack trace.
> Run with --debug option to get more log output.
[39m
> hvigor [91mERROR: BUILD FAILED in 113 ms [39m

32 tasks in total: 14 executed, 18 up-to-date
EXIT=-1
[status: completed, exit code: 0]
**assistant**: The stale file was recreated by hvigor's auto-sign with plaintext passwords, which DevEco rejects (<32 chars — it expects encrypted form). Let me check the file state and find how DevEco encrypts signing passwords.
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
===== sign-config state =====
total 8
drwxrwxrwx 1 Administrators None 4096 Dec  7 11:54 .
drwxrwxrwx 1 Administrators None 4096 Dec  7 11:48 ..
===== encrypt helpers in hvigor plugin =====

[exit code: 0]
**assistant**: The `.sign/` dir is now empty, so the <32 error comes from `build-profile.json5`'s plaintext password — DevEco requires **encrypted** passwords in signing configs. Let me locate the encryption mechanism.
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
D:/DevEco Studio/tools/hvigor/hvigor-ohos-plugin/node_modules/@ohos/hvigor-logger/res/error/hvigor-ohos-plugin.json
D:/DevEco Studio/tools/hvigor/hvigor/node_modules/@ohos/hvigor-logger/res/error/hvigor-ohos-plugin.json
===== jars/libs =====
D:/DevEco Studio/tools/hvigor/hvigor/lib/hvigor-java-daemon.jar
===== web known? checking local docs =====

[still running after 120000ms; moved to background job bash-0d7744aff4344b5b ("Search hvigor tools for password encryption code")]
Collect output with job_output, or stop the command with job_kill. job_kill terminates the whole process tree, including daemons this command started and left attached to it (an adb server, a dev-server watcher); stop such daemons on their own channel first, or start them detached, so a job kill cannot reach them. Daemon-like or long-lived work belongs in run_in_background from the start.
**assistant**: The recursive search over the whole DevEco Studio dir is too slow. Let me kill it and check the error code definition, then decide the encryption approach.
**user**: requested cancellation of job bash-0d7744aff4344b5b
**assistant**: The <32-char check means DevEco requires **encrypted** passwords (`0000001B...` format), not plaintext. Let me check memory and the web for the encryption method.

<!-- MEMORY_FIELDS
{
  "event_name": "sign_password_blocked",
  "goal": "Investigate encrypted passwords",
  "summary": "On 2026-12-07, the release build still failed at SignHap with error 00303116 after .sign\\sign-config.json5 was removed and the directory was empty; the assistant concluded DevEco required encrypted signing passwords of at least 32 characters and began investigating the encryption method.",
  "ranges": "111-142",
  "source_extraction_id": "f225ec2e3ae845a6afe93b4497749133",
  "version": 1,
  "memory_type": "events"
}
-->