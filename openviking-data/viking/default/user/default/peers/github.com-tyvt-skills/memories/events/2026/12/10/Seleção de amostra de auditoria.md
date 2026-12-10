# Seleção de amostra de auditoria（记录）
Em 2026-12-10, `memory_audit.py select` foi executado com sucesso e selecionou 20 memórias para auditoria entre 6199 memórias totais e 6198 elegíveis, gerando a lista de candidatos com hashes e URIs.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=github.com-tyvt-skills]**: usage: memory_audit.py [-h] {select,apply,stats} ...

OpenViking 记忆随机抽查审计

positional arguments:
  {select,apply,stats}

options:
  -h, --help            show this help message and exit
**user [peer=github.com-tyvt-skills]**: usage: memory_audit.py select [-h] [--n N] [--cooldown-days COOLDOWN_DAYS]
                              [--dry-run]

options:
  -h, --help            show this help message and exit
  --n N                 抽取条数(默认 5)
  --cooldown-days COOLDOWN_DAYS
                        冷却天数(默认 7)
  --dry-run             不输出正文全文
**user [peer=github.com-tyvt-skills]**: {
  "generated_at": "2026-12-10T14:56:33+08:00",
  "total_memories": 6199,
  "eligible": 6198,
  "picked": 20,
  "candidates": [
    {
      "uri": "viking://user/default/memories/entities/dota2helper技术/中文名词数据源与别名....
...
**user [peer=github.com-tyvt-skills]**: push_rc=0
select_rc=0
picked=20
162494ce4556f3da  viking://user/default/memories/entities/zentao_bug/zentao_bug_6956.md...

<!-- MEMORY_FIELDS
{
  "event_name": "Seleção de amostra de auditoria",
  "goal": "Registrar amostragem",
  "summary": "Em 2026-12-10, `memory_audit.py select` foi executado com sucesso e selecionou 20 memórias para auditoria entre 6199 memórias totais e 6198 elegíveis, gerando a lista de candidatos com hashes e URIs.",
  "ranges": "66-72,95",
  "source_extraction_id": "30b348a5fcaf4f46a06ad794dc0e3933",
  "version": 1,
  "memory_type": "events"
}
-->