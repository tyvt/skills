---
decision_id: -2-0/zhi2-web-admin-2df2d0b5
source_repo: 产品2.0/zhi2-web-admin
commit_sha: 2df2d0b590a53c51563272b8b5b6901882a54028
created: 2026-02-27
dedup_key: c10086dd00022ecc
---

# refactor(建筑模块): 统一电梯字段字典并优化金额显示



- 将电梯字段字典从'sys_yes_no'改为'sys_include'
- 在金额显示组件中添加dot参数控制小数位数
- 调整房屋导入页面字段顺序
- 统一各详情页金额显示的小数位数为0

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->