# Summary
Em 2026-12-08, a verificação de processos Java mostrou `zhi2-autonomy-server.jar` (PID 37408), `zhi2-property-server.jar` (PID 34244), `zhi2-maintenance-server.jar` (PID 23852) e o agente Dameng (PID 29820); a porta 9606 estava em LISTENING por 37408, com conexões locais em `192.168.1.129:9606`.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== JAVA PROCESSES ===
37408 zhi2-autonomy-server.jar
34244 D:/repository/estate-manage/zhi2-property/zhi2-property-server/target/zhi2-property-server.jar
35944 sun.tools.jps.Jps
23852 zhi2-maintenance-server.jar
29820 C:\Users\Administrator\.dbx\agents\drivers\dameng\agent.jar
=== PORT 9606 ===
  TCP    0.0.0.0:9606           0.0.0.0:0              LISTENING       37408
  TCP    192.168.1.129:9606     192.168.1.10:42340     CLOSE_WAIT      37408
  TCP    192.168.1.129:9606     192.168.1.10:44338     ESTABLISHED     37408
  TCP    192.168.1.129:9606     192.168.1.10:60852     TIME_WAIT       0
  TCP    [::]:9606              [::]:0                 LISTENING       37408
=== PORT 8086/8080 ===
  TCP    192.168.1.129:54993    183.2.144.11:8080      ESTABLISHED     30788

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: Now local `zhi2-autonomy` (9606) and `zhi2-maintenance` are running (peer-started today). Let me find the autonomy log and check if the request hit local or the exception source.

<!-- MEMORY_FIELDS
{
  "event_name": "servicos_java_locais_em_execucao",
  "goal": "Verificar processos locais",
  "summary": "Em 2026-12-08, a verificação de processos Java mostrou `zhi2-autonomy-server.jar` (PID 37408), `zhi2-property-server.jar` (PID 34244), `zhi2-maintenance-server.jar` (PID 23852) e o agente Dameng (PID 29820); a porta 9606 estava em LISTENING por 37408, com conexões locais em `192.168.1.129:9606`.",
  "ranges": "72-78",
  "source_extraction_id": "3de8e796bc944bdeb983257e54d18789",
  "version": 1,
  "memory_type": "events"
}
-->