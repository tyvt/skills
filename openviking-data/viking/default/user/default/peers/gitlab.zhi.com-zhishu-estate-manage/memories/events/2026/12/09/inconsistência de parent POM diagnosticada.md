# 结论：这是一条**假绿**流水线 —— 状态 success，但 Maven 构建实际失败
Em 2026-12-09, diagnosticou-se que a raiz `pom.xml` era `com.zhishu:zhi2-be-parent:2.5-SNAPSHOT` enquanto 13 submódulos declaravam `com.zhishu:common-parent:2.6.1-SNAPSHOT`, causando `Non-resolvable parent POM` porque o artifact esperado não estava no POM raiz nem no Nexus.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: ...java"}]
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
...
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 用户已确认修复方向：两边都在 develop/v2.6.2。我先查根 pom 的 git 历史，确认父坐标的正确取值。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
6b54e17 feat:所有子模块切到feature/feat-327
13e09fe 35605 【物管V2.6.X】【技术需求】模块精简 移除模块
a27c4a9 35605 【物管V2.6.X】【技术需求】模块精简 移除模块
ef88818 35604 【物管V2.6.X】【技术需求】模块精简 service-expand
3c7af82 35603【物管V2.6.X】【技术需求】模块精简 data-property
dd16c28 更新主项目
06a6e81 更新主项目
5583267 更新主项目
--- current branch ---
develop/v2.6.2
--- submodule parent sample versions ---
zhi2-autonomy/pom.xml                <parent>         <artifactId>zhi2-be-parent</artifactId>         <groupId>com.zhishu</groupId>
zhi2-benefit-api/pom.xml             <parent>         <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>
zhi2-benefit-server/pom.xml              <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>         <version>2.6.1-SNAPSHOT</version>
zhi2-credit/pom.xml                      <artifactId>common-parent</artifactId>         <groupId>com.zhishu</groupId>         <version>2.6.1-SNAPSHOT</version>
zhi2-evaluation/pom.xml                  <artifactId>common-parent</artifactId>         <groupId>com.zhishu</groupId>         <version>2.6.1-SNAPSHOT</version>
zhi2-external/pom.xml                    <artifactId>common-parent</artifactId>         <groupId>com.zhishu</groupId>         <version>2.6.1-SNAPSHOT</version>
zhi2-maintenance/pom.xml                 <artifactId>common-parent</artifactId>         <groupId>com.zhishu</groupId>         <version>2.6.1-SNAPSHOT</version>
zhi2-property/pom.xml                    <artifactId>common-parent</artifactId>         <groupId>com.zhishu</groupId>         <version>2.6.1-SNAPSHOT</version>
common-flowable/pom.xml                  <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>         <version>2.6.1-SNAPSHOT</version>
common-framework/pom.xml                 <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>         <version>2.6.1-SNAPSHOT</version>
common-gateway/pom.xml                   <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>         <version>2.6.1-SNAPSHOT</version>
common-utils/pom.xml                 <parent>         <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>
data-property/pom.xml                    <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>         <version>2.6.1-SNAPSHOT</version>
service-expand/pom.xml                   <groupId>com.zhishu</groupId>         <artifactId>common-parent</artifactId>         <version>2.6.1-SNAPSHOT</version>

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: Let me check what changed the root pom's parent coordinates — commit `6b54e17` looks suspicious.
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== 6b54e17 diff on pom.xml (first 40 lines) ===
commit 6b54e17a10e610c5793532d8345640228c9cd656
Author: liqiang <406850746@qq.com>
Date:   Tue Jun 9 14:41:47 2026 +0800

    feat:所有子模块切到feature/feat-327

diff --git a/pom.xml b/pom.xml
index 534dd51..770d23a 100644
--- a/pom.xml
+++ b/pom.xml
@@ -4,7 +4,7 @@
          xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 http://maven.apache.org/xsd/maven-4.0.0.xsd">
     <modelVersion>4.0.0</modelVersion>
     <groupId>com.zhishu</groupId>
