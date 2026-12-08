# Summary
On 2026-11-24, author ty committed e4430964e0dd0a6afebd95575a9c92378dcb1492 to fix ZenTao bug 6939 by hiding the approval button in the parking space list; 18 lines were removed from src/views/benefit/parkingSpace/index.vue, including the isApproveDisabled helper and the approval button configuration.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\惠山二期G"; cwdSource="workingDirectory"]
commit e4430964e0dd0a6afebd95575a9c92378dcb1492
Author: ty <example@example.com>
Date:   Tue Nov 24 17:19:11 2026 +0800

    fix(parkingSpace): 停车泊位列表隐藏审批按钮(禅道6939)

 src/views/benefit/parkingSpace/index.vue | 18 ------------------
 1 file changed, 18 deletions(-)
=====DIFF=====
commit e4430964e0dd0a6afebd95575a9c92378dcb1492
Author: ty <example@example.com>
Date:   Tue Nov 24 17:19:11 2026 +0800

    fix(parkingSpace): 停车泊位列表隐藏审批按钮(禅道6939)

diff --git a/src/views/benefit/parkingSpace/index.vue b/src/views/benefit/parkingSpace/index.vue
index 973adafd1..e6d39b81c 100644
--- a/src/views/benefit/parkingSpace/index.vue
+++ b/src/views/benefit/parkingSpace/index.vue
@@ -123,12 +123,6 @@ export default {
         return !this.selection.every((item) => String(item.bizState) === '0')
       }

-      // 计算审批按钮禁用状态
-      const isApproveDisabled = () => {
-        if (this.selection.length === 0) return true
-        // 检查所有选中项的 bizState 是否都等于 '1'
-        return !this.selection.every((item) => String(item.bizState) === '1')
-      }
       return [
         {
           label: '下载模板',
@@ -172,18 +166,6 @@ export default {
             click: this.handleSubmit
           }
         },
-        {
-          label: '审批',
-          attrs: {
-            type: 'primary',
-            icon: 'el-icon-approve',
-            permission: [`${this.moduleName}:${this.businessName}:approval`],
-            disabled: isApproveDisabled()
-          },
-          listeners: {
-            click: this.handleApproval
-          }
-        },
         this.addButton,

         {

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "parking_approval_hidden",
  "goal": "Hide parking approval button",
  "summary": "On 2026-11-24, author ty committed e4430964e0dd0a6afebd95575a9c92378dcb1492 to fix ZenTao bug 6939 by hiding the approval button in the parking space list; 18 lines were removed from src/views/benefit/parkingSpace/index.vue, including the isApproveDisabled helper and the approval button configuration.",
  "ranges": "0-13",
  "source_extraction_id": "303c6e0b956b4df4bef1134611eec5e6",
  "version": 1,
  "memory_type": "events"
}
-->