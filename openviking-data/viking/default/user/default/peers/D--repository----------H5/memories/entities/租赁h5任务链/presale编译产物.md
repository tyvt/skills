# zhi3-presale 编译产物
Story1546 C 端登录后端 worktree 的 zhi3-presale jar、编译结果与服务进程状态，2026-12-11 查证。

## 构建结果
- hop14 JDK21 编译通过：JAVA_HOME=D:/sdk/apps/temurin21-jdk/current，系统 mvn（非 mvnw、不 clean）执行 `mvn -pl zhi3-presale -am -DskipTests package` BUILD SUCCESS/exit0/4 模块 SUCCESS/24.6s；日志 `$env:TEMP\cend-hop14-build.log`。

## 构建坑
- 默认 mvn JAVA_HOME 指向 JDK8（1.8.0_504），javac 不支持 `--release` 报「无效的目标: --release」，勿用 JDK8。
- clean 因 target jar 占用删除失败（外壳 exit0、内部 MVN_EXIT=1，非代码错误），固定不 clean 直编；`./mvnw.cmd` 不存在。

## 产物与进程
- jar `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar` 319860558 字节、写入 2026/12/11 14:36:33；进程 32280=`D:\sdk\apps\temurin21-jdk\21.0.13-9.0\bin\java.exe`（14:37:54）。
- 2026-12-11 10:31 查询到 PID 21204=`D:\sdk\apps\temurin21-jdk\current\bin\java.exe`，命令行 `-jar D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar`，表示 zhi3-presale 后端进程存活。
- hop10 已停掉 zhi3-presale 服务（PID 32280，原 Jar 占用者）；如需实机跑须重新 `java -jar .../zhi3-presale-3.0.0-SNAPSHOT.jar`（JDK21）；PID 6660 是 `C:\Users\Administrator\.dbx\agents\jre-21\bin\java.exe` dbx agent dameng JRE，勿动。
- 2026-12-11 10:31 查询到 PID 24252=`C:\Users\Administrator\.dbx\agents\jre-21\bin\java.exe`，命令行含 `-XX:+IgnoreUnrecognizedVMOptions`、`-Dfile.encoding=UTF-8`、`-Dsun.stdout.encoding=UTF-8`、`-Dsun.stderr.encoding=UTF-8`、`-Djava.net.useSystemProxies=false`、`-Dhttp.proxyHost=`、`-Dhttps.proxyHost=`、`-DsocksProxyHost=`、`-Doracle.net.disableOob=true`、`-Doracle.jdbc.javaNetNio=false`、`--add-opens=java.base/java.net=ALL-UNNAMED`、`--add-opens=java.sql/java.sql=ALL-UNNAMED`、`-XX:TieredStopAtLevel=1`、`-XX:+UseSerialGC`，加载 `C:\Users\Administrator\.dbx\agents\drivers\dameng\agent.jar`，属 dbx agent dameng JRE，勿动。
- hop10 日志 `C:/Users/ADMINI~1/AppData/Local/Temp/mvn-cend-hop10-jdk21-20261211.log`；hop9 日志 `C:\Users\ADMINI~1\AppData\Local\Temp\mvn-cend-hop9-jdk21-20261211.log`。

<!-- MEMORY_FIELDS
{
  "category": "租赁H5任务链",
  "name": "presale编译产物",
  "source_extraction_id": "85a0932094a54e30b57c7c615e07558e",
  "peer_id": "D--repository----------H5",
  "version": 2,
  "memory_type": "entities"
}
-->