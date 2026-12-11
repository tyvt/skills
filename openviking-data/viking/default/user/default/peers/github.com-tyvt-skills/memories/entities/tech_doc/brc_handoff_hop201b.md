# 记录：Registro de handoff hop201b da cadeia bug root cause
Este registro documenta a sessão hop201b do github.com-tyvt-skills na cadeia de extração em pequenos lotes da camada de consumo bug_root_cause, em 2026-12-11, focada na causa raiz da falha de reranqueamento do changed_files_ab.

## Causa Raiz e Métricas
- `ov find` quebra URIs em várias linhas; o analisador exigia `.md` na mesma linha e perdia correspondências.
- `zs-table` já era semanticamente #1, então o reranqueamento não podia melhorá-lo; `decision-range` ficou fora do pool (base#None/rerank#None).
- `changed_files_ab_report.json`: improved=0, worse=0, same=3, anchor_not_in_pool=1; `sort_key = baseline_rank - 4*path_bonus`, sem filtro de frontmatter.
- data-property: pool=9, base#1/rerank#1; delete-id: pool=8, base#1/rerank#1; zs-table: pool=7, base#1/rerank#1.

## Reindex e Arquivos
- admin_reindex 1e01a034 executou cerca de 62,7s em 2026-12-11 00:21-00:22 UTC; a tarefa 2295 ficou enfileirada em bug_root_cause.
- A tarefa 25cf1ec0 foi cancelada como "manual hop201 lock clear" (scanned_records=33, rebuilt_records=26).
- A tarefa bde5fbf3 falhou em `-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md` com "Failed to enqueue reindex processing".
- Varredura MCP confirmou 24 arquivos `.md` em `viking://user/default/memories/entities/bug_root_cause`.

## Plano e Revisão
- Foi criado `D:\plan\skills\hop201-parse-multiply.md` para corrigir a análise de URIs quebradas e aumentar `path_bonus` visando improved>0, com novo teste da amostra zs-table #6→#2 em `entities/`.
- `C:\Users\Administrator\AppData\Local\Temp\hop201b-plan-review.json`: verdict=pass, score=68, p0_count=0, reused=false, model_used=cursor/grok-4.7@256k.
- A revisão apontou P1: tratar URIs vazias/quebradas para `#anchor` e `path_bonus`, incluir testes unitários e o caso #1, e prever backup/recuperação ao elevar path_bonus de 4 para 10.

## Próximos Passos
- Corrigir o analisador de URI com seleção correta de fragmento, removendo apenas espaços em branco do meio.
- Validar improved>0 com as quatro âncoras e anchor_not_in_pool==0, com no máximo 10 iterações de verificação.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "tech_doc",
  "name": "brc_handoff_hop201b",
  "source_extraction_id": "91d42f203b4e49639ea6f6a32aafad87",
  "version": 1,
  "memory_type": "entities"
}
-->