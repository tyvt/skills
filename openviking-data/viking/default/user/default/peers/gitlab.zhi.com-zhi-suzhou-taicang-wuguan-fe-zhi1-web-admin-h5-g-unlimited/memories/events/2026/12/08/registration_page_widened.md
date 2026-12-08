# Summary
On 2026-12-08, commit d6bd476b7 (style(register): 加宽企业注册页版心至90vw) changed src/views/register/index.vue in 5 lines (5 insertions, 5 deletions), replacing max-width: 1440px and width: min(1440px, calc(100% - 48px/40px)) with 90vw for .registration-heading, .registration-content > .white-container, .create-grid, .registration-page-footer, and the mobile media-query .white-container.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\太仓G"; cwdSource="workingDirectory"]
d6bd476b7 style(register): 加宽企业注册页版心至90vw
 src/views/register/index.vue | 10 +++++-----
 1 file changed, 5 insertions(+), 5 deletions(-)
diff --git a/src/views/register/index.vue b/src/views/register/index.vue
index 75bac30e6..c3d52ef57 100644
--- a/src/views/register/index.vue
+++ b/src/views/register/index.vue
@@ -950,7 +950,7 @@ export default {
   letter-spacing: 1px;
 }
 .registration-heading {
-  max-width: 1440px;
+  max-width: 90vw;
   margin: 30px auto 14px;
   padding: 0 24px;
   display: flex;
@@ -1349,7 +1349,7 @@ export default {
   flex-direction: column;
 }
 .registration-content > .white-container {
-  width: min(1440px, calc(100% - 48px));
+  width: 90vw;
   margin: 24px auto;
   padding: 24px;
   align-items: flex-start;
@@ -1364,7 +1364,7 @@ export default {
   min-width: 0;
 }
 .create-grid {
-  width: min(1440px, calc(100% - 48px));
+  width: 90vw;
   margin: 24px auto 36px;
   display: grid;
   grid-template-columns: 380px minmax(0, 1fr);
@@ -1757,7 +1757,7 @@ export default {
 }
 .registration-page-footer {
   display: flex;
-  width: min(1440px, calc(100% - 48px));
+  width: 90vw;
   align-items: center;
   justify-content: space-between;
   gap: 20px;
@@ -1806,7 +1806,7 @@ export default {
     flex-direction: column;
   }
   .registration-content > .white-container {
-    width: min(1440px, calc(100% - 40px));
+    width: 90vw;
     margin: 18px auto;
     padding: 20px;
   }

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "registration_page_widened",
  "goal": "Widen enterprise registration page",
  "summary": "On 2026-12-08, commit d6bd476b7 (style(register): 加宽企业注册页版心至90vw) changed src/views/register/index.vue in 5 lines (5 insertions, 5 deletions), replacing max-width: 1440px and width: min(1440px, calc(100% - 48px/40px)) with 90vw for .registration-heading, .registration-content > .white-container, .create-grid, .registration-page-footer, and the mobile media-query .white-container.",
  "ranges": "195-207",
  "source_extraction_id": "8347e8b5757a441abc694d5e2cfcf146",
  "version": 1,
  "memory_type": "events"
}
-->