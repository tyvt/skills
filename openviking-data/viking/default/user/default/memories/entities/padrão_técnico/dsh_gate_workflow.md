# dsh gate workflow（实体记录）

---
audit_status: valid
last_checked: 2026-12-10T15:25:45+08:00
verdict_note: 抽检-具体file-line证据核对一致(spot-check SysMsgVo无readFlag/flood-token-v1@request.ts-208等),无隐私泄露/测试垃圾/幻觉
---

# dsh_gate_workflow

技术记忆（dsh_gate_workflow）。

# Fluxo de portões de alteração DSH
O fluxo de portões DSH (plan-gate e orchestrator-gate) exige plano aprovado, confirmado pelo usuário e tarefas listadas antes de permitir alterações de código.

## Aprovação do plano (plan-gate)
- Por padrão exige `status: approved` e `human_confirmed: true` no frontmatter antes de aceitar edit/write/apply_patch/pwsh.
- `APPROVAL_FIELDS` (status, human_confirmed, review_verdict, review_score, reviewer, approved_sha256, approved_version, reviewed_at) são excluídos em `canonicalPlan`; `planSha` é o sha256 UTF-8 do texto canônico.
- Fluxo correto: escrever plano em Markdown → `orchestrate {op:"plan_review"}` → `ask_user_question` → definir frontmatter aprovado → repetir a alteração.
- `plan_review` pertence a PLAN_WRITE_TOOLS e não é bloqueado; o gate procura o plano do sessionId ou qualquer plano liberado no diretório.

## Estado de revisão (E2)
- A verificação E2 é warn-only por padrão (`enablePlanReviewGuard=2`); nível 1 rejeita e nível 0 desativa.
- Quando ativa, exige `verdict=pass`, `stale=false`, `plan_sha256` atual, `approved_sha256` igual a `latest.plan_sha256` e `approved_version` igual a `latest.version`.
- `_review.json` ausente ou corrompido causa block fail-safe, obrigando nova revisão.

## Execução da primeira alteração (orchestrator-gate)
- Antes da primeira alteração em qualquer projeto ou cwd, é obrigatório listar plano com `todo_write` (todos in_progress/pending).
- `npm run build` e comandos devem passar por `orchestrate {op:"full"}` (generate_command→security_guard→_run_pwsh); pwsh direto no host é proibido.
- `op:"tool"` apenas processa texto e não executa comandos pwsh.

## Localização do plano
- Diretório padrão `D:\plan\<nome do workspace>\<sessionId>.md`, com `DSH_PLAN_ROOT` como alternativa e fallback para `<root>/.plan`.

<!-- MEMORY_FIELDS
{
  "category": "padrão técnico",
  "name": "dsh_gate_workflow",
  "source_extraction_id": "4634029c09ad4853bffeab179c5c7993",
  "version": 1,
  "memory_type": "entities"
}
-->
