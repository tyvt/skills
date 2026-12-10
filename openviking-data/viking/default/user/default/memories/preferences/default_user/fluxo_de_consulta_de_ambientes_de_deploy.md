# 摘要
- Para reproduzir bugs que precisam de endereço, conta ou senha, consulta primeiro o painel com `query_env.py <project> <env>` ou `/api/state`; não adivinha esses dados.
- Usa `frontend_url`, `backend_gateway`, `login_user` e `secret_ref` do registro de ambiente.
- Não grava senhas reais; `secret_ref` contém marcador e a senha é resolvida por ov_privacy e injetada em memória.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->