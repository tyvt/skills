# 雪花ID精度丢失缺陷
记录 2026-11-03 远端提交中 19 位雪花 ID 经 Number 转换丢失精度的问题与验证。

## 根因与影响
- 2026-11-03：19 位雪花 ID（eventId/templateItemId/complexId）经 JS `Number()` 精度丢失（2117093674846941186→2117093674846941200），后端报“预警不存在”。

## 修复与验证
- `submitInspectionRemote` 改 `String()` 后 save/submit/detail 全 200。
- string id 下 API 直验：save/submit→200，detail 返回 `inspectionNo=XZXJ20261103000005`、`complexName=天地华城小区`、items 填 8。

<!-- MEMORY_FIELDS
{
  "category": "缺陷",
  "name": "雪花ID精度丢失缺陷",
  "source_extraction_id": "b8fc5ba1032e482d9bad4a3f724185bb",
  "version": 1,
  "memory_type": "entities"
}
-->