- 验证门槛：所有 `*.ps1` ParseFile 无错、`python -m py_compile` 通过；verify 用上一轮 `ab-full.json` 已知输出回归（尤其修复过的 case-insensitive bug 不回归）。
- 四臂 DryRun 校验臂数×卡数×seed 且 A/B/C/D system 内容差异符合定义；smoke 要求 format_error=0、bootstrap CI 非退化。
- 统一卡数/seed、失败重跑和 format_error 归零规格须在计划与 REPORT-v2 中统一。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "技能A/B验证门槛",
  "source_extraction_id": "95ee077ef07a4dea95fd97627ef99d26",
  "version": 1,
  "memory_type": "preferences"
}
-->