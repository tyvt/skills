# Summary
On 2026-12-09, after waiting during startup, the zhi3-presale service on port 9213 returned HTTP 400 when launched with Temurin 21 JDK from the Suzhou real estate detection V3 backend repository; the jar check exited with code 0.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== 9213 after wait ===
HTTP=400
=== proc ===
"D:\sdk\apps\temurin21-jdk\21.0.13-9.0\bin\java.exe" -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar                                                                                                                                                                                                                                                                                                                                                                                                                21976      

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "presale_service_check",
  "goal": "Verify presale startup response",
  "summary": "On 2026-12-09, after waiting during startup, the zhi3-presale service on port 9213 returned HTTP 400 when launched with Temurin 21 JDK from the Suzhou real estate detection V3 backend repository; the jar check exited with code 0.",
  "ranges": "0-2",
  "source_extraction_id": "0a9cbdf9ae3c4b50a38cafe9768188ce",
  "version": 1,
  "memory_type": "events"
}
-->