# Summary
2026-12-11 的 hop14 在 JAVA_HOME=D:\sdk\apps\temurin21-jdk\current 下用系统 mvn 执行 mvn -pl zhi3-presale -am -DskipTests package（非 mvnw、不 clean）完成 JDK21 编译验证，结果 BUILD SUCCESS、exit0、4 个模块全 SUCCESS、耗时 24.6 秒，日志位于 $env:TEMP\cend-hop14-build.log。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...loginByTicket（异常 401）。
  - **JDK21 编译验证通过**：`JAVA_HOME=D:\sdk\apps\temurin21-jdk\current`，`mvn -pl zhi3-presale -am -DskipTests package`（不 clean，系统 mvn 非 mvnw）→ BUILD SUCCESS，exit0，4 模块全 SUCCESS，24.6s，日志 `$env:TEMP\cend-hop14-build.log`。
  - git status（后端 worktree）：M LeaseContractCendController.java + 前链脏文件4；?? CendLoginDto/CendLoginService/CendCaptchaVo
[token-guard] 结果已截断；logRef=127dc27c30dd4a36afe1cad3175aae0a，用 p0_log_read 窄读（2000字符/40行）。
...
**user [peer=D--repository----------H5]**: ...44: - 后端编译必须 JDK21 + 系统 mvn（非 mvnw）+ 不 clean：`JAVA_HOME=D:\sdk\apps\temurin21-jdk\current`，`mvn -pl zhi3-presale -am -DskipTests package`。...
...
**user [peer=D--repository----------H5]**: ...item4/前端新代码写完后若再动后端须重跑；纯前端改动不需重跑后端。
59: - 前端 UI 验证门：未进入可验证态；失败原因=前端登录页尚未实施。
60: - 历史失败原因（均非代码错误）：① JDK8 不支持 --release（用 JDK21）；...
...
**user [peer=D--repository----------H5]**: ...9: ---
10:
11: # C端登录链路与真实用户隔离（cend-login-realuser）
12:
13: ## 一、前因后果
14: C 端 `mine()` 在 `applicantUserId` 为 null 时不过滤，17 行无归属单据漏进列表；...

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录后端编译验证通过",
  "goal": "记录编译验证结果",
  "summary": "2026-12-11 的 hop14 在 JAVA_HOME=D:\\sdk\\apps\\temurin21-jdk\\current 下用系统 mvn 执行 mvn -pl zhi3-presale -am -DskipTests package（非 mvnw、不 clean）完成 JDK21 编译验证，结果 BUILD SUCCESS、exit0、4 个模块全 SUCCESS、耗时 24.6 秒，日志位于 $env:TEMP\\cend-hop14-build.log。",
  "ranges": "23-24,30,43,65",
  "source_extraction_id": "00fad1fdcfb44f689038cab0ff901751",
  "version": 1,
  "memory_type": "events"
}
-->