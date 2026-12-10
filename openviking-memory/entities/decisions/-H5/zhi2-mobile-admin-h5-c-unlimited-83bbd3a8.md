---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-83bbd3a8
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: 83bbd3a8cf7cd4b2ec9d562fbb55ff9c2d4c1172
created: 2026-11-04
dedup_key: 950f35654b7a1a59
---

# fix(ci): 构建产物输出目录改回 ../dist，修复 tar dist/* 找不到



d778f9f 将 --outDir 改为 ./dist 后产物落到子模块目录下，
而 CI 的 tar dist/* 在仓库根执行找不到 dist/。
改回 ../dist（子模块 cwd 的上一级=仓库根），产物落回仓库根 dist
以匹配打包步骤。本地已复现 tar dist/* 成功。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->