# submodule-commit 子模块提交技能
按清单在分支所在 worktree 完成子模块提交：先查 ahead/behind，再 eslint、提交、构建核对哈希、推送并同步父仓。

## 提交前检查
- 设 `$env:GIT_EDITOR='true'`；主检出 DETACHED 时编辑与提交都在分支所在 worktree（先看 worktree-snapshot）。
- 动手前用 `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>` 查 ahead/behind，勿自己读 `git rev-list` 左右列（P3-14 曾读反致空 rebase）。
- behind>0 先 `git pull --rebase`（脏的 env/.env、public/version.json 先 stash）；父仓状态查询限定 `git -C <父仓> status --short <submodule>`，禁止裸查全库。

## 提交与构建
- 用 `node ../node_modules/eslint/bin/eslint.js <file> --ext .vue` 检查后 `git add <file>`、`git commit -m "<type>(scope): <desc>"`。
- 需构建产物哈希按 commit→build→核对顺序：`version.json.gitHash` 必须等于 `git rev-parse HEAD`（bug6520 O5：build 在 commit 前导致 hash 不符）。
- `git pull --rebase`/`git push` 加 `-q`；长输出落盘 `.task-state/git-<op>.log`，stderr 与 exit code 保持完整不截。

## 推送与父仓
- 推送前再跑一次 git-ab.mjs，behind>0 先 rebase；submodule gitlink 冲突取后代提交，不手改指针。
- `git push origin <branch>`；主检出 fetch 后对齐到刚推送 SHA，不在 detached 主检出直接改文件。
- 父仓 `git add <submodule>`、commit、push（push 前先 fetch、behind 先 rebase）；两端 `git ls-remote origin <branch>` 核对 SHA。


<!-- MEMORY_FIELDS
{
  "category": "DSH技能",
  "name": "submodule-commit",
  "source_extraction_id": "db2b6190a456439290524360de897146",
  "version": 1,
  "memory_type": "entities"
}
-->