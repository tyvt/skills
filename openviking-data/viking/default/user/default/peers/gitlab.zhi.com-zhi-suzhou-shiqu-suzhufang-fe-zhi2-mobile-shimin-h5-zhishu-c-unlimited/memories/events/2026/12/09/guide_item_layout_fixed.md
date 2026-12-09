# Summary
On 2026-12-09, `pages_my/onlineService/index.vue` guide items were fixed: the title and forward uni-icons were wrapped in a `.guide-item` nowrap flex container, uni-icons was set to `flex-shrink:0` via `:deep(uni-icons)`, `.title` got `min-width:0`, and dead flex rules were removed from `.base-item` after confirming `.flex-column` only sets `flex-direction`.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: The file D:\repository\苏住房C\zhi2-mobile-shimin\src\pages_my\onlineService\index.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: The file D:\repository\苏住房C\zhi2-mobile-shimin\src\pages_my\onlineService\index.vue has been updated successfully.
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: Let me verify the edits landed correctly, then run the build.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房C"; cwdSource="workingDirectory"]
diff --git a/src/pages_my/onlineService/index.vue b/src/pages_my/onlineService/index.vue
index 1db0f009..a915262a 100644
--- a/src/pages_my/onlineService/index.vue
+++ b/src/pages_my/onlineService/index.vue
@@ -11,8 +11,10 @@
       <template v-if="type == 2">
         <base-card v-for="(item, index) in list" :key="index" class="base-item"
           @click="goto(`/pages_my/onlineService/PolicyDetail?id=${item.richTextId}&type=guide&title=${item.title}`)">
-          <span class="title">{{ item.title }}</span>
-          <uni-icons type="forward" size="14" color="#999" />
+          <div class="guide-item">
+            <span class="title">{{ item.title }}</span>
+            <uni-icons type="forward" size="14" color="#999" />
+          </div>
         </base-card>
       </template>
       <OnlineCass v-if="type == 3" :listData="list" />
@@ -201,18 +203,27 @@ onShow(() => {
 }

 .base-item {
-  display: flex;
-  align-items: center;
-  justify-content: space-between;
   width: 90%;
   background-color: #fff;
   padding: 32rpx;
   border-radius: 16rpx;
 }

+.guide-item {
+  display: flex;
+  align-items: center;
+  justify-content: space-between;
+  flex-wrap: nowrap;
+}
+
+.guide-item :deep(uni-icons) {
+  flex-shrink: 0;
+}
+
 .title {
   font-size: 32rpx;
   flex: 1;
+  min-width: 0;
   font-weight: 500;
   color: #333333;
   line-height: 48rpx;

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "guide_item_layout_fixed",
  "goal": "Fix guide item layout",
  "summary": "On 2026-12-09, `pages_my/onlineService/index.vue` guide items were fixed: the title and forward uni-icons were wrapped in a `.guide-item` nowrap flex container, uni-icons was set to `flex-shrink:0` via `:deep(uni-icons)`, `.title` got `min-width:0`, and dead flex rules were removed from `.base-item` after confirming `.flex-column` only sets `flex-direction`.",
  "ranges": "33-48",
  "source_extraction_id": "b77df40a4c464cfeb1f9c2db79643abe",
  "version": 1,
  "memory_type": "events"
}
-->