# Git worktree：陈旧判定、打包、热补与重启

## 1. 三组时间对照（先于重启）

```powershell
$base = '<worktree 根>'   # 现场替换
$mod  = '<模块路径>'      # 例 common-framework\common-framework-server 或 zhi3-presale

# 运行中 java：启动时间 + 完整命令行（重启原样用）
Get-CimInstance Win32_Process -Filter "Name='java.exe'" |
  Select-Object ProcessId, CreationDate, CommandLine | Format-List

$pid = (Get-NetTCPConnection -State Listen -LocalPort <port>).OwningProcess
Get-Process -Id $pid | Select-Object Id, StartTime, Path

# 产物时间
Get-ChildItem "$base\$mod\target\*.jar" | Select-Object FullName, Length, LastWriteTime
Get-ChildItem "$base\$mod\target\classes" -Recurse -Filter '<Controller>.class' |
  Select-Object FullName, LastWriteTime
javap -p -classpath "$base\$mod\target\classes" <FQCN>

# 源码提交时间
git -C $base log -n 20 --date=iso-strict --format='%h %ad %s' -- '<controller 源文件>'
git -C $base log -n 5 -S '<新方法名>' --format='%h %ad %s' -- '<controller 源文件>'
```

**判定表**（任一条成立 → 陈旧，需打包或热补并重启）：

| 比较 | 含义 |
|------|------|
| `Process.StartTime` < jar `LastWriteTime` | 进程跑的是旧包 |
| jar `LastWriteTime` < 相关 `git log` 时间 | 新代码未进产物 |
| `javap` / `jar tf` 无新方法 | 编译未进 jar/class |

旧 REST 200、新 REST 500 且服务已监听时，**优先按陈旧产物排查**，不要先把前端 JSON body 当首选假设；仅当时间线证明产物已新，才查业务日志 `Caused by`。

worktree 中 `.git` 为文件 → `git-commit-id` 读 HEAD 失败 → 打包须跳过（见下）。

## 2. 打包命令（PowerShell 参数数组）

裸字符串 `mvn ... -Dmaven.gitcommitid.skip=true` 会把 `.gitcommitid.skip=true` 拆成 lifecycle phase → `Unknown lifecycle phase ".gitcommitid.skip=true"`。

**正确**：每个 `-D` 单独引号，或用数组 splat：

```powershell
$env:JAVA_HOME = 'D:\sdk\apps\temurin21-jdk\current'   # 与 java -jar 同 major
$env:Path = "$env:JAVA_HOME\bin;" + $env:Path
mvn -v    # 确认 Maven 用的 JDK 版本

$mvn = 'D:\sdk\apps\maven\current\bin\mvn.cmd'
$args = @(
  '-f', "$base\<父或子 pom 路径>"
  '-pl', '<module>', '-am', 'package',
  '-DskipTests',
  '-Dmaven.gitcommitid.skip=true',
  '-Dgit.commit.id.skip=true'
)
& $mvn @args
```

单行替代（每个属性单独引号）：

```powershell
mvn -f "$base\zhi3-presale\pom.xml" package "-DskipTests" "-Dmaven.gitcommitid.skip=true" "-Dgit.commit.id.skip=true"
```

标准跳过：`-Dmaven.gitcommitid.skip=true` 与 `-Dgit.commit.id.skip=true`（不同插件版本读不同属性，两个都传）。

## 3. JDK 与 BuildInfoMojo

日志出现 `UnsupportedClassVersionError: org/springframework/boot/maven/BuildInfoMojo` 表示 **Maven 进程 JDK 低于** spring-boot-maven-plugin 所需版本。将 `JAVA_HOME` / `Path` 调到与现场 `java -jar` 一致的 JDK（例 21），再重跑 `package`。

## 4. jar 被占用

`Unable to rename ...jar.original` 或 `jar uf` / 覆盖 fat jar 时 `FileSystemException: ...正在使用`：

1. 从 `CommandLine` 定位 `java.exe ... -jar ...target\xxx.jar` 的 PID。
2. **记录完整 CommandLine**。
3. `Stop-Process -Id <pid> -Force`；`Start-Sleep 2`；确认 `Get-NetTCPConnection -State Listen` 端口已释放。
4. 再 `package` 或 `jar uf`。

## 5. 整包编译失败时的 jar uf 热补

`package` 因编译错误失败但 `target/classes` 已含新类（或仅改局部类已手工编译）时：

```powershell
$jar = "$base\$mod\target\<artifact>-SNAPSHOT.jar"
$classes = "$base\$mod\target\classes"
# 普通 jar：
jar uf $jar -C $classes .
# Spring Boot fat jar：将 .class 写入 BOOT-INF/classes/（按 jar 内布局；常见为 cd 到 classes 根后 uf 到 BOOT-INF/classes/ 下路径）
jar tf $jar | Select-String 'BOOT-INF/classes'
```

热补后 **必须** 用记录的命令行 `java -jar` 重启，核对 **新 PID** 与 **监听端口**，`Select-String` 日志 `Started .*Application`。

## 6. 重启后验证

```powershell
Get-CimInstance Win32_Process -Filter "Name='java.exe'" | Where-Object CommandLine -like '*<artifact>*'
Get-NetTCPConnection -State Listen | Where-Object OwningProcess -eq <新PID>
Select-String -Path <log> -Pattern 'Started .*Application'
jar tf $jar | Select-String '<新类或路径>'
```

业务接口：新路径应 200；若仍 500，回到 §1 重算时间线，勿无日期地重复重启。
