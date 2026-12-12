---
decision_id: --23a20f30-bug_fix
source_repo: 门户
commit_sha: 23a20f3063528c9151dea9143432cb4f0b37b4d4
created: 2026-10-26
dedup_key: bug_fix:6a1ab9d3269aca9b
memory_type: bug_fix
---

# fix(ci): 修复 install.mjs 把 npm 配置参数当成包名导致安装失败



CI 执行 `npm run install-dependencies --no-audit --no-fund` 时，npm 会把
`--no-audit --no-fund` 追加到脚本命令后，install.mjs 原样将它们放在 `--`
之后传给 npm install，npm 将其解析为要安装的包，报：

  npm error 404 Not Found - GET https://registry.npmjs.org/--no-fund

结果依赖一个都没装上，构建阶段才报找不到 vite，掩盖了真实原因。

- 新增 splitArgs，过滤 npm 配置类参数（--no-audit/--no-fund/--loglevel 等）
- 只把真正的安装目标（包名、版本、路径）传给 npm install
- 去掉 `--` 分隔符，避免参数被当作包名解析
- 被忽略的参数会打印出来，便于排查

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->