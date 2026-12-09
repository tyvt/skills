# Summary
On 2026-12-09, the user provided a product requirement for the Huishan Phase II G zhi2-web-admin frontend to add a global, reusable list-field customization capability intended to be configured once and applied across all list pages. Stated rules: users show or hide columns by checking them; a '自定义列表显示' (Custom List Display) button at the top-right of a list page opens the config panel; the configuration is saved per individual user with frontend caching; a '恢复默认' (Restore Default) action is provided; export files are temporarily unaffected and any extra export need must be raised as a separate requirement; and custom configuration must not affect existing sorting, filtering, or pagination logic. The assistant interpreted the scope as all standard list pages including custom-overridden ones, implemented following the existing mixins pattern.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: | seg | txt |
|---|---|
| 1 | <p><span><strong>一、背景</strong>：现有各列表页字段固定展示，字段较多的页面用户需横向滚动才能看到关注项，不同角色关注字段不同，无法按个人习惯调整。</span></p><p><span><strong>二、目标</strong>：提供全局通用的列表字段自定义能力，一次配置、各列表页生效。</span></p><p><span><s |
| 2 | trong>三、范围</strong>：系统内所有标准列表页。</span></p><p><span><strong>四、功能点与规则</strong></span></p><ul><li><p><span>字段显示/隐藏：用户可勾选需要展示的列；</span></p></li><li><p><span>配置入口：列表右上角"自定义列表显示"按钮，弹出配置面 |
| 3 | 板</span></p></li></ul><p><img src="{25849.png}" alt="index.php?m=file&amp;f=read&amp;t=png&amp;fileID=25849" /></p><ul><li><p><span>生效维度：按用户个人保存，前端缓存，</span></p></li><li><p><span>重 |
| 4 | 置：提供"恢复默认"操作</span></p></li><li><p><span>导出联动：导出文件暂时不影响，如客户有额外需要另提需求</span></p></li><li><p><span>分页/排序：自定义配置不影响原有排序、筛选、分页逻辑</span></p></li></ul> |
| 5 |  |
| 6 |  |
| 7 |  |
(7 rows, 3ms)
**assistant [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: I now have the full requirement. The user wants a "自定义列表显示" config button added to all list pages (including custom-overridden ones), following the mixins pattern. Let me explore the codebase structure first — I'll load the explore skill and check the repo layout in parallel.

<!-- MEMORY_FIELDS
{
  "event_name": "list_column_customization",
  "goal": "Define column customization requirement",
  "summary": "On 2026-12-09, the user provided a product requirement for the Huishan Phase II G zhi2-web-admin frontend to add a global, reusable list-field customization capability intended to be configured once and applied across all list pages. Stated rules: users show or hide columns by checking them; a '自定义列表显示' (Custom List Display) button at the top-right of a list page opens the config panel; the configuration is saved per individual user with frontend caching; a '恢复默认' (Restore Default) action is provided; export files are temporarily unaffected and any extra export need must be raised as a separate requirement; and custom configuration must not affect existing sorting, filtering, or pagination logic. The assistant interpreted the scope as all standard list pages including custom-overridden ones, implemented following the existing mixins pattern.",
  "ranges": "1-6",
  "source_extraction_id": "76d3744b4c624bb699ed76f4b05d2da3",
  "version": 1,
  "memory_type": "events"
}
-->