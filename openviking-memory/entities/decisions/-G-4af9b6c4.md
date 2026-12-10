---
decision_id: -G-4af9b6c4
source_repo: 苏住房G
commit_sha: 4af9b6c46246da4cc64d2b0e04489c69dfa15210
created: 2026-12-09
dedup_key: 516189eb580dc4d5
---

# fix(pm): 修复生成图标 sprite 时路径空格问题



- 修改 spawnSync 调用，shell 参数改为 false，避免路径空格导致命令截断
- 确保使用 process.execPath 和参数数组传入，提升跨平台兼容性
- 添加注释说明为何禁用 shell 以防止路径解析错误
- 保持标准输出继承，便于调试生成过程
- 提升生成图标 sprite 脚本的稳定性和可靠性

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->