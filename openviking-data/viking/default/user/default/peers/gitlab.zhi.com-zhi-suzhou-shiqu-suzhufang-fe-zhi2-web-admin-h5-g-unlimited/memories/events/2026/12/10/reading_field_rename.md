# Summary
Commit 2d29ed648 was reported with the article fix to move the reading statistic field after the title and rename it to "reading person-times"; it changed src/views/article/components/detail.vue, src/views/article/problem/detail.vue, and src/views/article/video/detail.vue, totaling 3 files changed with 36 insertions and 36 deletions.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: === 94f49c7c1 改动文件 ===
94f49c7c1 fix(article): 阅读统计字段移至标题后并改名为阅读人次
 src/views/article/components/detail.vue | 24 ++++++++++++------------
 src/views/article/problem/detail.vue    | 24 ++++++++++++------------
 src/views/article/video/detail.vue      | 24 ++++++++++++------------
 3 files changed, 36 insertions(+), 36 deletions(-)...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...=== 该提交 diff 内容 ===
commit 94f49c7c1ac29da762681d36186cbe3ea50492d5
Author: ty <example@example.com>
Date:   Tue Dec 8 11:47:12 2026 +0800

    fix(article): 阅读统计字段移至标题后并改名为阅读人次

diff --git a/src/views/article/components/detail.vue b/src/views/article/components/detail.vue
index 55fd4334e..93d889b88 100644
--- a/src/views/article/components/detail.vue
+++ b/src/views/article/components/detail.vue
@@ -242,6 +242,18 @@ export default {
           xl: 24
         },
         type: 'text'
+      }, {
+        label: '阅读人次',
+        value: `${this.visitPv}次（共${this.visitUv}人）`,
+        layout: {
+          xs: 24,
+          sm: 24,
+          md: 12,
+          lg: 8,
+          xl: 8
+        },
+        type: 'text',
+        visible: this.formMode == 'view'
       }, {
         label: '录入方式',
         value: this.form.importType,
@@ -303,18 +315,6 @@ export default {
         },
         type: 'richtext',
         visible: this.form.importType == 1
-      }, {
-        label: '阅读次数（共阅读人数）',
-        value: `${this.visitPv}（${this.visitUv}）`,
-        layout: {
-          xs: 24,
-          sm: 24,
-          md: 12,
-          lg: 8,
-          xl: 8
-        },
-        type: 'text',
-        visible: this.formMode == 'view'
       }].filter((item) => item.visible == undefined || item.visible)
     }
   },
diff --git a/src/views/article/problem/detail.vue b/src/views/article/problem/detail.vue
index f943aceaf..08fe22ed0 100644
--- a/src/views/article/problem/detail.vue
+++ b/src/views/article/problem/detail.vue
@@ -263,6 +263,18 @@ export default {
           xl: 24
         },
         type: 'text'
+      }, {
+        label: '阅读人次',
+        value: `${this.visitPv}次（共${this.visitUv}人）`,
+        layout: {

<!-- MEMORY_FIELDS
{
  "event_name": "reading_field_rename",
  "goal": "Record reading field change",
  "summary": "Commit 2d29ed648 was reported with the article fix to move the reading statistic field after the title and rename it to \"reading person-times\"; it changed src/views/article/components/detail.vue, src/views/article/problem/detail.vue, and src/views/article/video/detail.vue, totaling 3 files changed with 36 insertions and 36 deletions.",
  "ranges": "0-2,6-20",
  "source_extraction_id": "abb9499e708c49bb99e55d379cdc897e",
  "version": 2,
  "memory_type": "events"
}
-->