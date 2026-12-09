# Summary
On 2026-12-08, Maven builds failed because `com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT` and `com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT` were not downloaded for offline mode and were not found in nexus-zhi or nexus-zs at `http://nexus.zhi.com/repository/maven-public/` during an online build. The conclusion was that these SNAPSHOTs needed to be built or installed from same-repository submodules.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[ERROR] Failed to execute goal on project zhi2-maintenance-api: Could not resolve dependencies for project com.zhishu:zhi2-maintenance-api:jar:2.6.1-SNAPSHOT
[ERROR] dependency: com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT (provided)
[ERROR] 	Cannot access nexus-zhi (http://nexus.zhi.com/repository/maven-public/) in offline mode and the artifact com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT has not been downloaded from it before.
[ERROR] 	Cannot access nexus-zs (http://nexus.zhi.com/repository/maven-public/) in offline mode and the artifact com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT has not been downloaded from it before.
[ERROR] dependency: com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT (provided)
[ERROR] 	Cannot access nexus-zhi (http://nexus.zhi.com/repository/maven-public/) in offline mode and the artifact com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT has not been downloaded from it before.
[ERROR] 	Cannot access nexus-zs (http://nexus.zhi.com/repository/maven-public/) in offline mode and the artifact com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT has not been downloaded from it before.
[ERROR]
[ERROR] -> [Help 1]
[ERROR]

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 园区分支依赖的 `zhi2-property-api:2.6.1-SNAPSHOT` 和 `zhi2-external-api:2.6.1-SNAPSHOT` 本地没有，需要联网从 nexus 拉取。去掉 `-o` 离线参数：
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
started background job bash-aaddeafdb46f4e03 ("Build maintenance online to fetch dependencies")
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
[INFO] BUILD FAILURE
EXIT=1
=== errors ===
[ERROR] Failed to execute goal on project zhi2-maintenance-api: Could not resolve dependencies for project com.zhishu:zhi2-maintenance-api:jar:2.6.1-SNAPSHOT
[ERROR] dependency: com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT (provided)
[ERROR] 	Could not find artifact com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT in nexus-zhi (http://nexus.zhi.com/repository/maven-public/)
[ERROR] 	Could not find artifact com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT in nexus-zs (http://nexus.zhi.com/repository/maven-public/)
[ERROR] dependency: com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT (provided)
[ERROR] 	Could not find artifact com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT in nexus-zhi (http://nexus.zhi.com/repository/maven-public/)

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Nexus 上也没有这些 SNAPSHOT，它们只能从同仓子模块本地安装。因此必须先让 `zhi2-property-api` 能编译。检查 `be.core` 这个类的来源：

<!-- MEMORY_FIELDS
{
  "event_name": "snapshot_dependency_failure",
  "goal": "Diagnose dependency failure",
  "summary": "On 2026-12-08, Maven builds failed because `com.zhishu:zhi2-property-api:jar:2.6.1-SNAPSHOT` and `com.zhishu:zhi2-external-api:jar:2.6.1-SNAPSHOT` were not downloaded for offline mode and were not found in nexus-zhi or nexus-zs at `http://nexus.zhi.com/repository/maven-public/` during an online build. The conclusion was that these SNAPSHOTs needed to be built or installed from same-repository submodules.",
  "ranges": "1-20",
  "source_extraction_id": "4252a95ee8594ebfb71a4bd88c5d67a5",
  "version": 1,
  "memory_type": "events"
}
-->