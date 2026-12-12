---
decision_id: -V3-6239fcde-bug_fix
source_repo: 苏州市房地产监测V3
commit_sha: 6239fcdec59a53cccf7cabd7f52d1137f4268d07
created: 2026-12-02
dedup_key: bug_fix:1e800d369fa4edf6
memory_type: bug_fix
---

# http://zentao-biz.zhi.com/index.php?m=task&f=view&taskID=3069 3069 【房产】从业人员菜单拆分-前端：备案申请拆分专业人员/辅助人员登记申请两个独立入口页（fixedPersonnelType 注入，列表查询固定人员类型并去「人员类型」筛选，辅助菜单隐藏绑定经纪人列，编辑页人员类型按菜单自动带入禁改）；人员状态调整改造（企业端收敛为独立注销按钮、主管端对已审核增加冻结/解冻/注销并走 manageAdjust 辖区校验接口，弹窗按端裁剪调整类型）；业务状态改用经纪专用字典 agency_personnel_business_status（已备案→已审核、审核中→待审核）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->