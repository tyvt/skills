# Summary
On 2026-12-08, tiany requested a global investigation and fix for similar modal-not-opening bugs in the maintenance-fund module: ZenTao bug 7359 (completion acceptance detail, batch edit warranty date modal not opening) and bug 7363 (project settlement detail, withdrawal detail modal not opening), both active code errors with severity 1 and assigned to tiany; tiany also cited bug 7357 as a similar issue.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7359
http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7363
这两个应该是同类问题，全局排查修复
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...类似问题
http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7357
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G";...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| 7359 | 【姑苏维修资金】竣工验收管理详情，施工明细勾选，点击“批量编辑保修日期”弹框没弹出来 | active | codeerror | <p>[步骤]</p><p></p><p><span>[结果]【姑苏维修资金】竣工验收管理详情，施工明细勾选，点击“批量编辑保修日期”弹框没弹出来</span></p><p><img src="{26254.png}" alt="index.php?m=file&amp;f=read&amp;t=png&amp;fileID=26254" /></p><p>[期望]</p> | zszhangguojian | tiany | 17 | 259 | 260 | 1 | 1 |  | 2026-12-08 15:15:30 |
| 7363 | 【姑苏维修资金】项目结算详情，点击“支取明细”未弹出弹框 | active | codeerror | <p>[步骤]</p><p></p><p><span>[结果]【姑苏维修资金】项目结算详情，点击“支取明细”未弹出弹框</span></p><p><img src="{26261.png}" alt="index.php?m=file&amp;f=read&amp;t=png&amp;fileID=26261" /></p><p>[期望]</p> | zszhangguojian | tiany | 17 | 259 | 260 | 1 | 1 |  | 2026-12-08 15:30:43 |
(2 rows, 29ms)

<!-- MEMORY_FIELDS
{
  "event_name": "global_modal_fix",
  "goal": "Fix maintenance modal bugs",
  "summary": "On 2026-12-08, tiany requested a global investigation and fix for similar modal-not-opening bugs in the maintenance-fund module: ZenTao bug 7359 (completion acceptance detail, batch edit warranty date modal not opening) and bug 7363 (project settlement detail, withdrawal detail modal not opening), both active code errors with severity 1 and assigned to tiany; tiany also cited bug 7357 as a similar issue.",
  "ranges": "0,25,77-80",
  "source_extraction_id": "383c578676254a6e8a6f8ecff0dcf6f3",
  "version": 1,
  "memory_type": "events"
}
-->