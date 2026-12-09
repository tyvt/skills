# Summary
On 2026-12-09, JDK21 java -jar started common-gateway on port 8080 (PID 29508) and zhi3-presale on port 9213 (initially PID 19240, later PID 21976) for the Suzhou real estate detection V3 backend; port 8080 answered with HTTP 404 while 9213 briefly returned 000 during a restart.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: bash-77e5a3cb623149dc [bash] running — 后台启动 gateway 8080（JDK21）
bash-bdc4791913ea4028 [bash] running — 后台启动 presale 9213（JDK21）
bash-4d9791a3931e4b89 [bash] completed — 后台构建 h5 使 env 生效
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== 8080 ===
HTTP=404
=== 9213 ===
HTTP=000
=== java procs ===
"D:\sdk\apps\temurin21-jdk\21.0.13-9.0\bin\java.exe" -jar common-gateway/target/common-gateway-3.0.0-SNAPSHOT.jar                                                                                                                                                                                                                                                                                                                                                                                                            29508      
"D:\sdk\apps\temurin21-jdk\21.0.13-9.0\bin\java.exe" -jar zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar                                                                                                                                                                                                                                                                                                                                                                                                                21976      

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "backend_services_started",
  "goal": "Start backend services",
  "summary": "On 2026-12-09, JDK21 java -jar started common-gateway on port 8080 (PID 29508) and zhi3-presale on port 9213 (initially PID 19240, later PID 21976) for the Suzhou real estate detection V3 backend; port 8080 answered with HTTP 404 while 9213 briefly returned 000 during a restart.",
  "ranges": "64,118-122",
  "source_extraction_id": "155970f26de044c0a0a267e9c72652e0",
  "version": 1,
  "memory_type": "events"
}
-->