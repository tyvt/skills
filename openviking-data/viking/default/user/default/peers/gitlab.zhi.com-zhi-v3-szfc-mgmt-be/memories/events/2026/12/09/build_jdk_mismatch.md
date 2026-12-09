# Summary
On 2026-12-09, the Maven build of zhi3-presale failed; investigation showed a PluginContainerException caused by spring-boot-maven-plugin:3.2.4 build-info mojo requiring Java 17 (class 61.0) while Maven ran on JDK 8 (class 52.0), a pre-existing environment issue unrelated to the B3d field changes.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 编译失败是 `PluginContainerException`（Maven 插件容器异常），与 B3d 加字段无关，属预存在构建环境问题。定位具体出错 plugin 行。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
76:Caused by: pl.project13.maven.git.GitCommitIdExecutionException: Could not get HEAD Ref, are you sure you have set the dotGitDirectory property of this plugin to a valid path?
158:Caused by: java.lang.UnsupportedClassVersionError: org/springframework/boot/maven/BuildInfoMojo has been compiled by a more recent version of the Java Runtime (class file version 61.0), this version of the Java Runtime only recognizes class file versions up to 52.0
225:[ERROR] Failed to execute goal org.springframework.boot:spring-boot-maven-plugin:3.2.4:build-info (build-info) on project zhi3-presale: Execution build-info of goal org.springframework.boot:spring-boot-maven-plugin:3.2.4:build-info failed: Unable to load the mojo 'build-info' in the plugin 'org.springframework.boot:spring-boot-maven-plugin:3.2.4' due to an API incompatibility: org.codehaus.plexus.component.repository.exception.ComponentLookupException: org/springframework/boot/maven/BuildInfoMojo has been compiled by a more recent version of the Java Runtime (class file version 61.0), this version of the Java Runtime only recognizes class file versions up to 52.0
227:[ERROR] realm =    plugin>org.springframework.boot:spring-boot-maven-plugin:3.2.4
229:[ERROR] urls[0] = file:/D:/maven-repo/org/springframework/boot/spring-boot-maven-plugin/3.2.4/spring-boot-maven-plugin-3.2.4.jar
256:[ERROR] urls[27] = file:/D:/maven-repo/org/apache/maven/plugins/maven-shade-plugin/3.5.0/maven-shade-plugin-3.5.0.jar

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 根因定位：当前 Maven 跑在 JDK 8（class 52.0），而 `spring-boot-maven-plugin:3.2.4` 的 `build-info` mojo 是 Java 17 编译（class 61.0）→ `UnsupportedClassVersionError`。这是**预存在环境问题**，与 B3d 加字段无关。查本机 JDK 17 路径以重跑编译。

<!-- MEMORY_FIELDS
{
  "event_name": "build_jdk_mismatch",
  "goal": "Diagnose Maven build failure",
  "summary": "On 2026-12-09, the Maven build of zhi3-presale failed; investigation showed a PluginContainerException caused by spring-boot-maven-plugin:3.2.4 build-info mojo requiring Java 17 (class 61.0) while Maven ran on JDK 8 (class 52.0), a pre-existing environment issue unrelated to the B3d field changes.",
  "ranges": "90-100",
  "source_extraction_id": "c8961390346c4cf0ba3dbad1bcf59871",
  "version": 1,
  "memory_type": "events"
}
-->