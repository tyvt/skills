---
decision_id: -G-e9deb7d9-deploy_env
source_repo: 苏住房G
commit_sha: e9deb7d90eddb349192279e5e0f8251ffc5e77ca
created: 2026-10-31
dedup_key: deploy_env:9a6544480d4540a9
memory_type: deploy_env
---

# test(e2e): 新增标准化评价 E2E 套件与验收文档（2084/2192/2194/2197）



e2e/std-evaluation：8 个 Playwright 黑盒用例（评价标准、物业服务等级、等级变更、检查记录、整改通知书、报告编制、区域报告、UI 冒烟）+ 公共库 + 环境工具（nginx UI 部署、流程配置补齐、环境自检、残留数据清理）。\ndocs/std-evaluation：需求还原、接口契约 4 份、前端审计、E2E 验收报告（含 4 任务完成度判定与统一缺陷台账）。\n测试方法：本地起 zhi2-evaluation + nginx UI 站点 8101 部署 dist，不走 dev server；修改/删除走 POST + zs-method 头。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->