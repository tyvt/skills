# 结论：这是一条**假绿**流水线 —— 状态 success，但 Maven 构建实际失败
Em 2026-12-09, diagnosticou-se que o pipeline do estate-manage reportava `success` enquanto o build Maven falhava; `maven-v2.0.1-build.sh` engolia erros FATAL, continuava o empacotamento e o tar.gz enviado tinha 171 bytes.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom=D:\repository\estate-manage; cwdSource=workingDirectory.]
error: INVALID_ARGUMENT
[Notice: effectState=none; retry=after-input-change; phase=preflight.]
Next: Correct the request or inspect the manifest.
grep: invalid type: string "pom.xml", expected a sequence
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom=D:\repository\estate-manage; cwdSource=workingDirectory.]
changed=0
[Notice: scanComplete=false; pageComplete=true; scannedFiles=10000; skippedFiles=9997; skipReasons={"excluded":55,"file-limit":1,"pattern":9965}; matchedObserved=63.]
Next: Narrow path to a smaller readable subdirectory and start a fresh query. Check skipReasons for exclusions and scan gaps. No stable continuation is available for an incomplete traversal. Gap examples: [{"code":"file-limit","path":"D:\\repository\\estate-manage\\zhi2-property\\zhi2-property-server\\src\\main\\java\\com\\zhishu\\property\\complexServiceDetail\\domain\\ComplexServiceContentDetailDto.java"}]
D:\repository\estate-manage\common-flowable\common-flowable-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\common-flowable\common-flowable-server\pom.xml:5 |     <parent>
D:\repository\estate-manage\common-flowable\pom.xml:5 |     <parent>
D:\repository\estate-manage\common-flowable\pom.xml:7 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\common-flowable\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\common-framework\common-framework-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\common-framework\common-framework-server\pom.xml:4 |     <parent>
D:\repository\estate-manage\common-framework\pom.xml:5 |     <parent>
D:\repository\estate-manage\common-framework\pom.xml:7 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\common-framework\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\common-gateway\pom.xml:5 |     <parent>
D:\repository\estate-manage\common-gateway\pom.xml:7 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\common-gateway\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\common-utils\pom.xml:6 |     <parent>
D:\repository\estate-manage\common-utils\pom.xml:8 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\common-utils\pom.xml:10 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\data-property\data-property-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\data-property\data-property-server\pom.xml:5 |     <parent>
D:\repository\estate-manage\data-property\pom.xml:5 |     <parent>
D:\repository\estate-manage\data-property\pom.xml:7 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\data-property\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\pom.xml:7 |     <artifactId>zhi2-be-parent</artifactId>
D:\repository\estate-manage\service-expand\pom.xml:5 |     <parent>
D:\repository\estate-manage\service-expand\pom.xml:7 |         <artifactId>common-parent</artifactId>
D:\repository\estate-ma

[...]

:6 |     <parent>
D:\repository\estate-manage\zhi2-benefit-api\pom.xml:8 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\zhi2-benefit-api\pom.xml:10 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\zhi2-benefit-server\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-benefit-server\pom.xml:7 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\zhi2-benefit-server\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\zhi2-credit\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-credit\pom.xml:6 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\zhi2-credit\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\zhi2-credit\zhi2-credit-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-credit\zhi2-credit-server\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-evaluation\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-evaluation\pom.xml:6 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\zhi2-evaluation\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\zhi2-evaluation\zhi2-evaluation-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-evaluation\zhi2-evaluation-server\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-external\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-external\pom.xml:6 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\zhi2-external\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\zhi2-external\zhi2-external-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-external\zhi2-external-server\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-maintenance\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-maintenance\pom.xml:6 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\zhi2-maintenance\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-maintenance\zhi2-maintenance-server\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-property\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-property\pom.xml:6 |         <artifactId>common-parent</artifactId>
D:\repository\estate-manage\zhi2-property\pom.xml:9 |         <relativePath>../pom.xml</relativePath>
D:\repository\estate-manage\zhi2-property\zhi2-property-api\pom.xml:5 |     <parent>
D:\repository\estate-manage\zhi2-property\zhi2-property-server\pom.xml:5 |     <parent>
[Notice: 63 items displayed; complete=false; TruncatedBy: scan-budget; nextOffset=63; failed=1.]

