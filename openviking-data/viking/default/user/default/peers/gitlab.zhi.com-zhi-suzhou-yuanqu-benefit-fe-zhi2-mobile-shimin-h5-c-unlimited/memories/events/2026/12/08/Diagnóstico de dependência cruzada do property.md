# Diagnóstico de dependência cruzada do property（记录）
Em 2026-12-08, foi diagnosticado que, na ramificação develop/v2.6.2-yuanqu-wg, o zhi2-property introduz zhi2-autonomy-api, formando uma cadeia que faz o -am incluir property; a falha por falta de be.core foi considerada preexistente e sem relação com as alterações.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== be.core 依赖来源 ===
=== 本地仓是否有 ===
zhi2-be-core
zhi2-be-datascope
zhi2-be-flowable
zhi2-be-parent
zhi2-benefit-api
=== property 分支 ===
develop/v2.6.2-yuanqu-wg

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
2.5-SNAPSHOT
=== property-api 依赖树里的 be-core ===
=== 惠山分支构建时怎么过的 ===
33

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
358:[INFO] zhi2-property 2.6.1-SNAPSHOT ....................... SUCCESS [  0.003 s]
359:[INFO] zhi2-property-api 2.6.1-SNAPSHOT ................... FAILURE [  2.409 s]
369:[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.8.1:compile (default-compile) on project zhi2-property-api: Compilation failure: Compilation failure:
=== 本次 -am 引入了 property? ===
37:[INFO] Reactor Build Order:
38-[INFO]
39-[INFO] common-utils                                                       [jar]
40-[INFO] common-flowable                                                    [pom]
41-[INFO] common-flowable-api                                                [jar]
42-[INFO] common-framework                                                   [pom]
43-[INFO] common-framework-api                                               [jar]
44-[INFO] zhi2-external                                                      [pom]
45-[INFO] zhi2-external-api                                                  [jar]
46-[INFO] data-property                                                      [pom]
47-[INFO] data-property-api                                                  [jar]
48-[INFO] common-parent                                                      [pom]
49-[INFO] zhi2-autonomy                                                      [pom]
50-[INFO] zhi2-autonomy-api                                                  [jar]
51-[INFO] zhi2-property                                                      [pom]
52-[INFO] zhi2-property-api                                                  [jar]

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: 园区分支的 `zhi2-property` 引入了 `zhi2-autonomy-api`，形成了交叉依赖链，导致 `-am` 会一起构建 property；而 property 自己又编译不过，缺少 `be.core`。这是园区分支的预存在问题，与本次改动无关。

改为只构建两个模块、不带上游模块（`-am`）：

<!-- MEMORY_FIELDS
{
  "event_name": "Diagnóstico de dependência cruzada do property",
  "goal": "Explicar dependência cruzada",
  "summary": "Em 2026-12-08, foi diagnosticado que, na ramificação develop/v2.6.2-yuanqu-wg, o zhi2-property introduz zhi2-autonomy-api, formando uma cadeia que faz o -am incluir property; a falha por falta de be.core foi considerada preexistente e sem relação com as alterações.",
  "ranges": "29-44",
  "source_extraction_id": "e36eb8e745434f27b60d42b3ff2b06a8",
  "version": 1,
  "memory_type": "events"
}
-->