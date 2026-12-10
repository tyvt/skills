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

## Validação e confirmação
- A validação front-end exigia verificação em dispositivo real com agent-browser, gravação/captura de tela e confirmação da pessoa usuária antes de commit/push/ZenTao.
- Perguntas sobre commit não deviam ser feitas na rodada de confirmação do plano.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->