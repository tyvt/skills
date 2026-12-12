---
decision_id: -V3-14174c47-deploy_env
source_repo: 苏州市房地产监测V3
commit_sha: 14174c4769eadcc177bdd250ccb4f530da0ebd3b
created: 2026-10-30
dedup_key: deploy_env:0c2c2d1d1bd37fcf
memory_type: deploy_env
---

# fix: 依赖安装后自愈 rolldown 平台 binding



npm 对 optionalDependencies 在 engines 不满足时静默跳过（--force 无效），rolldown 要求 Node ^20.19.0 || >=22.12.0，旧 Node 环境安装看似成功但当前平台 binding 缺失，构建报 Cannot find native binding。安装成功后检测缺失并点名补装（点名安装仅 EBADENGINE 警告不跳过），装后校验。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->