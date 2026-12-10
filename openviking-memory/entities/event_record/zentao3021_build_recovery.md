
# 禅道 3021 构建恢复
本记录记载了任务 3021 的 Sass OOM 诊断及构建/会话恢复过程。

## OOM 诊断
- 构建在 Sass 原生层失败 5 次（默认、silent-deprecation、纯 JS Sass 以及低内存 LOW_MEMORY_BUILD 变体），报 `memory allocation failed`，退出码为 -1073740791/-529697949；改动前 10:15 的基线同样失败。
- 内存压力达到已用 28G/32G、swap 几乎耗尽，因此该失败是环境性 Sass OOM，有 2026-11-05 的 `构建失败esbuild中断.md` 记录佐证，并非由本次改动引入。
- 失败的构建使用了 `emptyOutDir`，清空了 `dist/index.html` 和资源文件，导致 8103 返回 403。
- 之前一次对 8103 的 UAT 登录被引导层和“页面未授权或不存在”遮罩遮挡，因此未获得干净的截图，结论依赖源码审计；临时截图已清理。

## 恢复与会话
- 之后内存窗口改善为可用 13G/31G、swap 17G，而交接时为已用 28G/32G、swap 49G/52G。
- 一个 2.4GB 的 node 进程 PID 18248 属于 DSH 框架（`dsh/lib/bin.js web`），无法回收；当时没有 watchdog 脚本，因此在后台带日志重跑了构建。
- 构建于本地时间 11:50 成功，退出码 0，日志为 `.task-state/build-hop2.log`；生成了 `dist/index.html`，资源共 2788 个文件，`http://localhost:8103/` 从 403 恢复到 200。
- UAT 以会话 `fpcheck-cc910e265cf3` 登录（worktree 范围持久化），验证码由视觉识别为 `3*7=21`，会话在 hop3 期间保持在 `#/home/todo`；后台任务 `bash-38c279f235a042f4` 被有意保留以维持浏览器登录，不应被终止。


<!-- MEMORY_FIELDS
{
  "category": "event_record",
  "name": "zentao3021_build_recovery",
  "source_extraction_id": "9fc4bc9c4099418fb3cbee9369aedd7b",
  "version": 1,
  "memory_type": "entities"
}
-->