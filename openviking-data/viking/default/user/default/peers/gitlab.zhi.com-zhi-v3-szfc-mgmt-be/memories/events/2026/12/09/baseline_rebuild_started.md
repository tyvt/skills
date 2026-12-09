# Summary
On 2026-12-09, after locating JDK 17 at D:\sdk\apps\temurin17-jdk\17.0.20-101, JAVA_HOME was switched from JDK 8 and a background Maven rebuild of zhi3-presale was started to establish a baseline compile before continuing work.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== JAVA_HOME ===
D:\sdk\apps\temurin8-jdk\current
=== java -version ===
openjdk version "1.8.0_504"
OpenJDK Runtime Environment (Temurin)(build 1.8.0_504-b01)
OpenJDK 64-Bit Server VM (Temurin)(build 25.504-b01, mixed mode)
=== JDK candidates ===
D:\jdk-sdk

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
=== D:/jdk-sdk ===
D:\jdk-sdk\build-logs\
D:\jdk-sdk\run-logs\
=== java.exe under D:/sdk/apps ===
D:\sdk\apps\temurin17-jdk
D:\sdk\apps\temurin17-jdk
D:\sdk\apps\temurin21-jdk
D:\sdk\apps\temurin21-jdk
D:\sdk\apps\temurin8-jdk
=== find java 17 ===
D:/sdk/apps/temurin17-jdk/17.0.20-101/release -> JAVA_VERSION="17.0.20.1"
D:/sdk/apps/temurin21-jdk/21.0.13-9.0/release -> JAVA_VERSION="21.0.13"
D:/sdk/apps/temurin8-jdk/8.0.504-1/release -> JAVA_VERSION="1.8.0_504"

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 找到 JDK 17（`D:\sdk\apps\temurin17-jdk\17.0.20-101`）。用 JAVA_HOME 切到 17 重跑编译，后台落日志。这是验证门禁要求的基线编译。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
started background job bash-378612ed80984e9a ("用 JDK17 后台重跑 zhi3-presale 编译")

<!-- MEMORY_FIELDS
{
  "event_name": "baseline_rebuild_started",
  "goal": "Rerun baseline build",
  "summary": "On 2026-12-09, after locating JDK 17 at D:\\sdk\\apps\\temurin17-jdk\\17.0.20-101, JAVA_HOME was switched from JDK 8 and a background Maven rebuild of zhi3-presale was started to establish a baseline compile before continuing work.",
  "ranges": "101-110",
  "source_extraction_id": "c8961390346c4cf0ba3dbad1bcf59871",
  "version": 1,
  "memory_type": "events"
}
-->