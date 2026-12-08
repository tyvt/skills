# Summary
On 2026-12-07, commit ab55da763 by ty removed undefined getSortOrder/handleRemoteSort remote sort bindings from src/views/maintenance/fundAudit/index.vue, fixing a render-error blank page; commit 0a6012433 later cited it as the same-cause reference fix.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...</zs-table>

===FIX COMMIT ab55da763===
commit ab55da7632c2caf8deba898ed16274ea896aab87
Author: ty <example@example.com>
Date:   Mon Dec 7 11:32:30 2026 +0800

    fix(fundAudit): 移除未定义的远程排序绑定修复空白页

diff --git a/src/views/maintenance/fundAudit/index.vue b/src/views/maintenance/fundAudit/index.vue
index 879fe368a..ff2916ec6 100644
--- a/src/views/maintenance/fundAudit/index.vue
+++ b/src/views/maintenance/fundAudit/index.vue
@@ -19,7 +19,7 @@
         v-loading="loading"
         :border="border">
         <zs-table-column type="index" label="序号"/>
-        <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
+        <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column"/>
         <zs-operate-column :moduleName="moduleName" :businessName="businessName" :buttons="buttons" />
       </zs-table>
       <zs-pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "fund_audit_fix",
  "goal": "Fix fund audit page",
  "summary": "On 2026-12-07, commit ab55da763 by ty removed undefined getSortOrder/handleRemoteSort remote sort bindings from src/views/maintenance/fundAudit/index.vue, fixing a render-error blank page; commit 0a6012433 later cited it as the same-cause reference fix.",
  "ranges": "12-20",
  "source_extraction_id": "6fb76251e7164122b58b60fbb2c2aceb",
  "version": 1,
  "memory_type": "events"
}
-->