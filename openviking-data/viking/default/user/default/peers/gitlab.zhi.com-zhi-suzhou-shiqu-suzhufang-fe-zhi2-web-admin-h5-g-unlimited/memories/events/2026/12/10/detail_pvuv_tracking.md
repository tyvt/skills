# Summary
On 2026-12-10, commit 80530bde1e added PV/UV read-count tracking for six Learning Garden detail page types. It added visitLogMixin to rich-text, problem, and video detail views; mapped rich-text types through toBizType with unmapped types returning null and not tracked; set problem pages to bizType 6; and displayed a view-mode 'Read count (total readers)' field using visitPv and visitUv.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 80530bde1e feat(article): 学习园地六类详情页阅读次数PV/UV埋点

diff --git a/src/views/article/components/detail.vue b/src/views/article/components/detail.vue
index 8ba79e30a6..55fd4334ed 100644
--- a/src/views/article/components/detail.vue
+++ b/src/views/article/components/detail.vue
@@ -67,10 +67,12 @@
   </div>
 </template>
 <script>import detailMixins from '@/mixins/detailMixins'
+import visitLogMixin from '@/mixins/visitLogMixin'
 import { RICH_TEXT_TYPE } from './enums'
+import { toBizType } from './visitBizType'
 export default {
   name: 'RichTextDetail',
-  mixins: [detailMixins],
+  mixins: [detailMixins, visitLogMixin],
   props: {
     richTextType: {
       type: String,
@@ -119,6 +121,10 @@ export default {
     }
   },
   computed: {
+    // 前端富文本类型 → 后端 bizType（未映射类型返回 null，不埋点）
+    visitBizType() {
+      return toBizType(this.richTextType)
+    },
     rules: function () {
       return {
         serviceType: [{
@@ -297,6 +303,18 @@ export default {
         },
         type: 'richtext',
         visible: this.form.importType == 1
+      }, {
+        label: '阅读次数（共阅读人数）',
+        value: `${this.visitPv}（${this.visitUv}）`,
+        layout: {
+          xs: 24,
+          sm: 24,
+          md: 12,
+          lg: 8,
+          xl: 8
+        },
+        type: 'text',
+        visible: this.formMode == 'view'
       }].filter((item) => item.visible == undefined || item.visible)
     }
   },
diff --git a/src/views/article/problem/detail.vue b/src/views/article/problem/detail.vue
index e7078402ab..f943aceaf2 100644
--- a/src/views/article/problem/detail.vue
+++ b/src/views/article/problem/detail.vue
@@ -83,9 +83,10 @@
   </div>
 </template>
 <script>import detailMixins from '@/mixins/detailMixins'
+import visitLogMixin from '@/mixins/visitLogMixin'
 export default {
   name: 'ProblemDetail',
-  mixins: [detailMixins],
+  mixins: [detailMixins, visitLogMixin],
   data() {
     return {
       primaryKey: 'problemId',
@@ -124,6 +125,10 @@ export default {
     }
   },
   computed: {
+    // 问题独立页 → 后端 bizType=6
+    visitBizType() {
+      return 6
+    },
     rules: function () {
       var validatePass = (rule, value, callback) => {
         if (value.length == 0 && this.form.problemGroup == 2) {
@@ -269,6 +274,18 @@ export default {
           xl: 24
         },
         type: 'richtext'
+      }, {
+        label: '阅读次数（共阅读人数）',
+        value: `${this.visitPv}（${this.visitUv}）`,
+        layout: {
+          xs: 24,
+          sm: 24,
+          md: 12,
+          lg: 8,
+          xl: 8
+        },
+        type: 'text',
+        visible: this.formMode == 'view'
       }].filter((item) => item.visible == undefined || item.visible)
     }
   },
diff --git a/src/views/article/video/detail.vue b/src/views/article/video/detail.vue
index bf9a194f20..48ff19edf1 100644
--- a/src/views/article/video/detail.vue
+++ b/src/views/article/video/detail.vue
@@ -66,9 +66,10 @@
   </div>
 </template>
 <script>import detailMixins from '@/mixins/detailMixins'
+import visitLogMixin from '@/mixins/visitLogMixin'
 export default {
   name: 'VideoDetail',
-  mixins: [de
[token-guard] 结果已截断；logRef=fa4238cdd2fb48fe922fb3991d68eacf，用 p0_log_read 窄读（2000字符/40行）。

<!-- MEMORY_FIELDS
{
  "event_name": "detail_pvuv_tracking",
  "goal": "Add detail read analytics",
  "summary": "On 2026-12-10, commit 80530bde1e added PV/UV read-count tracking for six Learning Garden detail page types. It added visitLogMixin to rich-text, problem, and video detail views; mapped rich-text types through toBizType with unmapped types returning null and not tracked; set problem pages to bizType 6; and displayed a view-mode 'Read count (total readers)' field using visitPv and visitUv.",
  "ranges": "0-26",
  "source_extraction_id": "4211bf7a48b84bb1b3a34c396e4b0e8e",
  "version": 1,
  "memory_type": "events"
}
-->