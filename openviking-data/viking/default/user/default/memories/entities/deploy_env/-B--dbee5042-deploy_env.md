---
decision_id: -B--dbee5042-deploy_env
source_repo: 物业手持B端
commit_sha: dbee50422a7b40adac1b75ee324d73dc14641b33
created: 2026-12-04
dedup_key: deploy_env:14218ee95cab14e0
memory_type: deploy_env
---

# fix(h5): 静态资源与接口访问相对路径化适配子路径部署



新增 resolveAssetUrl 统一工具：H5 按当前页面地址相对解析（自适应子路径），MP 保持原值。
- 静态资源 /static、/images 硬编码全量改走工具
- 接口 baseURL 经工具解析，保留 dev 代理 /api 命中
- origin/pathname 拼接的跳转与附件 URL 改走工具

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->