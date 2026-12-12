---
decision_id: -/zhi2-web-admin-ed1daec3-bug_fix
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: ed1daec3f519c77d80c27dea9412793e33cd1b10
created: 2026-08-11
dedup_key: bug_fix:e90ac43fa0c49521
memory_type: bug_fix
---

# fix(user): 刷新页面后恢复强制修改密码状态



GetInfo 时根据 isUpdatePwd 同步 needResetPassword，避免刷新后绕过强制改密弹窗。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->