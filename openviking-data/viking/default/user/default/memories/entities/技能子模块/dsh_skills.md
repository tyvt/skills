---
audit_status: valid
last_checked: 2026-11-29T09:42:53+08:00
verdict_note: 核验 D-/repository/skills：dsh/ 子模块、~/.dsh/skills 符号链接、controller-bench/、dsh-explore、session-handoff 均存在；核心目录结构描述属实。
---
# dsh 技能目录
dsh/ 是 D:\repository\skills 内的 git 子模块和 DSH 技能集合，承担技能加载、会话接续与探索控制。

## 加载与状态
- DSH 通过 C:\Users\Administrator\.dsh\skills 下指向 ~/.dsh/skills/<name> 的 symlink/Junction 加载技能；悬空链接已清理，session-handoff 于 2026-11-25 重接后可用。
- dsh/ 是独立提交的 git 子模块，提交顺序为先子模块后父仓库。

## 漂移与关系
- dsh-explore hook 名为 explore-drift，实际实现 agent-guard·exploration。
- plan-gate 注释声称 fail-open，实际行为为 blocking。
- README 列出了一个不存在的技能。
- controller-bench/ 是批处理测试目录，详见 dsh_plugins 和 controller_bench 卡。

<!-- MEMORY_FIELDS
{
  "category": "技能子模块",
  "name": "dsh_skills",
  "source_extraction_id": "0c611c0031524ac09cd6e187f7e25a27",
  "version": 1,
  "memory_type": "entities"
}
-->