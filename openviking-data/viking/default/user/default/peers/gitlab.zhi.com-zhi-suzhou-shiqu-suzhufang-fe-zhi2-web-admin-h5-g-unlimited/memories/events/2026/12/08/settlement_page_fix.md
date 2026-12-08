# Summary
On 2026-12-07, commit 0a6012433 by ty removed undefined getSortOrder/handleRemoteSort remote sort bindings from src/views/maintenance/final/index.vue, fixing a render-error blank page in project settlement management (ZenTao bug 7329).
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
===FIX COMMIT 0a6012433===
0a6012433 fix(maintenance): 移除未定义的远程排序绑定修复项目结算管理空白页
 src/views/maintenance/final/index.vue | 2 +-
 1 file changed, 1 insertion(+), 1 deletion(-)
commit 0a60124333968a3177d3070dad0d7b98b29d8432
Author: ty <example@example.com>
Date:   Mon Dec 7 19:10:14 2026 +0800

    fix(maintenance): 移除未定义的远程排序绑定修复项目结算管理空白页

    zs-table-column 绑定的 getSortOrder/handleRemoteSort 在 mixin 中不存在，
    渲染期抛错导致整页空白。参照 fundAudit ab55da763 同因修复。

    禅道 bug: 7329

diff --git a/src/views/maintenance/final/index.vue b/src/views/maintenance/final/index.vue
index d065e5187..664174a26 100644
--- a/src/views/maintenance/final/index.vue
+++ b/src/views/maintenance/final/index.vue
@@ -6,7 +6,7 @@
       <zs-table ref="table" :data="tableData" :row-key="primaryKey" @selection-change="handleSelectionChange" :summary-method="showMethod" :show-summary="showSummary"
                 :bottom-summary-items="bottomSummaryItems" :should-render-bottom-summary="bottomSummaryItems.length > 0" v-loading="loading" :border="border">
         <zs-select-column v-if="selectable" :selectable="isSelectable" />
-        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
+        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column"/>
         <zs-operate-column :width="120" :moduleName="moduleName" :businessName="businessName" :buttons="buttons" />
       </zs-table>

===FIX COMMIT ab55da763===
commit ab55da7632c2caf8deba898ed16274ea896aab87
Author: ty <example@example....

<!-- MEMORY_FIELDS
{
  "event_name": "settlement_page_fix",
  "goal": "Fix settlement blank page",
  "summary": "On 2026-12-07, commit 0a6012433 by ty removed undefined getSortOrder/handleRemoteSort remote sort bindings from src/views/maintenance/final/index.vue, fixing a render-error blank page in project settlement management (ZenTao bug 7329).",
  "ranges": "0-12",
  "source_extraction_id": "6fb76251e7164122b58b60fbb2c2aceb",
  "version": 1,
  "memory_type": "events"
}
-->