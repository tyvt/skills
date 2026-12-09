# Gate de plano antes de alterações de código
Regra global do orquestrador registrada em 2026-12-09: toda alteração de código ou estilo exige plano e lista de tarefas antes da gravação em disco.

## Regra
- Mudanças de codificação ou estilo devem primeiro produzir um plano e só depois ser gravadas ("编码/样式改动必须先出计划，再落盘").
- Antes da primeira alteração é obrigatório chamar `todo_write` com as tarefas da rodada (etapas múltiplas devem ser marcadas `in_progress`/`pending`) e repetir a edição depois.
- A cobertura é global: vale para qualquer projeto e qualquer diretório de trabalho, não só o repositório estate-manage.

## Aplicação prática
- O gate bloqueou em 2026-12-09 a escrita de `D:\plan\estate-manage\self-decision-range-compat-20261209.md` até existirem plano e `todo_write`.
- Para projetos Java como estate-manage, a linha de base de compilação é Maven (`mvn.cmd -pl zhi2-autonomy/zhi2-autonomy-server -am install -DskipTests`), não npm.

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "change_plan_gate",
  "source_extraction_id": "2cacfc69e0d94b429ad09c66bcd77f9c",
  "version": 1,
  "memory_type": "entities"
}
-->