---
decision_id: -V3--45a0eb1b-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 45a0eb1b35ff2e8d00cc080532bc494ccaf6a0a4
created: 2026-12-08
dedup_key: bug_fix:e16acd4630c496b6
memory_type: bug_fix
---

# http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=3185 3185 【房产】预售许可申请预售方案改动（一）方案基本信息带出链路：common-api新增PresaleParcelVo并在PresaleProjectVo挂parcels列表，data-property toProjectVo聚合已备案宗地（土地用途/土地面积/使用权获取方式/不动产权证号随/presale/permit/project/info一次带出）；zhi3-presale配套changelog V3.0.0-20261208-001.sql（t_sale_plan新增规划/施工许可证号2列+新建方案地块快照表t_sale_plan_parcel及索引）、SalePlan新增2列与parcels非表列字段、新增SalePlanParcel实体与SalePlanParcelMapper、PresalePlanSaveDto扩展许可证号2字段与parcels快照列表、savePlanPresale接入地块快照逐条校验（宗地ID必传/去重/各字段长度独立报错）+整组替换落库（先删后插随主表事务回滚）与详情回显fillPlanParcels

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->