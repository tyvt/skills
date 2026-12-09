# Summary
Em 2026-12-09, a compilação com JDK 21 do módulo zhi3-presale falhou ao ler o arquivo maven-status/compile/default-compile/inputFiles.lst com 'Input length = 1'; foi determinado que se trata de resíduo corrompido de uma compilação falha com JDK 8, não um problema de código, exigindo limpeza do diretório target.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...109:[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.11.0:compile (default-compile) on project zhi3-presale: Error reading old mojo status D:\repository\�����з��ز����V3��˲ֿ�-wt-story1546-cend\zhi3-presale\target\maven-status\maven-compiler-plugin\compile\default-compile\inputFiles.lst: Input length = 1 -> [Help 1]

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 这次是 JDK8 失败编译残留的损坏 `maven-status/inputFiles.lst`（非代码问题）。清理 `zhi3-presale/target` 构建产物后用 JDK21 重编；同时读接口设计 3.5–3.8 详细定义（B1 所需）。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
started background job bash-8a79aad1ace841e2 ("清理损坏 target 后用 JDK21 重编译")

<!-- MEMORY_FIELDS
{
  "event_name": "Falha de compilação por estado de build corrompido",
  "goal": "diagnosticar falha de compilação",
  "summary": "Em 2026-12-09, a compilação com JDK 21 do módulo zhi3-presale falhou ao ler o arquivo maven-status/compile/default-compile/inputFiles.lst com 'Input length = 1'; foi determinado que se trata de resíduo corrompido de uma compilação falha com JDK 8, não um problema de código, exigindo limpeza do diretório target.",
  "ranges": "73-75",
  "source_extraction_id": "8a4a55b0f0d7436dab0fdac53c158934",
  "version": 1,
  "memory_type": "events"
}
-->