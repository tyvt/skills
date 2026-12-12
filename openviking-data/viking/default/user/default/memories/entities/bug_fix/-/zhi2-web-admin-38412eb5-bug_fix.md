---
decision_id: -/zhi2-web-admin-38412eb5-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: 38412eb572f2f3df45f81749da5f1528b23123dc
created: 2026-10-26
dedup_key: bug_fix:87b93e1c4514de4b
memory_type: bug_fix
---

# fix(build): 加固 vite 解析，避免 CI 依赖缺失时报 ERR_MODULE_NOT_FOUND



vite 位于 devDependencies，npm workspaces 会将其提升到仓库根 node_modules。
原实现直接用 import.meta.resolve(vite/package.json)，在 CI 依赖未正确安装时
只会抛出难以定位的 ERR_MODULE_NOT_FOUND，且向上查找可能命中宿主机上的无关
vite 版本，导致静默使用错误版本构建。

- 解析失败时输出单仓提升结构与正确安装命令，退出码 1
- 只接受本包或仓库根 node_modules 下的 vite，拒绝命中外部包
- 校验解析到的版本与 package.json 声明一致
- 校验 bin/vite.js 存在，防止半装依赖

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->