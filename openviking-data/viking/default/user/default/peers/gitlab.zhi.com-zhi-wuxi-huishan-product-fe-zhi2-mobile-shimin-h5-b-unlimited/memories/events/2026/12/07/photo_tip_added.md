# Summary
Commit bbab932c8b779e3e0b0683d18b3ce4bda1b1adc1 by ty <example@example.com> dated 2026-12-07 added a pink on-site photo hint to image upload areas in five places for bug7315; the diff changed src/pages_facility/issue/components/ReplyDialog.vue and src/pages_facility/repair/submit.vue and used a scene-photo-tip class colored #FF6B81.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom="D:\\repository\\物业手持B端"; cwdSource="workingDirectory"]
commit bbab932c8b779e3e0b0683d18b3ce4bda1b1adc1
Author: ty <example@example.com>
Date:   Mon Dec 7 16:29:55 2026 +0800

    fix: bug7315 图片上传区增加现场拍照粉色提示(5处)

diff --git a/src/pages_facility/issue/components/ReplyDialog.vue b/src/pages_facility/issue/components/ReplyDialog.vue
index 9afbe99..d3ead4a 100644
--- a/src/pages_facility/issue/components/ReplyDialog.vue
+++ b/src/pages_facility/issue/components/ReplyDialog.vue
@@ -11,7 +11,7 @@
         <div class="textarea-box">
           <ZsTextarea v-model="form.content" :placeholder="`请输入${contentLabel}`" :maxlength="500" />
         </div>
-        <div class="reply-upload-label">附件：</div>
+        <div class="reply-upload-label">附件：<text class="scene-photo-tip">现场拍照</text></div>
         <div class="reply-upload-tip">最多上传9张图片，每张图片不超过5M，仅可上传jpg/jpeg/png</div>
         <ZsUploader v-model="form.images" :limit="9" :max="5" iconType="default" camera-watermark>
           <template #icon>
@@ -159,6 +159,11 @@ defineExpose({ open })
   line-height: 46rpx;
   margin: 64rpx 0 24rpx;
 }
+.scene-photo-tip{
+  font-size: 24rpx;
+  color: #FF6B81;
+  margin-left: 16rpx;
+}
 .reply-upload-tip{
   font-weight: 400;
   font-size: 24rpx;
diff --git a/src/pages_facility/repair/submit.vue b/src/pages_facility/repair/submit.vue
index 54d249a..3406d79 100644
--- a/src/pages_facility/repair/submit.vue
+++ b/src/pages_facility/repair/submit.vue
@@ -60,7 +60,10 @@
       </div>
       <div class="section-card">
         <div class="section-title-box">
-          <div class="section-title">请上传图片</div>
+          <div class="section-title-left">
+            <div class="section-title">请上传图片</div>
+            <text class="scene-photo-tip">现场拍照</text>
+          </div>
           <div class="section-tip">{{ uploadedCount }}/9</div>
         </div>
         <ZsUploader
@@ -615,6 +618,18 @@ page {
   color: #0A3D62;
 }

+.section-title-left {
+  display: flex;
+  align-items: center;
+}
+
+.scene-photo-tip {
+  font-size: 24rpx;
+  line-height: 34rpx;
+  color: #FF6B81;
+  margin-left: 16rpx;
+}
+
 .form-card {
   margin-top: 20rpx;
   padding-top: 12rpx;

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "photo_tip_added",
  "goal": "Record image upload hint fix",
  "summary": "Commit bbab932c8b779e3e0b0683d18b3ce4bda1b1adc1 by ty <example@example.com> dated 2026-12-07 added a pink on-site photo hint to image upload areas in five places for bug7315; the diff changed src/pages_facility/issue/components/ReplyDialog.vue and src/pages_facility/repair/submit.vue and used a scene-photo-tip class colored #FF6B81.",
  "ranges": "0-16",
  "source_extraction_id": "46510cda05ae4af4a5eeadc3981eb0b9",
  "version": 1,
  "memory_type": "events"
}
-->