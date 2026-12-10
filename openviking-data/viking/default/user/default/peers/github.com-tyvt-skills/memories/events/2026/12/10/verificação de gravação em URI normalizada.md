# Aprovação do plano (plan-gate)（记录）
Em 2026-12-10, três URIs com espaços no nome (dsh_gate_workflow.md, 需求_1497_的消息读取契约.md, plano_suzhufang_c.md) tiveram o frontmatter de auditoria gravado em URIs normalizadas (espaço trocado por underscore), confirmado por HASH_OK e audit_status=valid. Três eventos apply foram registrados manualmente e o dia fechou com 20/20 aplicações contabilizadas e nenhuma pendente.
# 2026-12-10 (Thursday) ChatLog:
**assistant [peer=github.com-tyvt-skills]**: Key insight from history: space-URIs **do** get written, but the server normalizes the leaf (space→underscore), and the script's readback of the *original* URI shows no field → reports skip. The precedent (2026-11-28) is: verify the normalized URI has `audit_status=valid`, then backfill the apply event. Let me check the normalized counterparts of our 3.
**user [peer=github.com-tyvt-skills]**: === viking://user/default/memories/entities/padrão_técnico/dsh_gate_workflow.md ===
---
audit_status: valid
last_checked: 2026-12-10T15:25:45+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# Fluxo de portões de alteração DSH
O fluxo de portões DSH (plan-gate e orchestrator-gate) exige plano aprovado, confirmado pelo usuário e tarefas listadas antes de permitir alterações de código.

## Aprovação do plano (plan-gate)
- Por padrão exige `status: approved` e `human_confirmed: true` no frontmatter antes de aceitar edit/write/apply_patch/pwsh.
- `APPROVAL_FIELDS` (status, human_confirmed, review_verdict, review_score, reviewer, approved_sha256, approved_version, reviewed_at) são excluídos em `canonicalPlan`; `planSha` é o sha256 UTF-8 do texto canônico.
- Fluxo correto: escrever plano em Markdown → `orchestrate {op:"plan_review"}` → `ask_user_question` → definir frontmatter aprovado → repetir a alteração.

=== viking://user/default/memories/entities/padrão_técnico/需求_1497_的消息读取契约.md ===
---
audit_status: valid
last_checked: 2026-12-10T15:26:46+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# Contrato de leitura de mensagens da demanda 1497
Cartão técnico sobre o suporte de `readFlag` para anúncios no backend property da demanda 1497 do ZenTao.

## Limitações Do Contrato
- `SysMsgVo` (`common-framework-api/.../SysMsgVo.java:27-198`) não tem `readFlag` nem `msgRangeId`.
- `updateReadFlag` (`MsgRangeServiceImpl.java:138-145`) pertence ao domínio MsgRange e o `msgId` de anúncio não é a mesma entidade, então não pode ser aplicado diretamente a anúncio.

=== viking://user/default/memories/entities/convenção_de_trabalho/plano_suzhufang_c.md ===
---
audit_status: valid
last_checked: 2026-12-10T15:27:46+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---
# Planejamento 苏住房C
O planejamento 苏住房C define a sequência obrigatória antes de alterações de código ou estilo.

## Regras de escrita
- Para alterações de codificação/estilo, primeiro deve-se gerar um plano antes de gravar mudanças; um `todo_write` com arquivos/etapas marcados como in_progress/pending é exigido antes da primeira escrita em qualquer projeto/cwd.
- O diretório de planos usado em 苏住房C é `D:/plan/苏住房C`; o modelo exige evidências `file:line` e seções de implementação, rollback, validação e escopo.
- O gate de escrita exige que a sessão liste o plano com `todo_write` antes de repetir qualquer edição.
**assistant [peer=github.com-tyvt-skills]**: All 3 writes **did land** — at normalized URIs (space→underscore), each with `audit_status: valid`, correct `last_checked` timestamp, and `verdict_note`. This matches the documented precedent: the script reports "skip" only because it reads back the original space-URI. Let me verify body-hash consistency, check how stats computes coverage, and get the exact backfill event format.
**user [peer=github.com-tyvt-skills]**: HASH_OK | status= valid | dsh_gate_workflow.md
HASH_OK | status= valid | 需求_1497_的消息读取契约.md
HASH_OK | status= valid | plano_suzhufang_c.md
=== sample historical backfill event ===
{"at": "2026-11-28T17:04:24+08:00", "uri": "viking://user/default/memories/preferences/user/z-paging com fixed desativado.md", "action": "apply", "verdict": "valid", "note": "写入落盘于规范化URI(z-paging_com_fixed_desativado.md, 空格→下划线), 原URI回读无字段故脚本未自动记账; 已核实normalized处audit_status=valid/last_checked=2026-11-28, 正文哈希一致, 补记apply事件。"}
=== stats ===
{
  "total": 6215,
  "checked": 5587,
  "coverage_pct": 89.9,
  "breakdown": {
    "valid": 5587,
    "invalid": 0,
    "unchecked": 628,
    "invalid_date": 0
  }
}
**assistant [peer=github.com-tyvt-skills]**: All 3 writes verified **HASH_OK + audit_status=valid** at the normalized URIs. Per the documented precedent (2026-11-28), the resolution is to backfill apply events noting the normalization, since the script can't auto-account for space-URIs. Let me append the 3 backfill events.
**user [peer=github.com-tyvt-skills]**: backfilled 3 events
today apply accounted: 20 / 20; missing: 0

<!-- MEMORY_FIELDS
{
  "event_name": "verificação de gravação em URI normalizada",
  "goal": "confirmar gravação auditada",
  "summary": "Em 2026-12-10, três URIs com espaços no nome (dsh_gate_workflow.md, 需求_1497_的消息读取契约.md, plano_suzhufang_c.md) tiveram o frontmatter de auditoria gravado em URIs normalizadas (espaço trocado por underscore), confirmado por HASH_OK e audit_status=valid. Três eventos apply foram registrados manualmente e o dia fechou com 20/20 aplicações contabilizadas e nenhuma pendente.",
  "ranges": "55-81",
  "source_extraction_id": "d8eafe42a93946c0ad1f75ecb103db94",
  "version": 1,
  "memory_type": "events"
}
-->