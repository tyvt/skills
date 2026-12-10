---
decision_id: -G/zhi2-web-admin-a1ec04bd
source_repo: 苏住房G/zhi2-web-admin
commit_sha: a1ec04bd0c250ab6892a0f9696241005c83cb46e
created: 2026-10-27
dedup_key: 44c128a910087900
---

# bug 5762 【苏住房本地测试环境】首页-B端用户登录，马上办的图表显示不全，但页面滚动条已滚到底部



根因：卡片内各块高度全部写死（stat 93px*2 + bottom min-height 150px = 352px），
实际可用高度仅约 241px，溢出部分被 SectionCard 的 overflow:hidden 直接裁掉，
所以滚动条到到底部仍缺一块。

修复：
- RepairPanel 环形图改为 height=100%，由 .rp__donut 从卡片层传递高度约束，
  EChartsBox 内含 ResizeObserver 会按新尺寸重绘；
- .rp__grid 用 grid-auto-rows: minmax(62px, 93px) + .rp__bottom/.rp__mini-row
  设最小阈值，空间不足时等比压缩而不是溢出；
- PublicBenefit 同一行同一问题，环形图与布局同步对齐（176px -> 100%）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->