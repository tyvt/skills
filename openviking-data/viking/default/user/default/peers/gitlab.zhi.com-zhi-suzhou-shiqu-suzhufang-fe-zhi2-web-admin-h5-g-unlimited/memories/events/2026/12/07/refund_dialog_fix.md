# Summary
On 2026-11-23, commit 089b59e61 applied the verified ZenTao bug 7254 fix for the maintenance-fund refund interest dialog style issue, porting Yuanqu property management bug6839 verified fix 2b61e11d2 to the suzhufang-maintain branch by cherry-picking the verified diff. RefundInterestDialog.vue changed zs-dialog to class refund-interest-dialog, header Refund Interest Calculation, zs-size=common, fit-content, @open reset, and @close close; content was wrapped in refund-interest-content, the form used refund-interest-form with label-position=top and disabled loading or saving, settlement date and annual rate percent inputs and the Calculate Interest button were retained, the table retained account, balance, interest, and post-interest balance columns, and the footer retained Cancel and Confirm Interest. Scoped CSS limited the dialog width to calc(100vw - 32px) and added flex-wrap form layout with 240px items and 16px gap, eliminating stretched footer buttons and unbalanced column widths.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
089b59e61 bugfix: 7254 【姑苏维修资金】维修资金退款详情，退款利息计算弹框样式显示问题
e0015f8a6 feat(maintenance): 园区维修资金全量迁移(禅道2903)
ccac0afd4 style: 移除表格列多余的align:left配置，统一对齐逻辑
86f742532 refactor(zs-operate-column.vue, table.js, detail.vue, index.vue, ChangeApplyDialog.vue, ChangeApplyTable.vue, other components): enhance button width calculation, unify border property usage across tables, and streamline column definitions for improved consistency and readability
3ca3a1556 task35378 UI规范变更：新增、编辑、详情页：金额、面积类居右显示改为居左显示，列表保留居右显示
f2254804b fix: 统一表格选择列显示逻辑，仅在bizState为'0'时显示
593296040 refactor(views): 统一容器类名从list-container改为sub-container
4dfadbe83 refactor(components): 重构操作按钮为动态配置方式

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: A recent commit `089b59e61` touched this exact dialog. Let me inspect it and `getId()`.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
commit 089b59e612087f114497fc3ff75f573245de392f
Author: jiangxuezhe <315811535@qq.com>
Date:   Mon Nov 23 09:48:07 2026 +0800

    bugfix: 7254 【姑苏维修资金】维修资金退款详情，退款利息计算弹框样式显示问题

    移植园区物管 bug6839 已验证修复(2b61e11d2)到 suzhufang-maintain 分支：
    zs-dialog 设 zs-size=common + 布局样式修正，消除弹框 footer 按钮被拉开/列宽失衡。
    禅道 bug7254；cherry-pick 逐字复用已验证 diff。

 .../components/RefundInterestDialog.vue            | 67 ++++++++++++++++------
 1 file changed, 51 insertions(+), 16 deletions(-)
===DIFF===
commit 089b59e612087f114497fc3ff75f573245de392f
Author: jiangxuezhe <315811535@qq.com>
Date:   Mon Nov 23 09:48:07 2026 +0800

    bugfix: 7254 【姑苏维修资金】维修资金退款详情，退款利息计算弹框样式显示问题

    移植园区物管 bug6839 已验证修复(2b61e11d2)到 suzhufang-maintain 分支：
    zs-dialog 设 zs-size=common + 布局样式修正，消除弹框 footer 按钮被拉开/列宽失衡。
    禅道 bug7254；cherry-pick 逐字复用已验证 diff。

diff --git a/src/views/maintenance/refundNotice/components/RefundInterestDialog.vue b/src/views/maintenance/refundNotice/components/RefundInterestDialog.vue
index 5233b0304..bde4a1ae7 100644
--- a/src/views/maintenance/refundNotice/components/RefundInterestDialog.vue
+++ b/src/views/maintenance/refundNotice/components/RefundInterestDialog.vue
@@ -1,20 +1,30 @@
 <template>
