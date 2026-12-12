---
decision_id: -H5/zhi2-mobile-admin-h5-c-unlimited-a790f5a7-deploy_env
source_repo: 无锡市区小程序嵌入H5/zhi2-mobile-admin-h5-c-unlimited
commit_sha: a790f5a710362af84fff6cb3465c181c053aea80
created: 2026-08-17
dedup_key: deploy_env:1091c5773a64d13d
memory_type: deploy_env
---

# fix(assetsPublicity): 进入页面前补全小区信息，修复正式环境名称与数据不显示



从首页快捷入口进入时 userStore.project 为空导致资产接口无小区 ID；
对齐公共收益页在 onShow 先 ensureProjectInfo 再请求数据，并增加名称展示回退。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->