(Omitted 769 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-fca65b979148\ad2be7abf6fa-ops_grep.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: Let me read the root POM and one failing submodule POM to confirm the exact mismatch.
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: Error: cannot read "D:\repository\estate-manage\pom.xml": the .xml extension does not declare a supported image format; read_image accepts PNG/JPEG/WebP/GIF files, including extension-less files in those formats
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom=D:\repository\estate-manage; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\pom.xml (Lines 1-40 of 648) ===
[Notice: revision=c193778a275bea4c154cb30953fe3fa32ab2341d6e9d61ce4b96200e6213932d; bytes=25943.]
1 | <?xml version="1.0" encoding="UTF-8"?>
2 | <project xmlns="http://maven.apache.org/POM/4.0.0"
3 |          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
4 |          xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
5 |     <modelVersion>4.0.0</modelVersion>
6 |     <groupId>com.zhishu</groupId>
7 |     <artifactId>zhi2-be-parent</artifactId>
8 |     <version>2.5-SNAPSHOT</version>
9 |     <packaging>pom</packaging>
10 |     <modules>
11 |         <module>zhi2-autonomy</module>
12 |         <module>zhi2-credit</module>
13 |         <module>zhi2-evaluation</module>
14 |         <module>zhi2-external</module>
15 |         <module>zhi2-maintenance</module>
16 |         <module>zhi2-property</module>
17 |         <module>zhi2-benefit-api</module>
18 |         <module>zhi2-benefit-server</module>
19 |         <module>common-utils</module>
20 |         <module>common-flowable</module>
21 |         <module>common-gateway</module>
22 |         <module>common-framework</module>
23 |         <module>data-property</module>
24 |         <module>service-expand</module>
25 |     </modules>
26 |
27 |  <properties>
28 |         <java.version>1.8</java.version>
29 |         <maven.compiler.source>8</maven.compiler.source>
30 |         <maven.compiler.target>8</maven.compiler.target>
31 |         <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
32 |         <maven-dependency-plugin.version>3.1.1</maven-dependency-plugin.version>
33 |         <maven-compiler-plugin.version>3.8.1</maven-compiler-plugin.version>
34 |         <maven-deploy-plugin.version>2.8.2</maven-deploy-plugin.version>
35 |         <spring-boot.version>2.6.3</spring-boot.version>
36 |         <spring-cloud.version>2021.0.0</spring-cloud.version>
37 |         <spring-cloud-alibaba.version>2021.1</spring-cloud-alibaba.version>
38 |         <com.baomidou.mybatis-plus>3.5.3.1</com.baomidou.mybatis-plus>
39 |         <com.baomidou.mybatis-plus-join>1.4.12</com.baomidou.mybatis-plus-join>
40 |         <velocity.version>2.3</velocity.version>
[Notice: 40 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=41; omitted=608; matched=648; failed=0.]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: The mismatch is now clear. Let me confirm with one failing submodule POM.
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom=D:\repository\estate-manage; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\zhi2-credit\pom.xml (Lines 1-14 of 18) ===
[Notice: revision=832fb57943dd4513227e5f2c96e3702be7be3f7223ca540acd412ce8a4eda46c; bytes=721.]
1 | ﻿<?xml version="1.0" encoding="UTF-8"?>
2 | <project xmlns="http://maven.apache.org/POM/4.0.0"
3 |          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
4 |          xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
5 |     <parent>
6 |         <artifactId>common-parent</artifactId>
7 |         <groupId>com.zhishu</groupId>
8 |         <version>2.6.1-SNAPSHOT</version>
9 |         <relativePath>../pom.xml</relativePath>
10 |     </parent>
11 |     <modelVersion>4.0.0</modelVersion>
12 |     <artifactId>zhi2-credit</artifactId>
13 |     <packaging>pom</packaging>
14 |     <modules>
[Notice: 14 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=15; omitted=4; matched=18; failed=0.]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 诊断完成。先给结论，再请你定夺下一步。

## 结论：这是一条**假绿**流水线 —— 状态 success，但 Maven 构建实际失败

`maven-v2.0.1-build.sh` 吞掉了 Maven 的 FATAL 错误继续打包上传，所以 GitLab 显示 `success`，但产物是坏的（上传的 tar.gz 仅 **171 字节**，`cp: missing file operand` 也说明打包源缺失）。

**根因（POM 父级不一致，影响 13 个子模块）：**
- 根 `pom.xml:7-8` 是 `com.zhishu:zhi2-be-parent:2.5-SNAPSHOT`
- 各子模块（如 `zhi2-credit/pom.xml:5-9`）声明 parent 为 `com.zhishu:common-parent:2.6.1-SNAPSHOT`，且 `relativePath=../pom.xml` 指向根 pom
- 于是 Maven 本地按 relativePath 找到的是 `zhi2-be-parent`（名字对不上），远端 Nexus 又没有 `common-parent:2.6.1-SNAPSHOT` → `Non-resolvable parent POM`，13 个项目全部无法读取

构建脚本随后没有检查 Maven 退出码，用 `target/lib/` 里的旧 jar 强行打包并上报成功，掩盖了失败。

修复方向涉及 13 个子模块 + CI 脚本，且「以谁为准」取决于分支约定，我不猜，请你定：

<!-- MEMORY_FIELDS
{
  "event_name": "pipeline falsamente verde diagnosticado",
  "goal": "diagnosticar build falso",
  "summary": "Em 2026-12-09, diagnosticou-se que o pipeline do estate-manage reportava `success` enquanto o build Maven falhava; `maven-v2.0.1-build.sh` engolia erros FATAL, continuava o empacotamento e o tar.gz enviado tinha 171 bytes.",
  "ranges": "1-85",
  "source_extraction_id": "6151403375734e2095897a465677dbe3",
  "version": 1,
  "memory_type": "events"
}
-->