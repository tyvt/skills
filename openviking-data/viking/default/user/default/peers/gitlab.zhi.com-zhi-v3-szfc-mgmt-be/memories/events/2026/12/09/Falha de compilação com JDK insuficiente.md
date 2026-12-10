# Falha de compilação com JDK insuficiente（记录）
Em 2026-12-09, a compilação com JDK 17 do módulo zhi3-presale falhou com erro de versão de classe 21 não suportada (MVN17_EXIT=1); o código exige JDK 21. O temurin21-jdk está disponível na máquina, então a compilação foi reiniciada em segundo plano com JDK 21 (tarefa bash-bf51b58d81e347b9).
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...115:[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.11.0:compile (default-compile) on project zhi3-presale: Fatal error compiling: ����: ��֧�ַ��а汾 21 -> [Help 1]
=== result line ===
110:[INFO] BUILD FAILURE

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 源码目标版本是 21，JDK17 不够。本机有 `temurin21-jdk`。用 JDK21 重跑，后台落日志。
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产检测V3后端仓库"; cwdSource="workingDirectory"]
started background job bash-bf51b58d81e347b9 ("用 JDK21 后台重跑 zhi3-presale 编译")

<!-- MEMORY_FIELDS
{
  "event_name": "Falha de compilação com JDK insuficiente",
  "goal": "confirmar requisito de JDK",
  "summary": "Em 2026-12-09, a compilação com JDK 17 do módulo zhi3-presale falhou com erro de versão de classe 21 não suportada (MVN17_EXIT=1); o código exige JDK 21. O temurin21-jdk está disponível na máquina, então a compilação foi reiniciada em segundo plano com JDK 21 (tarefa bash-bf51b58d81e347b9).",
  "ranges": "41-43",
  "source_extraction_id": "8a4a55b0f0d7436dab0fdac53c158934",
  "version": 1,
  "memory_type": "events"
}
-->