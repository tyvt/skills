---
decision_id: -G/zhi2-web-admin-e4e3a1b8-deploy_env
source_repo: 苏住房G/zhi2-web-admin
commit_sha: e4e3a1b80f23126afdf61fd2d074f300f555aa02
created: 2026-10-29
dedup_key: deploy_env:f1f0d49982f3f109
memory_type: deploy_env
---

# feat(flood): 添加 E2E 测试脚本与配置，优化视频录制与环境设置



- 更新 .gitignore，添加 E2E 运行产物以避免提交临时文件
- 新增 e2e-dom-probe.cjs 脚本，用于浏览器环境下的 DOM 信息捕获
- 新增 e2e-flood-crud-batch1-video.cjs 和 e2e-flood-crud-batch2-video.cjs，分别实现防汛模块的完整 CRUD 测试录像
- 引入 e2e-flood-lib.cjs 作为公共库，简化 E2E 测试逻辑
- 修复 e2e-flood-crud-video.cjs 中的密码读取逻辑，支持从环境变量或临时文件读取
- 更新文档，记录 E2E 测试的配置与运行方式

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->