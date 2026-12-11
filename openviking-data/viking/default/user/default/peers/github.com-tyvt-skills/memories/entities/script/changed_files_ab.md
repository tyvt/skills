# changed files ab.py（实体记录）
Script de teste A/B offline em `D:\repository\skills\scripts\memory-pipeline\changed_files_ab.py` que compara a linha de base do `ov find` com a reordenação por palavras de caminhos de arquivos alterados, simulando a ausência de filtro de frontmatter.

## Finalidade
- Comparar `ov find` (linha de base) contra a reordenação por termos de caminho de `changed_files`.
- Simular o consumo quando o filtro de frontmatter não está disponível.

## Âncoras
- `data-property`: `viking://user/default/memories/entities/bug_root_cause/estate-manage/data-property-2aea534b-bug_root_cause.md`, consulta "RLockUtil 分布式锁 死锁 redisson".
- `delete-id`: `viking://user/default/memories/entities/bug_root_cause/删除_ID_不匹配.md`, consulta "AppropriateTable planDetailId fundPlanDetailId 删除 null".
- `zs-table`: `viking://user/default/memories/entities/bug_root_cause/-2-0/zhi2-web-admin-666278cd-bug_root_cause.md`, consulta "zs-table fill-height 表格底部空白".
- `decision-range`: `viking://user/default/memories/entities/bug_root_cause/-G/zhi1-web-admin-0ae4ef90-bug_root_cause.md`, consulta "DecisionRangeTable rowSelectable 表决范围".

## Funções
- `ov_find(query, limit=12)` executa `ov find` com `-n` em `viking://user/default/memories/entities/` e extrai URIs `.md` dos resultados.
- `ov_read_meta(uri)` obtém metadados do arquivo por meio de `ov read`.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "changed_files_ab",
  "source_extraction_id": "3474fd06257945169c07225454c8afe7",
  "version": 1,
  "memory_type": "entities"
}
-->