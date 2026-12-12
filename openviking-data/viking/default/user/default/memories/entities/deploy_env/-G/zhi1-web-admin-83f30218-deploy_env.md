---
decision_id: -G/zhi1-web-admin-83f30218-deploy_env
source_repo: 太仓G/zhi1-web-admin
commit_sha: 83f30218f3ba41e3482d5e4fd6c6510ff32f63e0
created: 2026-08-05
dedup_key: deploy_env:67462c582ad86348
memory_type: deploy_env
---

# fix: 维修资金表决结论维护恢复太仓原有提交逻辑



移除误引入的昆山 decisionBeforeCheck 事前校验，避免太仓环境调用不存在的接口。

Co-authored-by: Cursor <cursoragent@cursor.com>

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->