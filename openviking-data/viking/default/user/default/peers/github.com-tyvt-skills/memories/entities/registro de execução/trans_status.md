# trans status.jsonl（实体记录）


# trans_status.jsonl
Arquivo de retomada usado por `ov_apply_trans.py` para registrar URIs já processados e o modo de escrita.

## Formato observado
- Cada linha registrada contém `uri`, `ok` e `mode`.
- As entradas exibidas usam `mode` igual a `api` e `ok` igual a `true`.

## Estado observado
- Em 2026-12-10, o final do arquivo mostrava sucesso para `viking://user/default/memories/entities/code_repository/yuanqu_v2h5.md`.
- Em 2026-12-10, o final do arquivo mostrava sucesso para `viking://user/default/memories/preferences/default/chain_handoff.md`.
- Em 2026-12-10, o final do arquivo mostrava sucesso para `viking://user/default/peers/gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited/memories/preferences/default/frontend_部署.md`.
- Em 2026-12-10, `clean_english_todo.json` continha `TOTAL 532`.

## Relação
- Fica em `TEMP/ov_disk_scan/trans_status.jsonl`.
- É usado para evitar reprocessar URIs já concluídos.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "registro de execução",
  "name": "trans_status",
  "source_extraction_id": "316f39b45c5946d082b1d714da731714",
  "version": 1,
  "memory_type": "entities"
}
-->
