# Summary
On 2026-12-08, src/pages/monthly-report/form.vue was updated twice and src/styles/monthly-report.scss was updated; the diff changed leaf grouping to compute ancestor headings from differences between adjacent leaf paths and to render .mr-group-title views before each card.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\repository\苏住房防汛C端\src\pages\monthly-report\form.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\repository\苏住房防汛C端\src\pages\monthly-report\form.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\repository\苏住房防汛C端\src\styles\monthly-report.scss has been updated successfully.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
 src/pages/monthly-report/form.vue     | 59 +++++++++++++++++------------------
 src/styles/monthly-report.scss        |  6 ++++
 tests/e2e/monthly-report-3098.spec.ts | 35 +++++++++++++++++++++
 3 files changed, 70 insertions(+), 30 deletions(-)
diff --git a/src/pages/monthly-report/form.vue b/src/pages/monthly-report/form.vue
index 2c42a14..4abea51 100644
--- a/src/pages/monthly-report/form.vue
+++ b/src/pages/monthly-report/form.vue
@@ -22,23 +22,19 @@ const sections = computed(() => {
   const items = detail.value?.items || []
   return items.map((l1: any, i: number) => {
     const groups: any[] = []
-    const walk = (nodes: any[]) => {
-      (nodes || []).forEach((n) => {
-        const children = n.children || []
-        if (children.length === 0) {
-          groups.push({ key: n.itemKey, title: n.itemName, leaf: n })
-        } else {
-          children.forEach((c: any) => {
-            if ((c.children || []).length === 0) groups.push({ key: c.itemKey, title: c.itemName, leaf: c })
-            else walk(c.children)
-          })
-          if (!children.some((c: any) => (c.children || []).length)) {
-            // 二级本身无更深层叶子时已覆盖
-          }
-        }
-      })
+    let prevPath: string[] = []
+    const walk = (node: any, path: string[]) => {
+      const children = node.children || []
+      if (children.length === 0) {
+        // 相邻叶子的祖先路径 diff：只在分组标题变化时输出，避免重复渲染
+        const headings = path.filter((title, idx) => title && title !== prevPath[idx])
+        groups.push({ key: node.itemKey, title: node.itemName, leaf: node, headings })
+        prevPath = path
+        return
+      }
+      children.forEach((c: any) => walk(c, [...path, node.itemName].filter(Boolean)))
     }
-    walk(l1.children || [l1])
+    ;(l1.children || [l1]).forEach((n: any) => walk(n, []))
     return { key: l1.itemKey, title: `${String(i + 1).padStart(2, '0')} ${l1.itemName}`, groups }
   })
 })
@@ -186,20 +182,23 @@ async function load() {
       </view>
       <view class="mr-section-title">{{ current.title }}</view>

-      <view v-for="g in current.groups" :key="g.key" class="mr-card">
-        <view class="mr-title" style="font-size:15px;">{{ g.title }}</view>
-        <view class="mr-field" v-if="g.leaf.monthEditable !== false">
-          <text class="mr-field-label"><text class="mr-required">*</text>本月新增</text>
-          <input class="mr-field-input" type="digit" :value="values[g.key]?.monthValue || ''" placeholder="请输入" @input="onMonthInput(g.leaf, $event.detail.value)" />
-        </view>
-        <view class="mr-field" v-if="g.leaf.historyEditable !== false">
-          <text class="mr-field-label"><text class="mr-required">*</text>历史累计</text>
-          <input class="mr-field-input" type="digit" :value="values[g.key]?.historyValue || ''" placeholder="请输入" @input="onHistoryInput(g.leaf, $event.detail.value)" />
-        </view>
-        <view class="mr-field">
-          <text class="mr-field-label">备注</text>
-          <textarea class="mr-field-input mr-field-textarea" :value="values[g.key]?.remark || ''" placeholder="请输入" maxlength="500" auto-height="false" @input="onRemarkInput(g.leaf, $event.detail.value)" />
-          <text class="mr-field-tip">{{ (values[g.key]?.remark || '').length }}/500</text>
+      <view v-for="g in current.groups" :key="g.key">
+        <view v-for="(h, hi) in g.headings" :key="hi" class="mr-group-title">{{ h }}</view>
+        <view class="mr-card">
+          <view class="mr-title" style="font-size:15px;">{{ g.title }}</view>
+          <view class="mr-field" v-if="g.leaf.monthEditable !== false">
+            <text class="mr-field-label"><text class="mr-required">*</text>本月新增</text>
+            <input class="mr-field-input" type="digit" :value="values[g.key]?.monthValue || ''" placeholder="请输入" @input="onMonthInput(g.leaf, $event.detail.value)" />
+          </view>
+          <view class="mr-field" v-if="g.leaf.historyEditable !== false">
+            <text class="mr-field-label"><text class="mr-required">*</text>历史累计</text>
+            <input class="mr-field-input" type="digit" :value="values[g.key]?.historyValue || ''" placeholder="请输入" @input="onHistoryInput(g.leaf, $event.detail.value)" />
+          </view>
+          <view class="mr-field">
+            <text class="mr-field-label">备注</text>
+            <textarea class="mr-field-input mr-field-textarea" :value="values[g.key]?.remark || ''" placeholder="请输入" maxlength="500" auto-height="false" @input="onRemarkInput(g.leaf, $event.detail.value)" />
+            <text class="mr-field-tip">{{ (values[g.key]?.remark || '').length }}/500</text>
+          </view>
         </view>
       </view>
       <view v-if="!current.groups.length" class="mr-card mr-muted" style="text-align:center;">暂无填报项</view>
[stderr]
warning: in the working copy of 'tests/e2e/monthly-report-3098.spec.ts', LF will be replaced by CRLF the next time Git touches it

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "report_form_updated",
  "goal": "Update monthly report form",
  "summary": "On 2026-12-08, src/pages/monthly-report/form.vue was updated twice and src/styles/monthly-report.scss was updated; the diff changed leaf grouping to compute ancestor headings from differences between adjacent leaf paths and to render .mr-group-title views before each card.",
  "ranges": "2-6,56-95",
  "source_extraction_id": "427a3e60bdb446b4941fb921f6924f49",
  "version": 1,
  "memory_type": "events"
}
-->