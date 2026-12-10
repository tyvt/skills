# fluxo de commit de submódulo（记录）


# fluxo de commit de submódulo

技术记忆（fluxo de commit de submódulo）。

- Segue a lista de verificação do skill submodule-commit sem escrever explicações e sem montar manualmente `@{u}`, `head` ou `tail`.
- Define `$env:GIT_EDITOR='true'` antes de cada commit; quando o checkout principal está em DETACHED, edita e commita no worktree da branch, verificando antes o worktree-snapshot.
- Antes de agir e novamente antes de push, verifica ahead/behind com o script encapsulado `node D:\repository\skills\submodule-commit\scripts\git-ab.mjs <worktree> --fetch <branch>` (saída `ahead=X behind=Y`), em vez de ler manualmente as colunas de `git rev-list --left-right --count` (auditoria P3-14: já leu `0 1` invertido e executou um rebase vazio extra).
- Se behind > 0, executa `git pull --rebase` antes de editar e antes de empurrar, com stash prévio de `env/.env` e `public/version.json` quando sujos.
- Reduz a saída do git (P0-5, 2026-11-13): adiciona `-q` a `git pull --rebase`/`git push`; quando precisa de resumo, trunca só o stdout com `| Select-Object -Last 15`, mantendo stderr e exit code completos, e salva saídas longas em `.task-state/git-<op>.log`.
- Consulta o status do repositório pai sempre limitado por caminho (`git -C <pai> status --short <submódulo>`), nunca `git status --short` puro, e prioriza o wrapper `git-ab.mjs` para status/pull em vez de montar comandos na hora.
- Roda lint com `node ../node_modules/eslint/bin/eslint.js <file> --ext .vue` (caminho conforme o repositório), depois `git add <file>` e `git commit -m "<type>(scope): <desc>"`.
- Quando precisa do hash do build, segue a ordem commit → build → verificação de `version.json.gitHash == git rev-parse HEAD`; se divergir, refaz o build e nunca aceita como "acceptable" (retrospectiva bug6520 O5).
- Em conflito de gitlink de submódulo, usa o commit descendente sem editar o ponteiro manualmente; empurra com `git push origin <branch>`.
- Após o push, faz `git -C <checkout principal> fetch origin <branch>` e alinha o checkout principal ao SHA recém-enviado sem editar arquivos diretamente em checkout DETACHED; no repositório pai, `git -C <pai> add <submódulo>` e `git commit`, com fetch e rebase antes do push.
- Confere os SHAs nas duas pontas com `git ls-remote origin <branch>`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "Fluxo de commit de submódulo",
  "source_extraction_id": "529c6f36823442809d56f92ddbe18448",
  "version": 1,
  "memory_type": "preferences"
}
-->


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->