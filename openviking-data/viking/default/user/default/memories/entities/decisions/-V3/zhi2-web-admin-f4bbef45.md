---
decision_id: -V3/zhi2-web-admin-f4bbef45
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: f4bbef456880d0c1311b468da91082cabf21175d
created: 2026-11-02
dedup_key: cddeae92b39c8254
---

# fix(priceFiling): 流程记录改用系统统一样式(bug6059)



价格备案申请详情的流程记录时间线与系统统一流程组件
(components/ApprovalProcess) 样式不一致：

1. 状态文案映射错误：旧 statusShow 把 0 当通过、1 当退回，
   且取值用 item.optionResult；改为与统一组件一致的 statusMap
   (1通过/2退回/3驳回/4委派/5转办/6终止/9驳回至起点)，
   取值改为 item.comment.type。
2. 缺少状态颜色：新增 colorMap + green/yellow/red/black
   样式类，通过/驳回等状态按统一组件配色显示。
3. 意见卡片缺操作人员行：showApprovalCard 增加
   操作人员(deptName-taskName)，与统一 ApprovalCard 一致。
4. el-collapse 边框与头部样式改为与统一组件相同
   (border:none、header 外提、状态列 min-width 80px)。
5. dot.is-process 光晕改用 --primary-color-light-6，
   与统一组件同一主题变量。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->