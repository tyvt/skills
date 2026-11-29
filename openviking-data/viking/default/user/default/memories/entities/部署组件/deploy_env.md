---
audit_status: valid
last_checked: 2026-11-29T15:22:17+08:00
verdict_note: skills 命中 upsert_env.py、api.py、registry.sqlite，deploy_env 组件描述属实。
---
# deploy-env
deploy-env 是 D:\repository\skills 中的部署环境相关组件，涉及仪表盘、注册表接口和 AGENTS.md 部署面板配置。

## 提交记录
- 2026-11-24 已推送 28ed9a70。
- 2026-11-24 已推送 d72eab21。
- 2026-11-24 已推送 d55ae787。

## 关注点与未推送工作
- 28ed9a70 涉及 dashboard/api.py 和 index.html 中的明文仪表盘密码。
- d55ae787 涉及 AGENTS.md 的 P0 部署面板块、upsert_env.py、POST /api/registry/upsert 和两处 SKILL.md 章节。
- 未推送工作 1a86b32b 涉及 index.html 网关换行和 registry.sqlite。

<!-- MEMORY_FIELDS
{
  "category": "部署组件",
  "name": "deploy_env",
  "source_extraction_id": "0c611c0031524ac09cd6e187f7e25a27",
  "version": 1,
  "memory_type": "entities"
}
-->