---
decision_id: -V3/zhi2-web-admin-945a3916-deploy_env
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 945a3916bb8348ff74584db6fdf91a61d5f70b14
created: 2026-10-30
dedup_key: deploy_env:f19009d1dec1de72
memory_type: deploy_env
source_issue: 5798
---

# fix(register): 要件上传改同步前置拦截，放行 .jpeg 并统一格式提示



- AppendixRequirementCard：before-upload 不再声明 async。el-upload 的 Promise 分支
  只在 resolve 出 File/Blob 时才采用返回值，resolve 成 false 仍会 post 原文件，
  造成「前端已提示不支持，后端又弹一次仅支持 img、pdf」的双重提示（bug 5798）
- 机构注册附件白名单增加 .jpeg，页面说明与拦截提示同源于同一份扩展名清单
- 新增回归用例 institution-register-appendix-formats.spec.js
- 新增 e2e/scripts/check-testenv-appendix-build.mjs，直接校验测试环境产物是否为修复后构建

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->