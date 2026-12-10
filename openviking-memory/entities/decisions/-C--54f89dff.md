---
decision_id: -C--54f89dff
source_repo: 苏住房防汛C端
commit_sha: 54f89dff57c421270dbb2e34d1295021df4f7b90
created: 2026-11-11
dedup_key: b190bc1b12f45411
---

# fix(数智页): 接入苏住房G端首页统计接口并修复区域显示不全(bug 6456)



- portal.ts 新增 G 端同源统计接口: getKeyData/getBenefitData/getRepairData/getSunshineOverview/getRegionList
- 数智页改为 Post-injection DOM 文本回填, 按唯一标签文案接入真实数据(ref-assets.ts 为自动生成, 不手改)
- 区域 chips 改由 region/list 动态生成(全市+全部区县, 按后端顺序), 移除遮挡高新区的「更多」按钮, 保留横向滚动, 全市数据→全市
- 物业管理标准化评价后端暂无接口, 保持静态设计稿

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->