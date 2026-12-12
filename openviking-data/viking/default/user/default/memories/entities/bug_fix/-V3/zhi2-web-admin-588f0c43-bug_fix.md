---
decision_id: -V3/zhi2-web-admin-588f0c43-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 588f0c4347a725aa9c556deaf71d318001be8e3b
created: 2026-11-03
dedup_key: bug_fix:9d5d2211b4b4fac2
memory_type: bug_fix
---

# Merge branch 'feature/prefund-account-agreement-1413-1415' into develop/v3.0.0



合入预售资金新需求的 3 个提交（禅道 #1413 #1415）：

- 247462295 feat(prefund): 预售资金新-账户管理与监管协议页面
- d73e5d228 fix(prefund): 修正新页面下拉选项渲染并补充 E2E UI 实测用例
- f9f10a393 fix(prefund): 详情页附件改用机构同款要件组件并修正撑满不滚动
- 9ea426a11 fix(prefund): 详情页内容超出时由表单区滚动，修正卡片被裁切无法查看

内容：新建监管机构管理 / 主账户管理 / 监管账户（监督开户确认）/ 监管协议签署（新）
四个页面（新菜单，老页面未改动），配套按钮权限与 E2E 用例。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->