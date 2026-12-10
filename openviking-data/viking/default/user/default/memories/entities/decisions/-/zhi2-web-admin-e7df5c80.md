---
decision_id: -/zhi2-web-admin-e7df5c80
source_repo: 门户/zhi2-web-admin
commit_sha: e7df5c80e488f1582aff116e24f8b5b2fa4c1a9d
created: 2026-10-26
dedup_key: 6af02a95af85559e
---

# fix(build): 优先在项目内查找 vite，并在缺失时自动安装



验证 CI 场景时发现两个问题：

1. import.meta.resolve 会逐级向上查找，宿主机上层若残留无关的全局 vite
   会先命中它，导致即便项目内已装好也被拒绝；
2. CI 只执行 npm run test 时没有任何安装阶段，依赖缺失就直接失败。

改动：
- resolveViteBin 先检查 zhi2-web-admin/node_modules 与仓库根 node_modules
  的固定路径，找不到才回退到 import.meta.resolve
- 依赖缺失时调用仓库根 scripts/install.mjs 自动安装一次并重新解析
- 版本不一致、包不完整仍直接报错，不触发无意义的安装

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->