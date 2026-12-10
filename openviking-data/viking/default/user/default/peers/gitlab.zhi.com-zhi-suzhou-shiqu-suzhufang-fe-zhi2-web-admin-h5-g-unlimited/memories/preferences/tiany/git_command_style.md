
- 不手工拼装 @{u}、head、tail、git status、git worktree list 或原始的 git rev-list --left-right --count 列（审计 P3-14 曾误读列顺序相反）。
- 改用包装脚本：用 git-ab.mjs 查询领先/落后，用 snapshot.ps1（worktree-snapshot）查询 worktree 状态。
- 给 git pull --rebase 与 git push 加 -q；需要摘要时仅显示 stdout 尾部，同时保留 stderr 与退出码，长输出记入 .task-state/git-<op>.log（P0-5，2026-11-13）。
- 父仓状态查询限定到具体子模块路径（git -C <parent> status --short <submodule>），绝不裸跑 git status --short。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "git_command_style",
  "source_extraction_id": "06b693a6f1db439290a7acc088d0b015",
  "version": 1,
  "memory_type": "preferences"
}
-->