---
decision_id: -V3/zhi2-web-admin-51d173d2-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 51d173d264f94d2819f7a23371a2502481a76fc7
created: 2026-11-03
dedup_key: bug_fix:1c3e06bdb9f47e04
memory_type: bug_fix
source_issue: 6074
---

# fix(priceFiling): 隐藏价格备案导入弹窗的下载模板入口（bug 6074）



价格备案申请-楼幢价格导入弹窗点击「下载模板」调用后端 importTemplate 接口返回服务器异常，
后端暂无该能力。按禅道备注通过 zs-import 传 tmpl=false 隐藏下载模板入口，并移除对应的
importTemplate 方法与 @download 监听。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->