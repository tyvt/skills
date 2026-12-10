---
decision_id: -G/zhi2-web-admin-e3a8cbe1
source_repo: 苏住房G/zhi2-web-admin
commit_sha: e3a8cbe16913d79a722bef086ddcbade1791dcea
created: 2026-10-29
dedup_key: 106e45a8710cf556
---

# fix(benefit): 银行网点/协议签署详情页监管银行（管辖分行）改为签约行 (bug 5897)

决策背景：命中决策信号 改为。

公共收益-承办银行-运营网点：银行网点详情与协议签署详情页同一字段 supervisionBankBranchName 的展示文案统一为「签约行」，同步占位符、必填提示、选择弹窗标题与 view 态列标签；承办银行下银行网点新增/编辑弹窗同一字段一并收口，避免同字段两种叫法。接口字段与 prop 未变。

验证：eslint 3 文件通过；npm test（test 模式构建）通过；Playwright 回归 7/7 通过（tests/e2e/bug-5897-signing-bank-label.spec.mjs）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->