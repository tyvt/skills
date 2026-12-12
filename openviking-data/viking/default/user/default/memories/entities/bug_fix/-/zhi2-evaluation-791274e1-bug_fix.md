---
decision_id: -/zhi2-evaluation-791274e1-bug_fix
source_repo: 苏住房后端/zhi2-evaluation
commit_sha: 791274e1d293068bf01c37e64a04d3475796cfee
created: 2026-10-31
dedup_key: bug_fix:28565521f2568d86
memory_type: bug_fix
---

# fix(evaluation): 评价报告编制 complexIds 标注为非表字段，补 REPORT_PREPARE/REPORT 缺失审批留痕列



1) StdEvalReportPrepare.complexIds 加 @TableField(exist = false)，修复新增报 Type handler was null on parameter mapping for property 'complexIds'；2) 新增 changelog V2.6.2-20261031-001.sql，为 T_STD_EVAL_REPORT_PREPARE、T_STD_EVAL_REPORT 补 APPROVE_STATE/RECORD_USER/RECORD_TIME 三列（实体继承 BaseApprovalDO，区域维度表已有，这两张漏了），修复备案报 无效的列名[APPROVE_STATE]。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->