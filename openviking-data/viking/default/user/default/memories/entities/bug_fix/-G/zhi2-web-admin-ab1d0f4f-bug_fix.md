---
decision_id: -G/zhi2-web-admin-ab1d0f4f-bug_fix
source_repo: 榆林G/zhi2-web-admin
commit_sha: ab1d0f4f20bebed2266da02a26cc2a2891c115f3
created: 2026-11-05
dedup_key: bug_fix:4a92f3e03a58aef8
memory_type: bug_fix
source_issue: 6213
---

# fix(screen): 大屏穿透到物业管理区域备案后左树自动选中对应区域（bug 6213）



- RegionTreeLayout: 识别 from=screen 且携带 region 区划码时，计算目标区域名称传给左树
- regionTree: 新增 initialRegionName prop，按区域名称匹配部门树节点并默认选中（优先 initialSelectedId）
- region constants: 新增 getTreeRegionNameByCode，区划码->树节点名；高新区/科创新城子区域映射到上级行政区（榆阳区/横山区）
- 验证：区划码 610802/610803/610893 分别选中榆阳区/横山区/榆阳区；无 from 的正常进入仍默认根节点榆林市

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->