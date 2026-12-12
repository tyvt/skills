---
decision_id: -V3/zhi2-web-admin-cfa17f1f-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: cfa17f1fe5d4e5c7d28a152c962ae3ac6a349d4f
created: 2026-11-06
dedup_key: bug_fix:90a62cd7c468ea62
memory_type: bug_fix
source_issue: 6302
---

# fix(presale): 现售备案申请编辑表单老内核三列栅格回退 (bug 6302)



奇安信可信浏览器(Chromium<105)不支持 :has()，detail-form.scss 里含
:has() 的复合选择器列表三列栅格规则被整条丢弃，el-col-sm-12 退回 50%
宽并与 32px 间距换行，表现为一行仅显示一个字段。新增 html.no-has-support
前缀、不含 :has 的纯类选择器回退，重声明 1/3、2/3、整行三类列宽。
现代浏览器不带该标记，零影响。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->