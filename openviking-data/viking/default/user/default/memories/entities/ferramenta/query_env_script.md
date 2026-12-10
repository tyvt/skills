# query_env.py (deploy-env)（记录）


# query_env.py (deploy-env)
Script de consulta somente leitura do registro de ambientes de deploy, com `registry.sqlite` no mesmo diretório do script, saída em JSON UTF-8 e uso típico em consultas de ambientes.

## Uso e correspondência
- Uso: `PYTHONIOENCODING=utf-8 python D:\repository\skills\deploy-env\query_env.py <project> <env>`; o doc também cita `python query_env.py portal test` e `python query_env.py fdc-v3 prod`.
- `load()` executa `SELECT project,env,port,port_base,dist_root,backend_gateway,frontend_url,login_user,login_selector,secret_ref,status FROM env_registry WHERE project=? AND env=?`, com correspondência exata.
- O argumento `project` deve ser o nome de exibição chinês, por exemplo `苏州市区租赁一件事H5`, e não a `project_key` `suzhou-lease-h5`; usar a key gera `未找到 project=... 的环境记录`.
- Para `suzhou-lease-h5`/`local`, `login_user` e `secret_ref` eram nulos e `resolve_note` foi `secret_ref 格式非法，未解析`.

## Saída
- Campos retornados: `port`, `port_base`, `dist_root`, `backend_gateway`, `frontend_url`, `login_user`, `login_selector`, `secret_ref`, `secret_ref_path`, `status`, `password_resolved` e `password`.
- O script lê somente o registro; quando não encontra a linha, retorna `{"error": ...}` com exit 1.
- Para reprodução de bug que exige endereço, conta e senha, consultar primeiro o painel (`query_env.py` ou board `/api/state`) e nunca adivinhar.

## Resolução de senha
- `secret_ref` segue o formato `{{ov_privacy:<path>}}`, com o caminho extraído entre as chaves; `resolve_password()` deriva apenas `deploy_env/<project>/<env>/password`.
- Sem `login_user`, o resultado é `password_resolved=false` e `password=null`, sem valores falsos.
- Com `login_user`, a senha real deve ser resolvida pelo agente via OpenViking/ov_privacy; o script nunca embute senha em texto claro.

## Ressalvas de execução
- Nesta máquina os comandos rodam em shell parecido com Bash (`niu -c`), então sintaxe PowerShell como `$env:...; & 'python.exe'` falha com `syntax error near unexpected token &`.
- Usar sintaxe Bash para o comando de consulta.


<!-- MEMORY_FIELDS
{
  "category": "ferramenta",
  "name": "query_env_script",
  "source_extraction_ids": [
    "c7a702b5fadd4ae2a1e68b36f63588da",
    "fe24d887fe5342169556eb7cb71eb47a"
  ],
  "version": 1,
  "memory_type": "entities"
}
-->