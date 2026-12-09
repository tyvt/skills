# Summary
During the 2026-12-09 Maven build, pl.project13.maven.git.GitCommitIdMojo raised GitCommitIdExecutionException with 'Could not get HEAD Ref, are you sure you have some commits in the dotGitDirectory?', but BUILD EXIT was 0.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...pl.project13.maven.git.GitCommitIdExecutionException: Error
    at pl.project13.maven.git.JGitProvider.prepareGitToExtractMoreDetailedRepoInformation (JGitProvider.java:110)
    at pl.project13.maven.git.GitDataProvider.loadGitData (GitDataProvider.java:99)
    at pl.project13.maven.git.GitCommitIdMojo.loadGitDataWithJGit (GitCommitIdMojo.java:544)
    at pl.project13.maven.git.GitCommitIdMojo.loadGitData (GitCommitIdMojo....
...
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...at org.codehaus.plexus.classworlds.launcher.Launcher.main (Launcher.java:314)
Caused by: pl.project13.maven.git.GitCommitIdExecutionException: Could not get HEAD Ref, are you sure you have some commits in the dotGitDirectory?
    at pl.project13.maven.git.JGitProvider.prepareGitToExtractMoreDetailedRepoInformation (JGitProvider....
...
**assistant [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: 重编**成功**：worktree 新 jar `zhi3-presale-3.0.0-SNAPSHOT.jar`（319856291 字节，18:04，比主仓旧包大 3MB → 含 C 端控制器）。但 git-commit-id 插件报「Could not get HEAD Ref」（非致命，BUILD EXIT=0，需记入交接坑）。成本已触顶，完成「编译→重启 9213」这个原子动作后立即在边界交接 hop33。先验证 jar 含控制器、OS kill 旧进程、detached 重启、探活。

<!-- MEMORY_FIELDS
{
  "event_name": "commit_id_warning",
  "goal": "Record nonfatal build warning",
  "summary": "During the 2026-12-09 Maven build, pl.project13.maven.git.GitCommitIdMojo raised GitCommitIdExecutionException with 'Could not get HEAD Ref, are you sure you have some commits in the dotGitDirectory?', but BUILD EXIT was 0.",
  "ranges": "1-4,26-28,54",
  "source_extraction_id": "7506456dcbe84fcb92fc4d7c8d45243e",
  "version": 1,
  "memory_type": "events"
}
-->