-    <artifactId>zhi2-backend</artifactId>
+    <artifactId>zhi2-be-parent</artifactId>
     <version>2.5-SNAPSHOT</version>
     <packaging>pom</packaging>
     <modules>
=== zhi2-autonomy parent version ===
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <artifactId>zhi2-be-parent</artifactId>
        <groupId>com.zhishu</groupId>
        <version>2.5-SNAPSHOT</version>
        <relativePath>../zhi2-be-parent/pom.xml</relativePath>
=== root pom version history (artifactId/version lines) ===
6b54e17:     <artifactId>zhi2-be-parent</artifactId>     <version>2.5-SNAPSHOT</version>
13e09fe:     <artifactId>zhi2-backend</artifactId>     <version>2.5-SNAPSHOT</version>
3c7af82:     <artifactId>zhi2-backend</artifactId>     <version>2.0.8-SNAPSHOT</version>
dd16c28:     <artifactId>zhi2-backend</artifactId>     <version>2.0.8-SNAPSHOT</version>

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: Two different parent coordinates exist among submodules (13 use `common-parent:2.6.1-SNAPSHOT`, `zhi2-autonomy` uses `zhi2-be-parent:2.5-SNAPSHOT`). I need one more fact: whether `common-parent` exists locally as a real module/artifact.
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== dirs matching parent ===
(none)
=== .gitmodules entries ===
(no parent in .gitmodules)
=== any pom declaring artifactId common-parent ===
=== count modules expecting each parent ===
13
2

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 13:1 的多数事实与版本号（2.6.1-SNAPSHOT 匹配 v2.6.2 分支）都指向同一结论。在动手前我先拉开工快照，确认分支/worktree 状态。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: <skill_content name="worktree-snapshot">
<skill_resources>
Base directory for this skill: C:\Users\Administrator\.dsh\skills\worktree-snapshot
Resolve relative paths mentioned by this skill against the base directory before using them. Load referenced resources only as needed.
</skill_resources>

<skill_instructions>
# worktree-snapshot

跑一次，不要自己拼 `git status` / `git worktree list` / `@{u}` / `head` / `tail`。

```powershell
pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <父仓或子模块根>
```

每行：`<worktree> | <branch 或 DETACHED> | dirty=<n> | <HEAD 短哈希>`。

判读：

