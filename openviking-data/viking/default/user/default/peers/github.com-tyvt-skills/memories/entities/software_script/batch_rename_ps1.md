# batch rename.ps1（实体记录）


# batch_rename.ps1
一个用于把 OpenViking 记忆 URI 批量重命名为中文文件名的 PowerShell 脚本。

## 位置
- 创建于 `C:\Users\Administrator\.dsh\cache\memory-audit\batch_rename.ps1`。

## 行为
- 它一次调用一个文件的 `ov mv`。
- 它逐文件记录成功与失败。
- 它跳过断点日志中已记录的条目。
- 它支持从已记录的进度恢复。

## 范围
- 它用于三个试点成功后剩余的 231 条重命名条目。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_script",
  "name": "batch_rename_ps1",
  "source_extraction_id": "3e78768d58664eb18b45f9215bfd1eac",
  "version": 1,
  "memory_type": "entities"
}
-->