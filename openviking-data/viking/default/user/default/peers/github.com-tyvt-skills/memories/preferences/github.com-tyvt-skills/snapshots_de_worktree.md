# 摘要
- Prefere usar o script `pwsh -File D:\repository\skills\worktree-snapshot\scripts\snapshot.ps1 -Repo <repo>` para gerar o snapshot de worktree, sem montar manualmente `git status`, `git worktree list`, `@{u}`, `head` ou `tail`.
- Prefere executar o snapshot uma vez no início da rodada e, depois disso, verificar apenas os caminhos alterados, sem repetir `git status` completo.
- Prefere interpretar a linha que mostra o nome da branch como o local de checkout correspondente; se o checkout principal estiver `DETACHED`, prefere editar no worktree da branch, não no principal.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->