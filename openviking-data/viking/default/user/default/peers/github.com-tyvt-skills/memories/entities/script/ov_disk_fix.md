# ov 磁盘修补脚本集
用于修复 OpenViking 记忆中文内容缺失问题的一组临时磁盘修补与 sidecar 翻译脚本。

## 组成脚本
- `ov_fix_four_disk.py`（`C:/Users/Administrator/AppData/Local/Temp/ov_fix_four_disk.py`）：修复脚本编码行，执行四项磁盘修补，并复扫验证。
- `ov_resources_sidecar_zh.py`：新建的批量脚本，将 resources/sessions 的 sidecar 翻译为中文。
- `ov_sidecar_all_apply.py`：新建的批量应用脚本，用于应用 sidecar 修改。

## 背景与问题
- `ov_hop34_cand_apply.py` 在 import 时会执行主逻辑，导致非预期 APPLY 运行，因此改用独立磁盘修补脚本。
- 对 ASCII 路径的 bug_root_cause 记忆通过 API 回写仍触发 HTTP 409 冲突，需走磁盘直写。
- 预演日志反复显示 `APPLY False candidates 957 changed 0/1`，即 957 个候选中实际改动很少。

## 执行结果
- 2026-12-11 磁盘修补完成并输出 `done 4`。
- 三个 bug_root_cause 记忆与一个僵尸任务取消事件均确认含中文（cjk True）。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "script",
  "name": "ov_disk_fix",
  "source_extraction_id": "bd3ce4d5fd6345a5a4fe8a1b2e347cbc",
  "version": 1,
  "memory_type": "entities"
}
-->