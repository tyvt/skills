---
decision_id: -G-c27a3905-bug_fix
source_repo: 苏住房G
commit_sha: c27a3905e640be41110da7a96583d84f965bfc8f
created: 2026-10-27
dedup_key: bug_fix:d90ea0b4b05f6ea0
memory_type: bug_fix
source_issue: 5759
---

# chore: 更新 zhi2-web-admin 至 ecf0afcf5（bug 5759 租赁合同备案业务状态筛选修复）



同步子模块指针，包含：
- 移除广告位/公共场地/其他资源三个备案列表页 bizState 硬编码为已备案的问题
- 业务状态筛选统一显示，并改用 biz_state 字典

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->