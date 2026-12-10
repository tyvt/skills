# zh-slug-migrations.json（实体记录）


# zh-slug-migrations.json
该映射文件记录了 OpenViking 记忆 URI 重命名为中文文件名的映射。

## 内容
- 在 2026-12-10 报告就绪时，它包含 234 条映射。
- 每个生成的目标文件名都包含中文字符（`pure_no_cjk=0`）。
- 许多目标名称中保留了技术 slug 以便识别。
- 未报告全局重复的目标名称。

## 用途
- 它支撑了试点和批量的 `ov mv` 重命名。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "mapping_file",
  "name": "zh_slug_migrations",
  "source_extraction_id": "3e78768d58664eb18b45f9215bfd1eac",
  "version": 1,
  "memory_type": "entities"
}
-->