- 显示分支名的那一行才是该分支的检出位置。主检出是 `DETACHED` 时，改动落在分支所在的 worktree，不要改主检出。
- 这份输出是本轮开工快照。后续只查刚改过的路径，不重复跑全量 `git status`。
</skill_instructions>
</skill_content>
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
# D:\repository\estate-manage
D:/repository/estate-manage | develop/v2.6.2 | dirty=1 | 092601d4c38e
D:/repository/estate-manage-v3 | DETACHED | dirty=5 | 9974855d9cc2
# D:/repository/estate-manage/common-flowable
D:/repository/estate-manage/.git/modules/common-flowable | develop/v2.6.2-yuanqu-wg | dirty=0 | c87a7e0ad3be
# D:/repository/estate-manage/common-framework
D:/repository/estate-manage/.git/modules/common-framework | develop/v2.6.2-yuanqu-wg | dirty=0 | d0a6841375ca
# D:/repository/estate-manage/common-gateway
D:/repository/estate-manage/.git/modules/common-gateway | develop/v2.6.2-yuanqu-wg | dirty=0 | 02d450045305
# D:/repository/estate-manage/common-utils
D:/repository/estate-manage/.git/modules/common-utils | develop/v2.6.2-yuanqu-wg | dirty=0 | 7068865bf4e9
# D:/repository/estate-manage/data-property
D:/repository/estate-manage/.git/modules/data-property | develop/v2.6.2-yuanqu-wg | dirty=0 | 117268048e95
# D:/repository/estate-manage/service-expand
D:/repository/estate-manage/.git/modules/service-expand | develop/v2.6.2-yuanqu-wg | dirty=0 | ebcaebd7d706
# D:/repository/estate-manage/zhi2-autonomy
D:/repository/estate-manage/.git/modules/zhi2-autonomy | develop/v2.6.2 | dirty=0 | 38d71a9b2856
# D:/repository/estate-manage/zhi2-benefit-api
D:/repository/estate-manage/.git/modules/zhi2-benefit-api | develop/v2.6.2-yuanqu-wg | dirty=0 | a69ebd6ed969
# D:/repository/estate-manage/zhi2-benefit-server
D:/repository/estate-manage/.git/modules/zhi2-benefit-server | develop/v2.6.2-yuanqu-wg | dirty=0 | dbc1e5839280
# D:/repository/estate-manage/zhi2-credit
D:/repository/estate-manage/.git/modules/zhi2-credit | develop/v2.6.2-yuanqu-wg | dirty=0 | 1d0d61a7a092
# D:/repository/estate-manage/zhi2-evaluation
D:/repository/estate-manage/.git/modules/zhi2-evaluation | develop/v2.6.2-yuanqu-wg | dirty=0 | d8b17ebd1cdb
# D:/repository/estate-manage/zhi2-external
D:/repository/estate-manage/.git/modules/zhi2-external | develop/v2.6.2-yuanqu-wg | dirty=0 | cd7decf40110
# D:/repository/estate-manage/zhi2-maintenance
D:/repository/estate-manage/.git/modules/zhi2-maintenance | develop/v2.6.2-yuanqu-wg | dirty=0 | f8804020f68a
# D:/repository/estate-manage/zhi2-property
D:/repository/estate-manage/.git/modules/zhi2-property | develop/v2.6.2-yuanqu-wg | dirty=1 | 1f283a68a52e

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: Snapshot reveals the 13 submodules are actually on `develop/v2.6.2-yuanqu-wg` (same commits as CI). One decisive fact remains: the exact parent coordinates + relativePath across all modules, and whether root pom ever declared `common-parent`.
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== root pom history for common-parent ===
(none above = root never had common-parent)
=== full parent block per module ===
--- zhi2-autonomy/pom.xml
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <artifactId>zhi2-be-parent</artifactId>
        <groupId>com.zhishu</groupId>
        <version>2.5-SNAPSHOT</version>
        <relativePath>../zhi2-be-parent/pom.xml</relativePath>
    </parent>
--- zhi2-credit/pom.xml
    <parent>
        <artifactId>common-parent</artifactId>
        <groupId>com.zhishu</groupId>
        <version>2.6.1-SNAPSHOT</version>
        <relativePath>../pom.xml</relativePath>
    </parent>
    <modelVersion>4.0.0</modelVersion>
--- zhi2-benefit-api/pom.xml
    <modelVersion>4.0.0</modelVersion>
    <parent>
        <groupId>com.zhishu</groupId>
        <artifactId>common-parent</artifactId>
        <version>2.6.1-SNAPSHOT</version>
        <relativePath>../pom.xml</relativePath>
    </parent>
--- common-utils/pom.xml

    <parent>
        <groupId>com.zhishu</groupId>
        <artifactId>common-parent</artifactId>
        <version>2.6.1-SNAPSHOT</version>
        <relativePath>../pom.xml</relativePath>
    </parent>
--- common-flowable/pom.xml
    <parent>
        <groupId>com.zhishu</groupId>
        <artifactId>common-parent</artifactId>
        <version>2.6.1-SNAPSHOT</version>
        <relativePath>../pom.xml</relativePath>
    </parent>
    <modelVersion>4.0.0</modelVersion>

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "inconsistência de parent POM diagnosticada",
  "goal": "diagnosticar pais incompatíveis",
  "summary": "Em 2026-12-09, diagnosticou-se que a raiz `pom.xml` era `com.zhishu:zhi2-be-parent:2.5-SNAPSHOT` enquanto 13 submódulos declaravam `com.zhishu:common-parent:2.6.1-SNAPSHOT`, causando `Non-resolvable parent POM` porque o artifact esperado não estava no POM raiz nem no Nexus.",
  "ranges": "8-85,87-159",
  "source_extraction_id": "6151403375734e2095897a465677dbe3",
  "version": 1,
  "memory_type": "events"
}
-->