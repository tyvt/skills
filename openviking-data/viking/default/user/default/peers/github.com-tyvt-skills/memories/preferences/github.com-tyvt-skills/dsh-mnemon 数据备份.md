- 对 `~/.mnemon/documents/` 采用复制快照而非软链接备份到 skills 仓（如 `memory-backup/documents/`），把 `index.json` + `active/*.md` 作为普通文件提交，内容进 git、可追溯、工作区不持续 dirty。
- 不用软链接：junction 会让 `git status` 长期 dirty、`git add -A` 易误提交记忆内容；symlink 在 `core.symlinks=true` 下只记路径指针、不备份内容，换机或断链即失效。
- 用户确认快照内容都可以提交，希望定期做快照并推送；代价是需要手动或定时同步（如 robocopy）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "dsh-mnemon 数据备份",
  "source_extraction_id": "5046360d0bf74e72945f71014d66b08b",
  "version": 1,
  "memory_type": "preferences"
}
-->