-  <zs-dialog v-bind="$attrs" header="退款利息计算" v-on="$listeners" @open="reset" @close="close">
-    <zs-form ref="form" :model="form" :rules="rules" :disabled="loading || saving">
-      <el-form-item label="结息日期" prop="refundDate">
-        <zs-date-picker v-model="form.refundDate" type="date" placeholder="请选择结息日期" />
-      </el-form-item>
-      <el-form-item label="年利率(%)" prop="annualInterestRate">
-        <amount-input v-model="form.annualInterestRate" unit="%" placeholder="请输入年利率" />
-      </el-form-item>
-      <zs-button type="primary" :loading="loading" :disabled="saving" @click="calculate">计算利息</zs-button>
-    </zs-form>
-    <zs-table :data="tableData" :border="true" auto-height>
-      <zs-table-column label="业务账号" prop="account" />
-      <zs-table-column label="账户余额(元)" prop="accountBalance" formatter="amountFormatter" />
-      <zs-table-column label="利息(元)" prop="interest" formatter="amountFormatter" />
-      <zs-table-column label="计息后余额(元)" prop="interestCalculationBalance" formatter="amountFormatter" />
-    </zs-table>
+  <zs-dialog
+    class="refund-interest-dialog"
+    v-bind="$attrs"
+    header="退款利息计算"
+    zs-size="common"
+    fit-content
+    v-on="$listeners"
+    @open="reset"
+    @close="close">
+    <div class="refund-interest-content">
+      <zs-form ref="form" class="refund-interest-form" label-position="top" :model="form" :rules="rules" :disabled="loading || saving">
+        <el-form-item label="结息日期" prop="refundDate">
+          <zs-date-picker v-model="form.refundDate" type="date" placeholder="请选择结息日期" />
+        </el-form-item>
+        <el-form-item label="年利率(%)" prop="annualInterestRate">
+          <amount-input v-model="form.annualInterestRate" unit="%" placeholder="请输入年利率" />
+        </el-form-item>
+        <zs-button type="primary" :loading="loading" :disabled="saving" @click="calculate">计算利息</zs-button>
+      </zs-form>
+      <zs-table :data="tableData" :border="true" auto-height>
+        <zs-table-column label="业务账号" prop="account" />
+        <zs-table-column label="账户余额(元)" prop="accountBalance" formatter="amountFormatter" />
+        <zs-table-column label="利息(元)" prop="interest" formatter="amountFormatter" />
+        <zs-table-column label="计息后余额(元)" prop="interestCalculationBalance" formatter="amountFormatter" />
+      </zs-table>
+    </div>
     <template #footer>
       <zs-button :disabled="saving" @click="close">取消</zs-button>
       <zs-button type="primary" :loading="saving" :disabled="!calculatedParams || loading" @click="confirm">确认计息</zs-button>
@@ -107,3 +117,28 @@ export default {
   }
 }
 </script>
+
+<style scoped>
+.refund-interest-dialog :deep(.el-dialog) {
+  max-width: calc(100vw - 32px);
+}
+
+.refund-interest-content {
+  width: 100%;
+  min-width: 0;
+}
+
+.refund-interest-form {
+  display: flex;
+  flex-wrap: wrap;
+  align-items: flex-end;
+  gap: 16px;
+  margin-bottom: 20px;
+}
+
+.refund-interest-form > .el-form-item {
+  flex: 0 1 240px;
+  min-width: 0;
+  margin-bottom: 0;
+}
+</style>

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "refund_dialog_fix",
  "goal": "Fix dialog layout",
  "summary": "On 2026-11-23, commit 089b59e61 applied the verified ZenTao bug 7254 fix for the maintenance-fund refund interest dialog style issue, porting Yuanqu property management bug6839 verified fix 2b61e11d2 to the suzhufang-maintain branch by cherry-picking the verified diff. RefundInterestDialog.vue changed zs-dialog to class refund-interest-dialog, header Refund Interest Calculation, zs-size=common, fit-content, @open reset, and @close close; content was wrapped in refund-interest-content, the form used refund-interest-form with label-position=top and disabled loading or saving, settlement date and annual rate percent inputs and the Calculate Interest button were retained, the table retained account, balance, interest, and post-interest balance columns, and the footer retained Cancel and Confirm Interest. Scoped CSS limited the dialog width to calc(100vw - 32px) and added flex-wrap form layout with 240px items and 16px gap, eliminating stretched footer buttons and unbalanced column widths.",
  "ranges": "82-120",
  "source_extraction_id": "188ebb4c8c2d4a09aac084bf12693b2e",
  "version": 1,
  "memory_type": "events"
}
-->