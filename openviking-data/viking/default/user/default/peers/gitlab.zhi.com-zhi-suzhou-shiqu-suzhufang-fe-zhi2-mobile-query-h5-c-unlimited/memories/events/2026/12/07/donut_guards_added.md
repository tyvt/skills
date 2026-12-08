# Summary
On 2026-12-07, six donut-segment circles in `src/pages/home/index.vue` gained `v-if` guards: `revenue.share[0].pc > 0`, `revenue.share[1].pc > 0`, `revenue.share[2].pc > 0`, `repair.parts[0].pc > 0`, `repair.parts[1].pc > 0`, and `r.pct > 0`; the diff showed one file changed with 6 insertions and 6 deletions.
# 2026-12-07 (Monday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: User confirmed. Let me backfill the plan frontmatter and apply the fix to all 6 segments.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\plan\苏住房防汛C端\session-5be56f78-08cb-41f4-83f8-5b36c0b53f3c.md has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Updated todo list: 1 pending, 1 in progress, 4 completed.
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Now let me apply the fix — add `v-if` guards to all 6 zero-value donut segments.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\repository\苏住房防汛C端\src\pages\home\index.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\repository\苏住房防汛C端\src\pages\home\index.vue has been updated successfully.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The file D:\repository\苏住房防汛C端\src\pages\home\index.vue has been updated successfully.
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Let me verify all 6 segments are covered and check the diff.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房防汛C端; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=7; matchedTotal=7.]
D:\repository\苏住房防汛C端\src\pages\home\index.vue:463 |                   <circle v-if="revenue.share[0].pc > 0" class="donut-seg seg-secondary" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[0].pc + ', 100'" stroke-dashoffset="25" />
D:\repository\苏住房防汛C端\src\pages\home\index.vue:464 |                   <circle v-if="revenue.share[1].pc > 0" class="donut-seg seg-primary" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[1].pc + ', 100'" :stroke-dashoffset="25 - revenue.share[0].pc" />
D:\repository\苏住房防汛C端\src\pages\home\index.vue:465 |                   <circle v-if="revenue.share[2].pc > 0" class="donut-seg seg-violet" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[2].pc + ', 100'" :stroke-dashoffset="25 - revenue.share[0].pc - revenue.share[1].pc" />
D:\repository\苏住房防汛C端\src\pages\home\index.vue:529 |                   <circle v-if="repair.parts[0].pc > 0" class="donut-seg seg-primary" cx="18" cy="18" r="15.9155" :stroke-dasharray="repair.parts[0].pc + ', 100'" stroke-dashoffset="25" />
D:\repository\苏住房防汛C端\src\pages\home\index.vue:530 |                   <circle v-if="repair.parts[1].pc > 0" class="donut-seg seg-emerald" cx="18" cy="18" r="15.9155" :stroke-dasharray="repair.parts[1].pc + ', 100'" :stroke-dashoffset="25 - repair.parts[0].pc" />
D:\repository\苏住房防汛C端\src\pages\home\index.vue:644 |                   <circle v-if="r.pct > 0" class="donut-seg seg-emerald" cx="18" cy="18" r="15.9155" :stroke-dasharray="r.pct + ', 100'" stroke-dashoffset="25" />
D:\repository\苏住房防汛C端\src\pages\home\index.vue:810 | .donut-seg { fill: none; stroke-width: 3.5; stroke-linecap: round; }
[Notice: 7 items displayed; complete=true; TruncatedBy: none; nextOffset=7; omitted=0; total=7; failed=0.]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
 src/pages/home/index.vue | 12 ++++++------
 1 file changed, 6 insertions(+), 6 deletions(-)
