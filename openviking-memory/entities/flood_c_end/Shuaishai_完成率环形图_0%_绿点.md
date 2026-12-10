# Shuaishai 完成率环形图 0% 绿点
苏州住房防汛 C 端首页的双公示完成率环形图在完成率为 0 时仍会渲染一个小绿点，这是由 stroke-linecap: round 与 stroke-dasharray "0, 100" 的组合导致的。

## 现象
- 双公示排名表的完成率列（src/pages/home/index.vue 第 641-647 行）会为 r.pct 显示一个 SVG 环形图和一段百分比文本
- 当 r.pct = 0 时，该环形图仍会渲染一个小绿点（seg-emerald / $emerald #059669），而不是空环
- 双公示卡片在 B 端被隐藏（第 611 行的注释）

## 根因
- 环形图片段 .donut-seg 使用了 stroke-linecap: round（第 810 行），因此即使 stroke-dasharray "0, 100" 也会绘制一个圆形端帽点
- 模板绑定 :stroke-dasharray="r.pct + ', 100'"（第 644 行）；当 r.pct = 0 时，它变为 "0, 100"
- r.pct 计算为 num(row.completionRate ?? row.progress) ?? 0（第 332 行），当缺失或为零时结果为 0
- 数据范围：historical-total 标签页使用 stats.sunshine，current-month 标签页使用 statsCur.sunshine（第 322-326 行）

## 状态
- 于 2026-12-07 通过检查 src/pages/home/index.vue（修订版本 bae8e3d）的代码完成诊断
- 基于部署环境的复现和书面修复方案仍处于待办状态，尚无已确认的修复或 commit

<!-- MEMORY_FIELDS
{
  "category": "flood_c_end",
  "name": "completion_rate_ring",
  "source_extraction_id": "d5f16d90e926469dbe534b6badf2421b",
  "version": 1,
  "memory_type": "entities"
}
-->