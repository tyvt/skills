---
name: maven-local-backend-classpath-boot
version: 2
description: Isolates and starts a Maven multi-module Spring Boot backend on Windows with dependency-built classpath, hard-linked jar wildcards, log-and-HTTP readiness checks, and worktree-safe repackage or jar uf hot-patch when booting locally, fixing ClassNotFound on 19211, or refreshing a running fat jar.
whenToUse: Windows local debug of multi-module Spring Boot backends (400+ jars), port isolation, appendix/API proof, git worktree package failures, PowerShell -D splitting, JDK mismatch on spring-boot-maven-plugin, or fat jar locked during repackage.
---

# Maven 本地后端隔离启动（Windows classpath）

## Steps

1. **固定路径与模块**（按现场替换）：`$base` 仓库根；启动模块例 `common-framework\common-framework-server`；主类 `com.zhishu.CommonFrameworkApplication`。仅 **3 个** `target\classes`：`common-framework-server`、`common-framework-api`、`common-utils`。

2. **生成精确 runtime classpath（落盘复用）**：
   ```powershell
   $mod = Join-Path $base 'common-framework\common-framework-server'
   $out = Join-Path $env:TEMP 'cf-deps.txt'
   Push-Location $mod
   mvn -q -o dependency:build-classpath "-Dmaven.repo.local=D:\maven-repo" "-Dmdep.outputFile=$out" -DincludeScope=runtime
   Pop-Location
   ```
   以清单条数为准；禁止整仓 `.m2` 灌入 classpath。

3. **硬链接 jar + 通配符 classpath**（**等效于** 为 `Start-Process` 规避 30KB 级 `-cp`；本机实证优于 `java @argfile` 与 `CLASSPATH`）：
   ```powershell
   $libs = Join-Path $env:TEMP 'cf-libs'
   if (Test-Path $libs) { Remove-Item $libs -Recurse -Force }
   New-Item -ItemType Directory -Path $libs | Out-Null
   $deps = (Get-Content $out -Raw).Trim() -split ';' | Where-Object { $_ -and (Test-Path $_) }
   foreach ($jar in $deps) {
     $dest = Join-Path $libs (Split-Path $jar -Leaf)
     if (-not (Test-Path $dest)) { try { New-Item -ItemType HardLink -Path $dest -Target $jar | Out-Null } catch { Copy-Item $jar $dest } }
   }
   $cp = @(
     (Join-Path $base 'common-framework\common-framework-server\target\classes'),
     (Join-Path $base 'common-framework\common-framework-api\target\classes'),
     (Join-Path $base 'common-framework\common-utils\target\classes'),
     (Join-Path $libs '*')
   ) -join ';'
   ```
   细节见 [references/windows-classpath-pitfalls.md](references/windows-classpath-pitfalls.md)。

4. **隔离启动**：`$java` 与运行 jar 同 major JDK；`-cp $cp` 经 `Start-Process -ArgumentList` 传入；日志 `%TEMP%\cf-boot.log` / `cf-boot.err`；就绪前查 `Started .*Application`。

5. **`/api` 前缀**：先对比 `:port/v2.0/...` 与 `:port/api/v2.0/...`；见 [references/api-prefix-proxy.md](references/api-prefix-proxy.md)。

6. **Worktree：新接口 500、旧路径 200** — **先取证，默认陈旧产物，不先怀疑前端 payload**。
   - 三组时间：进程 `StartTime`（或 `CreationDate`）、`target\*.jar` / 目标 `.class` 的 `LastWriteTime`、该方法相关 `git log` 提交时间（至少对照其中两项，三项更佳）。
   - **陈旧**（任一条）：`StartTime` < jar `LastWriteTime`；jar `LastWriteTime` < 相关提交时间；`javap` / `jar tf BOOT-INF/classes/...` 缺新方法。
   - 陈旧则停占用进程 → **参数数组** `package`（跳过 git-commit-id）→ 原 `CommandLine` 重启 → 新 PID、监听端口、`Started ...`。
   - 打包/热补/JDK/占用恢复链见 [references/worktree-package-restart.md](references/worktree-package-restart.md)。

## Pitfalls

| 现象 | 处理 |
|------|------|
| `Unknown lifecycle phase .gitcommitid.skip=true` | 每个 `-D` 单独引号或 `& $mvn @('-pl',...,'-Dmaven.gitcommitid.skip=true')` |
| `UnsupportedClassVersionError: BuildInfoMojo` | `JAVA_HOME` / `Path` 切到与 `java -jar` **同版本** JDK，再 `mvn -v` |
| repackage / `jar uf` 报 jar 占用 | 按端口找 PID，`Stop-Process -Force`，确认端口释放后再写 jar |
| 整包 `package` 编译失败但有新 `target/classes` | `jar uf <fat.jar> -C target/classes .`（Spring Boot 需路径在 `BOOT-INF/classes`，按现场 jar 结构调整），再 `java -jar` 重启 |
| `@argfile` / `CLASSPATH` 截断 | 改步骤 3 硬链接 + `cf-libs\*`；pathing jar `invalid header field` 同样改硬链接 |
| `/api` 404、`/v2.0` 200 | 代理 strip `/api`，勿盲加 context-path |

## Verification

- **启动**：监听 `--server.port`；日志 `Started .*Application`；验收 HTTP 200 并记 `data.Count`。
- **Worktree 重启**：`Get-NetTCPConnection` 对应**新 PID**；`Select-String` 启动日志；`jar tf` / `javap` 含新方法。
- **失败**：保留 mvn/启动日志，从 `Caused by` 定位，禁止无日志盲启。
