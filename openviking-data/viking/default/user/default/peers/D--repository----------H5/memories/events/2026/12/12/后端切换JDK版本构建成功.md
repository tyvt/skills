# Summary
2026-12-12 14:41，本地后端 Maven 构建 backend-build-hop8d 改用 JDK21（javac release 21 编译 263 个源文件）后成功，szfc-mgmt、common-utils、common-api、zhi3-presale 均 SUCCESS，BUILD SUCCESS，耗时约 33 秒。
# 2026-12-12 (Saturday) ChatLog:
**user [peer=D--repository----------H5]**: [watchdog] backend-build-hop8d started at 2026-12-12T14:40:41.9760855+08:00 (pid=29540, log=C:\Users\ADMINI~1\AppData\Local\Temp\lease-backend-build-hop8d.log)
[watchdog 14:41:12] backend-build-hop8d running 30s
[INFO] Scanning for projects...
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Build Order:
[INFO]
[INFO] szfc-mgmt                                                          [pom]
[INFO] common-utils                                                       [jar]
[INFO] common-api                                                         [jar]
[INFO] zhi3-presale                                                       [jar]
[INFO]
[INFO] ------------------------< com.zhishu:szfc-mgmt >------------------------
[INFO] Building szfc-mgmt 3.0.0                                           [1/4]
[INFO]   from pom.xml
[INFO] --------------------------------[ pom ]---------------------------------
[INFO]
[INFO] ----------------------< com.zhishu:common-utils >-----------------------
[INFO] Building common-utils 3.0.0-SNAPSHOT                               [2/4]
[INFO]   from common-utils\pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO]
[INFO] --- resources:3.3.1:resources (default-resources) @ common-utils ---
[INFO] Copying 0 resource from src\main\resources to target\classes
[INFO] Copying 5 resources from src\main\resources to target\classes
[INFO]
[INFO] --- compiler:3.11.0:compile (default-compile) @ common-utils ---
[INFO] Changes detected - recompiling the module! :source
[INFO] Compiling 263 source files with javac [debug release 21] to target\classes
[INFO] ��������·���з�����һ�����������������������
  ��ע������δ�����а�� javac ���ܻ������ע������
  �������ٰ�����ָ����һ���������� (-processor)��
  ��ָ��������·�� (--processor-path, --processor-module-path)��
  ����ʽ��������ע���� (-proc:only, -proc:full)��
  ��ʹ�� -Xlint:-options ���ش���Ϣ��
  ��ʹ�� -proc:none ������ע������
[WARNING] /D:/repository/�����з��ز����V3��˲ֿ�-wt-story1546-cend/common-utils/src/main/java/com/zhishu/common/mybatis/domain/BaseApprovalDO.java:[10,1] Generating equals/hashCode implementation but without a call to superclass, even though this class does not extend java.lang.Object. If this is intentional, add '@EqualsAndHashCode(callSuper=false)' to your type.
[WARNING] /D:/repository/�����з��ز����V3��˲ֿ�-wt-story1546-cend/common-utils/src/main/java/com/zhishu/common/core/loginInfo/AppLoginInfo.java:[11,1] Generating equals/hashCode implementation but without a call to superclass, even though this class does not extend java.lang.Object. If this is intentional, add '@EqualsAndHashCode(callSuper=false)' to your type.
[WARNING] /D:/repository/�����з��ز����V3��˲ֿ�-wt-story1546-cend/common-utils/src/main/java

[...]

@EqualsAndHashCode(callSuper=false)' to your type.
[INFO] /D:/repository/�����з��ز����V3��˲ֿ�-wt-story1546-cend/zhi3-presale/src/main/java/com/zhishu/presale/contract/houseInfo/controller/TContrHouseinfoController.java: ĳЩ�����ļ�ʹ�û򸲸����ѹ�ʱ�� API��
[INFO] /D:/repository/�����з��ز����V3��˲ֿ�-wt-story1546-cend/zhi3-presale/src/main/java/com/zhishu/presale/contract/houseInfo/controller/TContrHouseinfoController.java: �й���ϸ��Ϣ, ��ʹ�� -Xlint:deprecation ���±��롣
[INFO] /D:/repository/�����з��ز����V3��˲ֿ�-wt-story1546-cend/zhi3-presale/src/main/java/com/zhishu/presale/contract/houseInfo/controller/TContrHouseinfoController.java: ĳЩ�����ļ�ʹ����δ�����򲻰�ȫ�Ĳ�����
[INFO] /D:/repository/�����з��ز����V3��˲ֿ�-wt-story1546-cend/zhi3-presale/src/main/java/com/zhishu/presale/contract/houseInfo/controller/TContrHouseinfoController.java: �й���ϸ��Ϣ, ��ʹ�� -Xlint:unchecked ���±��롣
[INFO]
[INFO] --- resources:3.3.1:testResources (default-testResources) @ zhi3-presale ---
[INFO] skip non existing resourceDirectory D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\zhi3-presale\src\test\resources
[INFO]
[INFO] --- compiler:3.11.0:testCompile (default-testCompile) @ zhi3-presale ---
[INFO] No sources to compile
[INFO]
[INFO] --- surefire:3.1.2:test (default-test) @ zhi3-presale ---
[INFO] Tests are skipped.
[INFO]
[INFO] --- jar:2.4:jar (default-jar) @ zhi3-presale ---
[INFO] Building jar: D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar
[INFO]
[INFO] --- spring-boot:3.2.4:repackage (repackage) @ zhi3-presale ---
[INFO] Replacing main artifact D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
[INFO] The original artifact has been renamed to D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar.original
[INFO] ------------------------------------------------------------------------
[INFO] Reactor Summary:
[INFO]
[INFO] szfc-mgmt 3.0.0 .................................... SUCCESS [  0.004 s]
[INFO] common-utils 3.0.0-SNAPSHOT ........................ SUCCESS [ 10.112 s]
[INFO] common-api 3.0.0-SNAPSHOT .......................... SUCCESS [  7.654 s]
[INFO] zhi3-presale 3.0.0-SNAPSHOT ........................ SUCCESS [ 12.600 s]
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  30.921 s
[INFO] Finished at: 2026-12-12T14:41:14+08:00
[INFO] ------------------------------------------------------------------------
[watchdog 14:41:15] backend-build-hop8d done exitCode=0 elapsed=33s
[status: completed, exit code: 0]

(Omitted 51116 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-E61XIZ\session-5525a1a1341a\87df60da7afc-job_output.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=D--repository----------H5]**: Backend BUILD SUCCESS with JDK21. Now restart the backend (jar at `zhi3-presale/target`) and verify port 9213 is ready.

<!-- MEMORY_FIELDS
{
  "event_name": "后端切换JDK版本构建成功",
  "goal": "记录构建成功结果",
  "summary": "2026-12-12 14:41，本地后端 Maven 构建 backend-build-hop8d 改用 JDK21（javac release 21 编译 263 个源文件）后成功，szfc-mgmt、common-utils、common-api、zhi3-presale 均 SUCCESS，BUILD SUCCESS，耗时约 33 秒。",
  "ranges": "59-98",
  "source_extraction_id": "87a4d152f83a403496c4750052e2617e",
  "version": 1,
  "memory_type": "events"
}
-->