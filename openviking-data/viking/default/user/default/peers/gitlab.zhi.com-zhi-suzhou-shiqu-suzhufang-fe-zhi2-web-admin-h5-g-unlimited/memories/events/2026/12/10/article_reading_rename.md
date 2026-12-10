# Summary
On 2026-12-10, commit 94f49c7c1 was reported as a `fix(article)` that moved the reading statistic field after the title and renamed it to `阅读人次` in `src/views/article/components/detail.vue`, `src/views/article/problem/detail.vue`, and `src/views/article/video/detail.vue`; the new value format was `${this.visitPv}次（共${this.visitUv}人）` and the old label was `阅读次数（共阅读人数）`.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 94f49c7c1 fix(article): 阅读统计字段移至标题后并改名为阅读人次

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
+          xs: 24,
+          sm: 24,
+          md: 12,
+          lg: 8,
+          xl: 8
+        },
+        type: 'text',
+        visible: this.formMode == 'view'
       }, {
         label: '答案',
         value: this.form.answer,
@@ -274,18 +286,6 @@ export default {
           xl: 24
         },
         type: 'richtext'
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
diff --git a/src/views/article/video/detail.vue b/src/views/article/video/detail.vue
index 48ff19edf..11535541f 100644
--- a/src/views/article/video/detail.vue
+++ b/src/views/article/video/detail.vue
@@ -189,6 +189,18 @@ export default {
           xl: 8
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
         label: '视频',
         value: this.form.videoSite,
@@ -246,18 +258,6 @@ export default {
         },
         type: 'text',
         visible: this.formMode == 'view'
-      }, {
-        label: '阅读次数（共阅读人数）',
-        v
[token-guard] 结果已截断；logRef=2e07149bcea549258c7034ccbc0d36f3，用 p0_log_read 窄读（2000字符/40行）。
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: 拿到改名后的准确字段格式。现在读取三文件当前实际内容（git status 干净、行号锚点有效），确认精确插入点。用 pwsh 带行号输出，避免脱敏。

<!-- MEMORY_FIELDS
{
  "event_name": "article_reading_rename",
  "goal": "Record article reading change",
  "summary": "On 2026-12-10, commit 94f49c7c1 was reported as a `fix(article)` that moved the reading statistic field after the title and renamed it to `阅读人次` in `src/views/article/components/detail.vue`, `src/views/article/problem/detail.vue`, and `src/views/article/video/detail.vue`; the new value format was `${this.visitPv}次（共${this.visitUv}人）` and the old label was `阅读次数（共阅读人数）`.",
  "ranges": "1-30",
  "source_extraction_id": "b2c3df5053d447e09e0f08c8ce7c8376",
  "version": 1,
  "memory_type": "events"
}
-->