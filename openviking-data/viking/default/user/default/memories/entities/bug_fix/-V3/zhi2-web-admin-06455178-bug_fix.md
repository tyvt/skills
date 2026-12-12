---
decision_id: -V3/zhi2-web-admin-06455178-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 06455178845c275d184ae8b2441d2c3605986c37
created: 2026-12-08
dedup_key: bug_fix:6a793dafddf75f76
memory_type: bug_fix
source_issue: 7310,7311,7318
---

# fix(prefund): 预售资金监管缺陷修复 (bug 7310/7311/7318)



- bug 7310 用款计划备案监管项目弹窗补充"监管项目名称"列，列顺序与老系统一致（监管项目名称在前）
- bug 7311 解款节点管理新增"楼幢类型"下拉（BUILDING_TYPE 字典）并修复详情回显；同时补齐查看模式缺失的"交付类型"回显
- bug 7318 进度节点变更新增关联楼幢弹窗"楼幢类型"列修复：prop 对齐后端 buildingType 并补 type dict 字典翻译

Generated with [Devin](https://devin.ai)

Co-Authored-By: Devin <158243242+devin-ai-integration[bot]@users.noreply.github.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->