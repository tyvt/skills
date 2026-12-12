---
decision_id: -G-0aaf3e6e-config
source_repo: 苏住房G
commit_sha: 0aaf3e6e6a3db4ae83e163f887af8b42849ec3b2
created: 2026-10-26
dedup_key: config:414a3f2de007f8e0
memory_type: config
---

# chore: 更新子模块 zhi2-web-admin，添加 CI 脚本和修改 .gitignore



- 在 .gitignore 中忽略 yarn/pnpm 的 lockfile，保留 npm 的 package-lock.json。
- 在 package.json 中新增 ci:doctor 脚本。
- 更新 zhi2-web-admin 子模块至最新提交。
- 修改 install.mjs 脚本以过滤 npm 配置类参数。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->