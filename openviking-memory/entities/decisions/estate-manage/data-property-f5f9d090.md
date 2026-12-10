---
decision_id: estate-manage/data-property-f5f9d090
source_repo: estate-manage/data-property
commit_sha: f5f9d09081c7b44033c897c1d19e24d612b843bf
created: 2026-01-30
dedup_key: e7d52bf0594f587f
---

# refactor(feeCustomTypeGrp): 修改费用分配计算逻辑



- 将维修申请的金额计算方式从直接取amountY改为通过维修项明细累加costY
- 添加维修项明细查询逻辑以获取准确的预算金额
- 使用Stream API对维修费明细进行金额汇总计算
- 更新按维修金额占比分摊的权重计算方法
- 修复平均分摊模式下的金额分配逻辑
- 统一所有分摊计算方法中的金额来源一致性


<!-- MEMORY_FIELDS
{
  "version": 1
}
-->