=== diff ===
diff --git a/src/pages/home/index.vue b/src/pages/home/index.vue
index 7338348..86d0dda 100644
--- a/src/pages/home/index.vue
+++ b/src/pages/home/index.vue
@@ -460,9 +460,9 @@ const publicData = computed(() => {
               <view class="donut-wrap">
                 <svg class="donut" viewBox="0 0 36 36">
                   <circle class="donut-track" cx="18" cy="18" r="15.9155" />
-                  <circle class="donut-seg seg-secondary" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[0].pc + ', 100'" stroke-dashoffset="25" />
-                  <circle class="donut-seg seg-primary" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[1].pc + ', 100'" :stroke-dashoffset="25 - revenue.share[0].pc" />
-                  <circle class="donut-seg seg-violet" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[2].pc + ', 100'" :stroke-dashoffset="25 - revenue.share[0].pc - revenue.share[1].pc" />
+                  <circle v-if="revenue.share[0].pc > 0" class="donut-seg seg-secondary" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[0].pc + ', 100'" stroke-dashoffset="25" />
+                  <circle v-if="revenue.share[1].pc > 0" class="donut-seg seg-primary" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[1].pc + ', 100'" :stroke-dashoffset="25 - revenue.share[0].pc" />
+                  <circle v-if="revenue.share[2].pc > 0" class="donut-seg seg-violet" cx="18" cy="18" r="15.9155" :stroke-dasharray="revenue.share[2].pc + ', 100'" :stroke-dashoffset="25 - revenue.share[0].pc - revenue.share[1].pc" />
                 </svg>
               </view>
               <view class="share-legend">
@@ -526,8 +526,8 @@ const publicData = computed(() => {
               <view class="donut-wrap">
                 <svg class="donut" viewBox="0 0 36 36">
                   <circle class="donut-track" cx="18" cy="18" r="15.9155" />
-                  <circle class="donut-seg seg-primary" cx="18" cy="18" r="15.9155" :stroke-dasharray="repair.parts[0].pc + ', 100'" stroke-dashoffset="25" />
-                  <circle class="donut-seg seg-emerald" cx="18" cy="18" r="15.9155" :stroke-dasharray="repair.parts[1].pc + ', 100'" :stroke-dashoffset="25 - repair.parts[0].pc" />
+                  <circle v-if="repair.parts[0].pc > 0" class="donut-seg seg-primary" cx="18" cy="18" r="15.9155" :stroke-dasharray="repair.parts[0].pc + ', 100'" stroke-dashoffset="25" />
+                  <circle v-if="repair.parts[1].pc > 0" class="donut-seg seg-emerald" cx="18" cy="18" r="15.9155" :stroke-dasharray="repair.parts[1].pc + ', 100'" :stroke-dashoffset="25 - repair.parts[0].pc" />
                 </svg>
                 <text class="donut-center">工单构成</text>
               </view>
@@ -641,7 +641,7 @@ const publicData = computed(() => {
               <view class="rate-wrap">
                 <svg class="rate-donut" viewBox="0 0 36 36">
                   <circle class="donut-track" cx="18" cy="18" r="15.9155" />
-                  <circle class="donut-seg seg-emerald" cx="18" cy="18" r="15.9155" :stroke-dasharray="r.pct + ', 100'" stroke-dashoffset="25" />
+                  <circle v-if="r.pct > 0" class="donut-seg seg-emerald" cx="18" cy="18" r="15.9155" :stroke-dasharray="r.pct + ', 100'" stroke-dashoffset="25" />
                 </svg>
                 <text class="rate-text">{{ r.pct }}%</text>
               </view>
[stderr]
warning: in the working copy of 'src/pages/home/index.vue', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'src/pages/home/index.vue', LF will be replaced by CRLF the next time Git touches it

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "donut_guards_added",
  "goal": "Add zero-value guards",
  "summary": "On 2026-12-07, six donut-segment circles in `src/pages/home/index.vue` gained `v-if` guards: `revenue.share[0].pc > 0`, `revenue.share[1].pc > 0`, `revenue.share[2].pc > 0`, `repair.parts[0].pc > 0`, `repair.parts[1].pc > 0`, and `r.pct > 0`; the diff showed one file changed with 6 insertions and 6 deletions.",
  "ranges": "45-98",
  "source_extraction_id": "a317e21d8d15448ab391cf0a05644d74",
  "version": 1,
  "memory_type": "events"
}
-->