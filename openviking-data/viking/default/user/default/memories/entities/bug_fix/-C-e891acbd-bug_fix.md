---
decision_id: -C-e891acbd-bug_fix
source_repo: 苏住房C
commit_sha: e891acbd7de33748065dd7f70e1d9a292045ea48
created: 2026-11-19
dedup_key: bug_fix:8c0a4fb63909c5b2
memory_type: bug_fix
---

# fix(mp-weixin): patch uni-app 修复 npm 布局下 build 的相对路径报错



- uni-cli-shared: normalizeNodeModules 剥掉 path.relative 残留的前导 ../
- uni-mp-vite: createChunkFileNames 对越界模块降级为平坦文件名
- 解决 npm 重装后 uni build 报 output.chunkFileNames / asset fileName 相对路径非法

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->