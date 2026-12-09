# Summary
On 2026-12-09, git diff showed that the C submodule also had unrequested changes in ListDetail.vue and QuestionDetail.vue removing the visit-stat display and CSS, and the assistant said these would be investigated before committing.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 等 C 端构建时,用 git diff 核对三仓改动范围(只读,确保无多余改动)。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房C"; cwdSource="workingDirectory"]
=== C端子模块 diff ===
 src/api/visitLog.js                           | 3 +--
 src/pages/news/components/ListDetail.vue      | 7 -------
 src/pages_my/onlineService/QuestionDetail.vue | 6 ------
 3 files changed, 1 insertion(+), 15 deletions(-)
=== G端子模块 diff ===
 src/api/article/visitLog.js | 2 +-
 1 file changed, 1 insertion(+), 1 deletion(-)
=== 后端 diff ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: 注意到两个异常,需要查清:
1. C 端 diff 里有 2 个我没改的 `.vue` 文件(`ListDetail.vue`、`QuestionDetail.vue`)
2. 后端 `git status` 带路径返回空,但我确实改了 controller 和新增了 DTO

先查清楚再提交。
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-shimin-h5-zhishu-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房C"; cwdSource="workingDirectory"]
=== C端 两个vue改动内容 ===
diff --git a/src/pages/news/components/ListDetail.vue b/src/pages/news/components/ListDetail.vue
index dc74bea7..1e07de07 100644
--- a/src/pages/news/components/ListDetail.vue
+++ b/src/pages/news/components/ListDetail.vue
@@ -5,7 +5,6 @@
       {{ detail.publishTime }}
     </div>
     <div class="source">{{ detail.source || detail.publishUnit }}</div>
-    <div v-if="visitLoaded" class="visit-stat">阅读次数（共阅读人数）：{{ visitPv }}（{{ visitUv }}）</div>
     <div class="w-e-text-container">
       <ZsRichText :nodes="detail.content || detail.msgContent" @itemclick="itemClick" />
     </div>
@@ -60,12 +59,6 @@ const itemClick = (ev) => {
   margin-bottom: 30rpx;
   line-height: 36rpx;
 }
-.visit-stat {
-  font-size: 24rpx;
-  color: #999;
-  margin-bottom: 20rpx;
-  line-height: 36rpx;
-}
 .rich-text {
   font-size: 28rpx;
   color: #666666;
diff --git a/src/pages_my/onlineService/QuestionDetail.vue b/src/pages_my/onlineService/QuestionDetail.vue
index 29df2000..89979d93 100644
--- a/src/pages_my/onlineService/QuestionDetail.vue
+++ b/src/pages_my/onlineService/QuestionDetail.vue
@@ -2,7 +2,6 @@
   <div class="container">
     <div class="title">问：</div>
     <div class="content first">{{ detail.content }}</div>
-    <div v-if="visitLoaded" class="visit-stat">阅读次数（共阅读人数）：{{ visitPv }}（{{ visitUv }}）</div>
     <div class="title">答：</div>
     <div class="content">
       <ZsRichText :nodes="detail.answer" />
@@ -74,9 +73,4 @@ export default {
 .first {
   margin-bottom: 20px;
 }
-.visit-stat {
-  font-size: 12px;
-  color: #999;
-  margin-bottom: 12px;
-}
 </style>
=== C端 visitLog diff ===
diff --git a/src/api/visitLog....

<!-- MEMORY_FIELDS
{
  "event_name": "unexpected_diff_detected",
  "goal": "Inspect unexpected diff",
  "summary": "On 2026-12-09, git diff showed that the C submodule also had unrequested changes in ListDetail.vue and QuestionDetail.vue removing the visit-stat display and CSS, and the assistant said these would be investigated before committing.",
  "ranges": "133-151",
  "source_extraction_id": "06f1f9392ce54dce99628f61462b27ff",
  "version": 1,
  "memory_type": "events"
}
-->