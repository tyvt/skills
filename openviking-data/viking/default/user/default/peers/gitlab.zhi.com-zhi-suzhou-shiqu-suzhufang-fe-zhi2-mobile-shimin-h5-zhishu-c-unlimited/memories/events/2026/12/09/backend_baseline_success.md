# Summary
On 2026-12-09, the build-baseline-be backend job started at 09:13:11+08:00 and finished at 09:15:17+08:00 with BUILD SUCCESS, exit code 0, elapsed 127s, total time 02:04 min, and 1294 source files compiled.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [watchdog] build-baseline-be started at 2026-12-09T09:13:11.1435755+08:00 (pid=34456, log=D:\repository\苏住房后端\.task-state\build-baseline-be.log)
[watchdog 09:13:41] build-baseline-be running 30s
[watchdog 09:14:11] build-baseline-be running 61s
[watchdog 09:14:42] build-baseline-be running 91s
[watchdog 09:15:12] build-baseline-be running 121s
[INFO] Scanning for projects...
Downloading from nexus-zs: http://nexus.zhi.com/repository/maven-public/com/zhishu/zhi2-be-parent/2.5-SNAPSHOT/maven-metadata.xml
Progress (1): 597 B

Downloaded from nexus-zs: http://nexus.zhi.com/repository/maven-public/com/zhishu/zhi2-be-parent/2.5-SNAPSHOT/maven-metadata.xml (597 B at 7.5 kB/s)
[WARNING]
[WARNING] Some problems were encountered while building the effective model for com.zhishu:zhi2-autonomy-server:jar:2.5-SNAPSHOT
[WARNING] 'dependencies.dependency.(groupId:artifactId:type:classifier)' must be unique: org.liquibase:liquibase-core:jar -> duplicate declaration of version (?) @ line 172, column 21
[WARNING]
[WARNING] Some problems were encountered while building the effective model for com.zhishu:zhi2-credit-server:jar:2.5-SNAPSHOT
[WARNING] 'dependencies.dependency.(groupId:artifactId:type:classifier)' must be unique: com.dameng:DmJdbcDriver18:jar -> duplicate declaration of version (?) @ line 107, column 21
[WARNING]
[WARNING] Some problems were encountered while building the effective model for com.zhishu:zhi2-evaluation-server:jar:2.5-SNAPSHOT
[WARNING] 'dependencies.dependency.(groupId:artifactId:type:classifier)' must be unique: org.liquibase:liquibase-core:jar -> duplicate declaration of version (?) @ line 164, column 21
[WARNING]
[WARNING] Some problems were encountered while building the effective model for com.zhishu:zhi2-external-server:jar:2.5-SNAPSHOT
[WARNING] 'dependencies.dependency.(groupId:artifactId:type:classifier)' must be unique: com.zhishu:zhi2-autonomy-api:jar -> duplicate declaration of version ${project.version} @ line 144, column 21
[WARNING] 'dependencies.dependency.(groupId:artifactId:type:classifier)' must be unique: com.dameng:DmJdbcDriver18:jar -> duplicate declaration of version (?) @ line 157, column 21
[WARNING] 'dependencies.dependency.(groupId:artifactId:type:classifier)' must be unique: org.bouncycastle:bcprov-jdk15on:jar -> version 1.70 vs 1.64 @ line 270, column 21
[WARNING]
[WARNING] Some problems were encountered while building the effective model for com.zhishu:zhi2-maintenance-api:jar:2.5-SNAPSHOT
[WARNING] 'dependencyManagement.dependencies.dependency.(groupId:artifactId:type:classifier)' must be unique: com.zhishu:zhi2-property-api:jar -> duplicate declaration of version ${project.version} @ com.zhishu:zhi2-maintenance:2.5-SNAPSHOT, D:\repository\��ס�����\zhi2-maintenance\pom.xml, line 75, column 25
[WARNING]
[W

[...]

ompiler:3.8.1:compile (default-compile) @ service-expand-server ---
[INFO] Changes detected - recompiling the module!
[INFO] Compiling 1294 source files to D:\repository\��ס�����\service-expand\service-expand-server\target\classes
[INFO] /D:/repository/��ס�����/service-expand/service-expand-server/src/main/java/com/zhishu/transaction/commercialProject/service/impl/CommercialProjectServiceImpl.java: ĳЩ�����ļ�ʹ�û򸲸����ѹ�ʱ�� API��
[INFO] /D:/repository/��ס�����/service-expand/service-expand-server/src/main/java/com/zhishu/transaction/commercialProject/service/impl/CommercialProjectServiceImpl.java: �й���ϸ��Ϣ, ��ʹ�� -Xlint:deprecation ���±��롣
[INFO] /D:/repository/��ס�����/service-expand/service-expand-server/src/main/java/com/zhishu/transaction/commercialPriceLog/service/impl/CommercialPriceLogServiceImpl.java: ĳЩ�����ļ�ʹ����δ�����򲻰�ȫ�Ĳ�����
[INFO] /D:/repository/��ס�����/service-expand/service-expand-server/src/main/java/com/zhishu/transaction/commercialPriceLog/service/impl/CommercialPriceLogServiceImpl.java: �й���ϸ��Ϣ, ��ʹ�� -Xlint:unchecked ���±��롣
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary:
[INFO]
[INFO] common-utils 2.6.1-SNAPSHOT ........................ SUCCESS [ 13.167 s]
[INFO] common-framework 2.6.1-SNAPSHOT .................... SUCCESS [  0.002 s]
[INFO] common-framework-api 2.6.1-SNAPSHOT ................ SUCCESS [  5.309 s]
[INFO] zhi2-be-parent 2.5-SNAPSHOT ........................ SUCCESS [  0.001 s]
[INFO] zhi2-autonomy 2.5-SNAPSHOT ......................... SUCCESS [  0.000 s]
[INFO] zhi2-autonomy-api 2.5-SNAPSHOT ..................... SUCCESS [  1.924 s]
[INFO] zhi2-external 2.5-SNAPSHOT ......................... SUCCESS [  0.000 s]
[INFO] zhi2-external-api 2.5-SNAPSHOT ..................... SUCCESS [  6.704 s]
[INFO] data-property 2.6.1-SNAPSHOT ....................... SUCCESS [  0.001 s]
[INFO] data-property-api 2.6.1-SNAPSHOT ................... SUCCESS [  4.720 s]
[INFO] zhi2-property 2.5-SNAPSHOT ......................... SUCCESS [  0.001 s]
[INFO] zhi2-property-api 2.5-SNAPSHOT ..................... SUCCESS [ 59.966 s]
[INFO] service-expand 2.5-SNAPSHOT ........................ SUCCESS [  0.000 s]
[INFO] service-expand-api 2.5-SNAPSHOT .................... SUCCESS [  1.706 s]
[INFO] service-expand-server 2.5-SNAPSHOT ................. SUCCESS [ 30.195 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  02:04 min
[INFO] Finished at: 2026-12-09T09:15:17+08:00
[INFO] ------------------------------------------------------------------------
[watchdog 09:15:18] build-baseline-be done exitCode=0 elapsed=127s
[status: completed, exit code: 0]...

<!-- MEMORY_FIELDS
{
  "event_name": "backend_baseline_success",
  "goal": "Confirm backend baseline",
  "summary": "On 2026-12-09, the build-baseline-be backend job started at 09:13:11+08:00 and finished at 09:15:17+08:00 with BUILD SUCCESS, exit code 0, elapsed 127s, total time 02:04 min, and 1294 source files compiled.",
  "ranges": "0-42",
  "source_extraction_id": "06f1f9392ce54dce99628f61462b27ff",
  "version": 1,
  "memory_type": "events"
}
-->