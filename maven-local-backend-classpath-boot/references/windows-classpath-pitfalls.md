# Windows 长 classpath 陷阱（本机实证）

## 不要用的两条路

### 1. `java @argfile` 传整段 `-cp`

- 在 UTF-8 无 BOM 的 argfile 中，**引号内的反斜杠路径**会把 `\r` 当作转义 → `D:\repository` 在解析时折断 → `java.class.path` 只剩 `D:`。
- 即便改为前斜杠，**引号内的分号 `;`** 仍会被 argfile 当成分隔符 → 只保留 classpath 第一段。
- 诊断：用 `-XshowSettings:properties -version` 打印 `java.class.path`，若长度远小于 `cf-deps.txt` 应放弃 argfile。

### 2. `CLASSPATH` 环境变量 + 通配符目录

- 与命令行类似，带 `;` 的长 `CLASSPATH` 在本机表现为 **只加载第一段**（例仅 `common-framework-server\target\classes`），`cf-libs\*` 不生效。

## 推荐等价方案（满足「不把 30KB -cp 塞进 Start-Process」）

1. `mvn dependency:build-classpath` 落盘 `cf-deps.txt`。
2. 将清单中 jar **硬链接**到 `%TEMP%\cf-libs`（重名 jar 需处理冲突；现场以 dependency 清单为准通常无重名）。
3. `-cp` = 三个 `target\classes` + `cf-libs\*`（典型总长度约 200–400 字符，可直接 `Start-Process -ArgumentList @('-cp',$cp,...)`）。

## pathing jar（备选，易踩坑）

- 用于命令行仍过长且无法使用硬链接目录时。
- manifest `Class-Path:` **每行 ≤ 72 字节**（含续行空格）；`jar cfm` 报 `invalid header field` 应停掉 pathing，改硬链接方案。
- manifest 内路径应相对 pathing jar 所在目录；不要把 pathing jar 放在 `%TEMP%` 却对 `D:\em-run-cp` 写绝对路径条目——曾出现主类或依赖解析失败。
- 全量 m2 jar 写入 manifest 会引入 **重复/冲突版本**；清单必须与 `dependency:build-classpath` 一致。
