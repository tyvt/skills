---
decision_id: -C--f602be50-bug_fix
source_repo: 苏住房防汛C端
commit_sha: f602be50fb79139a853b0d7d1541d891c98201a8
created: 2026-12-11
dedup_key: bug_fix:d13b1839eb758dc5
memory_type: bug_fix
---

# fix(月报): 禅道7531 详情二级标题与空历史累计显示 /



- formatReportCellValue 对齐 G 端；二级 sub 行固定 /
- 修正 rows walk：depth=0 仅一级 group，二级为 sub
- stats cellText 使用 editable 规则；补充 e2e 7531

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->