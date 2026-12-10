# Carregamento do jar verificado（记录）
Em 2026-12-09, o jar `zhi3-prefund-3.0.0-SNAPSHOT.jar` tinha timestamp 13:23:18 e o processo Java 8644 iniciou às 13:25:35, indicando que o processo começou após a compilação do jar.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 弹 emptiness 需查根因：可能是新 jar 未被当前后端进程加载。先并行确认 jar 时间戳、进程启动时间、弹窗表格实际行数：
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏州市房地产监测V3"; cwdSource="workingDirectory"]
=== jar mtime ===
2026-12-09 13:23:18.965995700 +0800 D:/repository/苏州市房地产检测V3后端仓库/zhi3-prefund/target/zhi3-prefund-3.0.0-SNAPSHOT.jar
=== process 8644 start ===

Id        : 8644
StartTime : 2026/12/9 13:25:35
Path      : D:\sdk\apps\temurin21-jdk\current\bin\java.exe

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: jar（13:23:18）早于进程启动（13:25:35），加载的是新 jar。弹窗无楼幢行需查接口。收窄诊断——一次调用同时看弹窗实际文本与网络请求：

<!-- MEMORY_FIELDS
{
  "event_name": "Carregamento do jar verificado",
  "goal": "Verificar carregamento do jar",
  "summary": "Em 2026-12-09, o jar `zhi3-prefund-3.0.0-SNAPSHOT.jar` tinha timestamp 13:23:18 e o processo Java 8644 iniciou às 13:25:35, indicando que o processo começou após a compilação do jar.",
  "ranges": "70-73",
  "source_extraction_id": "6f80eab0d1d4463ea6088a9e94c01adb",
  "version": 1,
  "memory_type": "events"
}
-->