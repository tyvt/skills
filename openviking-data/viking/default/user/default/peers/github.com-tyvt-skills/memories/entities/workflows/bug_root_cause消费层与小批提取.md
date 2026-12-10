# bug_root_cause消费层与小批提取

bug_root_cause消费层与小批提取 é a cadeia de trabalho do github.com-tyvt-skills que valida a recuperação do consumidor, mescla o rerank no tronco e extrai memórias bug_root_cause em pequenos lotes com reindex em segundo plano.

## Identidade E Objetivo
- chain_id=bug_root_cause消费层与小批提取; maxHops=10 (padrão da skill), avançou até hop18 em 2026-12-10.
- Objetivo original: 20-30 lotes pequenos bug_root_cause, cada lote com reindex em segundo plano (--mode semantic_and_vectors --wait false), --fallback-grep ligado por padrão; rerank do consumidor mesclado no tronco.
- Critério de conclusão: 7 entradas escritas + glob≥20 + repetir find vs rerank com melhora do find; execução total (141 repositórios) e retrofit (405 decisões) suspensos.
- 7 URI alvo: 太仓一网通办H5 -H5-c27be0a2 (c27be0a2), 惠山二期H5 -H5-ca03a468 (ca03a468), 无锡市区小程序 zhi2-mobile-admin-h5-c-unlimited (43cac42c), 苏住房C zhi2-mobile-shimin (1ffe880b), 防汛C端 -C--3dee5abd (3dee5abd, issue=6457), 检测V3后端 -V3--c57b437e (c57b437e), 监测V3 -V3-87b10c4e (87b10c4e).

## Ferramentas E Validação
- extract_decisions.py commit c93b060cf (remove --wait, adiciona changed_files de bug_root_cause e --cat); rerank_memories.py e changed_files_ab.py commit 9286d0212; extract_state.json e changed_files_ab_report.json não enviados.
- rerank_memories.py:279-292: find + grep automático (pool<4), parsing de URI quebrada, preservação de caixa, rerank por path+title; --fallback-grep dispara quando top≤5 e todo path_score=0; pick_grep_patterns não pode ser tudo minúsculo (RLockUtil deu 0 acerto).
- A/B (changed_files_ab.py, 6 amostras): classe zs-table #6→#2; find 1/4 e rerank 4/4 (hop2/4 consistentes); em todos entities/ anchor_not_in_pool=3; RLockUtil combinou errado → data-property #1, pool de zs-table ampliado para 4 no rerank.
- ov overview bug_root_cause/ só lista delete_id_mismatch, grep acha arquivos novos, find da subárvore costuma dar 1-2 falsas correspondências; URI de grep ov em bug_/root_cause.md quebra e exige extract_viking_uris (já no rerank).

## Progresso E Bloqueio
- hop2 (2026-12-10): grupo zhi2-web-admin escreveu 12 entradas com verify_failed=0 e enviou reindex; rerank 4/4 mas find 1/4; glob da subárvore fixo em 18.
- hop3 (09:47-09:51): dry-run confirmou 7 entradas (repos=141 written=7 skipped=0, inclui -C--3dee5abd issue=6457, -V3--c57b437e, -V3-87b10c4e); escrita real em -H5-c27be0a2 deu API Error, duas tentativas falharam com traceback (extract_decisions.py:516).
- Causa raiz: bloqueio de reindex/índice da subárvore (não só fila pending; sonda de escrita MCP também busy); com bloqueio não limpo, não repetir extract, não esperar pending por 8 min, não rodar extract não-dry-run, não escrever via MCP manual, não alterar código de produção.
- De hop4 a 16 (2026-12-10 18:14-18:43): sondas _probe-hop*.md busy, glob oscilou 18→23→17, as 7 URI seguem NOT_FOUND (-H5-c27be0a2 confirmado ausente), ov task list com vários session_commit running e content_write pending (stderr registrado); gate de build bloqueado por falta de package.json (código-fonte não alterado); retomadas agendadas a cada ≤30s.
- hop17 (18:45, documento de handoff): sonda _probe-hop17.md busy; glob da subárvore 17 (anterior 23, prevalece esta rodada); reindex 0, session_commit running×3, muito content_write pending; extract/reindex/changed_files_ab não-dry-run não executados; reindex bloqueia a subárvore inteira e ov overview atrasa em relação ao glob. hop18 (18:46): sonda _probe-hop18.md passou de NOT_FOUND para gravada com sucesso (11 bytes); glob segue 17; tarefas continuam running/pending; extract/reindex/AB ainda não executados.

## Restrições E Aceitação
- Camada de consumidor contorna a busca hierárquica; reindex atualiza o vínculo L1 na direção "find nativo utilizável" e limita a lotes pequenos; sem keywords/BM25 locais, usar lotes pequenos + rerank; ov find em todos entities/ costuma perder âncoras, limitar a bug_root_cause/ ou usar rerank.
- Não enviar/remover extract_state.json (7 entradas não escritas, estado não avançou); workspace D:\repository\skills; documentos de handoff D:\plan\skills\HANDOFF-CHAIN-bug_root_cause消费层与小批提取-hop*.md; âncora $env:TEMP\extract-dry7.txt.
- Cada hop: ler §2/§4, relatar, rodar sonda de escrita MCP; se desbloqueado, --cat bug_root_cause --limit 7 + reindex em segundo plano + glob≥20 + find/rerank; se busy, agendar continuação ≤30s e priorizar extract --wait.
- Aceitação: comparar 5-10 âncoras entre find cru top5 e rerank top5; meta é o find nativo trazer a nova URI ao top5 após reindex e o rerank elevar de forma estável o âncora correto.

<!-- MEMORY_FIELDS
{
  "category": "workflows",
  "name": "bug_root_cause消费层与小批提取",
  "source_extraction_id": "1bcf45a51b84461c9a9ef39b061b0794",
  "peer_id": "github.com-tyvt-skills",
  "version": 9,
  "memory_type": "entities"
}
-->