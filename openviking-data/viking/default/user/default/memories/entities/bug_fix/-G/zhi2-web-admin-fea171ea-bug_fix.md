---
decision_id: -G/zhi2-web-admin-fea171ea-bug_fix
source_repo: 苏住房G/zhi2-web-admin
commit_sha: fea171ea7b4b9c8824a3fe76f59c5a596a2e4cef
created: 2026-10-27
dedup_key: bug_fix:9b54907e0d87ba77
memory_type: bug_fix
---

# feat(home): G端首页按接口数据位展示骨架屏，弱网不再整屏加载中



- SectionCard 移除整卡 v-loading，静态标题/图标始终展示
- 新增 HomeValueSkeleton（纯CSS，项目 Element 版本无 el-skeleton）：仅替换数字/列表行/图表等接口位
- 关键数据导航/检查数据导航/公共收益/报修/双晒/评价/待办/通知/学习区等动态区域接入骨架屏
- 加载中禁点：is-busy + aria-busy + 方法内 loading 守卫
- 修复关键数据明细行加载期大片空白（补 kd__cols 占位骨架）
- E2E：骨架断言 + 全接口延迟验证 + loading 截图输出；刷新过期像素基线

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->