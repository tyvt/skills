# 摘要
- Run worktree-snapshot once at the start of a session instead of hand-assembling `git status`, `git worktree list`, `@{u}`, `head`, or `tail` commands.
- Treat its output as the session start snapshot; after that, only recheck the paths changed in the current session.
- Use the row with a branch name to identify that branch's checkout; when the main checkout is DETACHED, modify the branch's worktree.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->