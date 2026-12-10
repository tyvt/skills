# Normalização de URI com espaços no OpenViking（记录）
O ov CLI e o servidor OpenViking normalizam nomes de leaf com espaços ou `~` (espaço vira underscore, `~` é truncado), fazendo a escrita na URI original parecer falha quando na verdade gravou numa cópia com underscore.

## Gatilho e sintomas
- URIs com espaços em nomes de pasta ou arquivo (ex.: `padrão técnico`, `convenção de trabalho`) não devolvem frontmatter ao reler a URI original (audit_status=None), e o script relata skip ou write_failed_or_unverified.
- REST `/api/v1/content/write`, MCP write/edit e escrita direta via CLI retornam ok, mas a uri da resposta usa o nome com underscore; a URI original fica sem alteração.
- `ov write --wait` trava por causa do embedding (Ollama bge-m3-ov); nunca usar --wait ao gravar, ou usar processing_mode=vectors_only.

## Resolução verificada (precedente 2026-11-28, revificado 2026-12-10)
- A gravação realmente acontece na URI normalizada (espaço vira underscore); basta reler essa URI para confirmar `audit_status`, `last_checked` e `verdict_note`.
- Após validar o hash do corpo (HASH_OK), registrar manualmente o evento apply explicando que a gravação ficou na URI normalizada e o script não contabilizou a URI original.
- Em 2026-12-10, três URIs (dsh_gate_workflow.md, 需求_1497_的消息读取契约.md, plano_suzhufang_c.md) estavam HASH_OK e audit_status=valid; após registrar 3 eventos, o dia fechou 20/20 aplicações contabilizadas e nenhuma pendente.
- Não repetir `ov write`, MCP write/edit ou REST write sem mudança de método, pois geram novas cópias-lixo com underscore.

## Ferramentas relacionadas
- O fluxo select/apply/stats de `memory_audit.py`; apply em :280 usa `ov write --wait` (ponto de travamento), :256 compara hash e :299 chama audit_event.
- O resultado da gravação fica em `C:/Users/Administrator/.dsh/cache/memory-audit/result.json` (uri, verdict, note, body_sha256_16).


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "padrão técnico",
  "name": "ov_uri_normalization",
  "source_extraction_id": "d8eafe42a93946c0ad1f75ecb103db94",
  "version": 1,
  "memory_type": "entities"
}
-->