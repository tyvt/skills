# Summary
On 2026-12-09, the Maven build used JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0, started at 18:04:08 CST, exited 0 at 18:04:39 CST, and produced zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar (319856291 bytes).
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0
=== BUILD START Wed Dec  9 18:04:08 CST 2026 ===
[ERROR] Error...
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...at org.codehaus.plexus.classworlds.launcher.Launcher.main (Launcher.java:314)
=== BUILD EXIT=0 Wed Dec  9 18:04:39 CST 2026 ===
-rwxrwxrwx 1 Administrators None 319856291 Dec  9 18:04 zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar
[status: completed, exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 重编**成功**：worktree 新 jar `zhi3-presale-3.0.0-SNAPSHOT.jar`（319856291 字节，18:04，比主仓旧包大 3MB → 含 C 端控制器）。但 git-commit-id 插件报「Could not get HEAD Ref」（非致命，BUILD EXIT=0，需记入交接坑）。成本已触顶，完成「编译→重启 9213」这个原子动作后立即在边界交接 hop33。先验证 jar 含控制器、OS kill 旧进程、detached 重启、探活。

<!-- MEMORY_FIELDS
{
  "event_name": "presale_build_completed",
  "goal": "Record successful build",
  "summary": "On 2026-12-09, the Maven build used JAVA_HOME=D:/sdk/apps/temurin21-jdk/21.0.13-9.0, started at 18:04:08 CST, exited 0 at 18:04:39 CST, and produced zhi3-presale/target/zhi3-presale-3.0.0-SNAPSHOT.jar (319856291 bytes).",
  "ranges": "0,52-54",
  "source_extraction_id": "7506456dcbe84fcb92fc4d7c8d45243e",
  "version": 1,
  "memory_type": "events"
}
-->