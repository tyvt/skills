# 摘要
- Prefere seguir a checklist de `submodule-commit` sem escrever explicações e sem montar manualmente `@{u}`, `head` ou `tail`.
- Prefere definir `$env:GIT_EDITOR='true'` antes de commitar.
- Prefere verificar ahead/behind com `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>`, antes de editar ou commitar e novamente antes de push, em vez de ler colunas de `git rev-list --left-right --count`.
- Prefere usar `git pull --rebase` e `git push` com `-q`, limitar qualquer resumo ao stdout e preservar stderr e exit code completos; logs longos devem ir para `.task-state/git-<op>.log`.
- Prefere limitar consultas de status do repositório pai ao caminho do submódulo com `git -C <pai> status --short <submódulo>`, sem `git status --short` solto.
- Prefere resolver conflitos de gitlink do submódulo adotando o commit descendente, sem editar o ponteiro manualmente.
- Prefere, após commit, executar build e conferir `version.json.gitHash == git rev-parse HEAD`, refazendo o build se houver divergência.
- Prefere alinhar o checkout principal ao SHA enviado e concluir a verificação final com `git ls-remote origin <branch>` nas duas pontas.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->