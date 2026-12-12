---
decision_id: -C--697a9597-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 697a95971721f8197a86793c1b06f28449565bcb
created: 2026-11-18
dedup_key: bug_fix:5924ec57a2316443
memory_type: bug_fix
---

# fix: iOS 输入框聚焦放大页面——全局字号兜底至16px



- theme.css 新增 iOS(WebKit) 全局 @supports 兜底，input/textarea >=16px
- 全仓已知 <16px 输入框声明统一改 16px（含 ref8443 高特异性 !important 规则）
- 新增 ios-input-zoom e2e 回归测试：13 个触发源计算样式断言 + 截图

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->