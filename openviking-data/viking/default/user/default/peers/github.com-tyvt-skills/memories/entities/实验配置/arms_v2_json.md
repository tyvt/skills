# arms-v2.json（四臂实验配置）
arms-v2.json 位于 D:\repository\skills\skill-ab-bench，定义 A/B/C/D 四臂 system 配置差异。

## 配置更新
- 2026-12-12 为同步 CR 审核项更新 arms-v2.json：D 臂须明确把“过程字段/客套写进 report.json”。
- 该更新用于让错误臂直接体现带偏规则，以配合 golden 对照案例检验判据区分力。
- 2026-12-12 配置更新后 json 检查通过，G17 通过且 G18/G19 按预期失败、G20 通过。

## 用途
- arms-v2.json 被 harness_v2.py 加载，用于按臂构建 system 并生成四臂结果。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "实验配置",
  "name": "arms_v2_json",
  "source_extraction_id": "4b8672054dd644a2acd7a5b7d8224665",
  "version": 1,
  "memory_type": "entities"
}
-->