（技术记忆摘要。）

- Prefere usar o script `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <repo>` para gerar o snapshot de worktree, sem montar manualmente `git status`, `git worktree list`, `@{u}`, `head` ou `tail`.
- Prefere executar o snapshot uma vez no início da rodada e, depois disso, verificar apenas os caminhos alterados, sem repetir `git status` completo.
- Prefere interpretar a linha que mostra o nome da branch como o local de checkout correspondente; se o checkout principal estiver `DETACHED`, prefere editar no worktree da branch, não no principal.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "Snapshots de worktree",
  "source_extraction_id": "30b348a5fcaf4f46a06ad794dc0e3933",
  "version": 1,
  "memory_type": "preferences"
}
-->