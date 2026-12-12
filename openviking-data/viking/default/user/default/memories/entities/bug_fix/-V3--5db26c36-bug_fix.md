---
decision_id: -V3--5db26c36-bug_fix
source_repo: 苏州市房地产检测V3后端仓库
commit_sha: 5db26c369149edd0e26e909f317ad47e7ab4fd01
created: 2026-11-06
dedup_key: bug_fix:8f86caebf46eb391
memory_type: bug_fix
source_issue: 6315
---

# fix(bug6315): 预售许可证预售单位与资金开户行文本框显示截断



- 预售单位文本框加宽 197.55pt->217pt，长企业名单行完整显示（右缘不碰底图统一社会信用代码标签）
- 开户行文本框收窄 193pt->157pt 并加高 30.45pt->45pt，不再与右侧预售资金监管账户标签重叠，超长行折两行完整显示
- mc:Choice(wp:extent EMU) 与 mc:Fallback(v:shape style pt) 同步修改

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->