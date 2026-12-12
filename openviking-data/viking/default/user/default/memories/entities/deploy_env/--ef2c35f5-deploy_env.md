---
decision_id: --ef2c35f5-deploy_env
source_repo: 门户
commit_sha: ef2c35f57e936ee2a4ac32ae02206e8799a8096d
created: 2026-10-26
dedup_key: deploy_env:121bbf5944f976e9
memory_type: deploy_env
---

# chore(ci): 新增 ci-doctor 依赖环境自检脚本



CI 反复出现「找不到 vite」，但远程代码已包含修复，需要让 CI 直接输出
依赖环境的真实状态，而不是靠猜。

- 检查仓库结构、子模块是否 checkout、lockfile、根/子包 node_modules
- 汇总根目录与子应用两处的 vite 解析结果及版本一致性
- 检查 NODE_ENV / npm_config_omit 等会导致跳过 devDependencies 的配置
- 有问题时退出码 1，并给出正确安装命令

用法：npm run ci:doctor 或 node scripts/ci-doctor.mjs

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->