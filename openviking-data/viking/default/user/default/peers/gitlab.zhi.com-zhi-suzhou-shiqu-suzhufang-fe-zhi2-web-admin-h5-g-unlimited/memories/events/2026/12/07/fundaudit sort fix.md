# fundaudit sort fix（记录）
On 2026-12-07, commit ab55da763 by ty fixed a blank page in the fundAudit list view by removing undefined remote-sort bindings from `zs-table-column` in `src/views/maintenance/fundAudit/index.vue`; the removed `:sort-order` and `:on-sort` bindings called `getSortOrder` and `handleRemoteSort`, which were undefined in that page.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
commit ab55da7632c2caf8deba898ed16274ea896aab87
Author: ty <example@example.com>
Date:   Mon Dec 7 11:32:30 2026 +0800

    fix(fundAudit): 移除未定义的远程排序绑定修复空白页

 src/views/maintenance/fundAudit/index.vue | 2 +-
 1 file changed, 1 insertion(+), 1 deletion(-)

[exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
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
  "event_name": "fundaudit sort fix",
  "goal": "Fix fundAudit blank page",
  "summary": "On 2026-12-07, commit ab55da763 by ty fixed a blank page in the fundAudit list view by removing undefined remote-sort bindings from `zs-table-column` in `src/views/maintenance/fundAudit/index.vue`; the removed `:sort-order` and `:on-sort` bindings called `getSortOrder` and `handleRemoteSort`, which were undefined in that page.",
  "ranges": "58-71",
  "source_extraction_id": "d28dcfa2fd3f4bfa8ad0cc7a679b148f",
  "version": 1,
  "memory_type": "events"
}
-->