# Zentao Bug 7194 身份证号双重加密
禅道 7194（后端 estate-manage）2026-12-03 只读诊断，代码未改动。

## 根因与影响
- `64hex + is_encrypted=0` 被二次加密成 160hex，超出 `t_decision_player.id_number` 宽度 64，导致权重更新批量保存失败。
- 用户要求写侧根因而非幂等性。

## 处置
- 运维需执行 `UPDATE is_encrypted=1`。
- 详情见 `tech_doc/bug7194_root_cause`。


<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7194",
  "source_extraction_id": "4bd5ac21eb924c0dac99588df8d82967",
  "version": 1,
  "memory_type": "entities"
}
-->