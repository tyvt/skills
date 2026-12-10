
- 审阅 diff 后用具体路径暂存；绝不使用 `git add -A`，绝不纳入无关文件、截图或凭据。
- 在提交 `D:\repository\skills` 或记忆快照前，确保暂存文件不含大段 NUL；逐路径暂存并回读开头确认是正常文本；从备份恢复全零文件，而非使用占位内容。
- 不强制推送、重置或丢弃他人改动；失败时保留已完成结果并报告阻塞。
- 先提交并推送最深的子模块，确认远端已有该提交，再更新父仓 gitlink 并向外推进；两端都用 `git ls-remote origin <branch>` 验证。
- 提交前设置 `$env:GIT_EDITOR='true'` 并按清单执行，不加额外解释；暂存前对改动文件跑 ESLint。
- 保持 git 输出精简：给 `git pull --rebase`/`git push` 加 `-q`，需要摘要时只显示 stdout 尾部，保留 stderr 和退出码，父仓状态查询限定到子模块路径。
- 对需要哈希的构建，先提交再构建，验证 `version.json.gitHash == git rev-parse HEAD`；不匹配则重建（bug6520 O5）。
- 先提交推送，再回写禅道。
- 只有当所有相关仓库都已提交，且在要求推送时已与远端同步，才称为提交/推送完成；若只要求提交，不要把未推送状态视为失败，也不要声称已推送。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-fund",
  "user": "github.com-tyvt-fund",
  "topic": "safe_commit_push",
  "source_extraction_id": "a3756f2cbee84f7abe6f191c74f14efc",
  "version": 1,
  "memory_type": "preferences"
}
-->