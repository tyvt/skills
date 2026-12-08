# Summary
On 2026-12-07, src/pages/home/index.vue was changed so benefit and repair trend charts use a .trend-chart wrapper, SVG preserveAspectRatio becomes none, y-axis and x-axis labels render as absolutely positioned HTML text, swatches become inline-block, and related CSS was updated. A background build named "Build H5 bundle after chart fix" started, and the H5 build completed with EXIT=0.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
started background job bash-35246e37600845d3 ("Build H5 bundle after chart fix")
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]
 src/pages/home/index.vue | 51 ++++++++++++++++++++++++++----------------------
 1 file changed, 28 insertions(+), 23 deletions(-)
diff --git a/src/pages/home/index.vue b/src/pages/home/index.vue
index 2b1501d..67c93aa 100644
--- a/src/pages/home/index.vue
+++ b/src/pages/home/index.vue
@@ -484,15 +484,17 @@ const publicData = computed(() => {
                 <text class="trend-lg"><text class="trend-swatch trend-swatch-agr"></text>已签约专户数</text>
                 <text class="trend-lg"><text class="trend-swatch trend-swatch-fund"></text>资金总额</text>
               </view>
-              <svg class="trend-svg" viewBox="0 0 320 150" preserveAspectRatio="xMidYMid meet">
-                <g v-for="(g, gi) in benefitTrend.grids" :key="'bg' + gi">
-                  <line class="trend-grid" x1="34" :y1="g.y" x2="310" :y2="g.y" />
-                  <text class="trend-axis" x="30" :y="g.y + 3">{{ g.label }}</text>
-                </g>
-                <rect v-for="(b, bi) in benefitTrend.bars" :key="'bb' + bi" class="trend-bar" :class="b.cls" :x="b.x" :y="b.y" :width="b.w" :height="b.h" rx="1" />
-                <polyline class="trend-line trend-line-fund" :points="benefitTrend.fundPts" />
-                <text v-for="(m, mi) in benefitTrend.months" :key="'bm' + mi" class="trend-axis trend-month" :x="m.x" y="146">{{ m.label }}</text>
-              </svg>
+              <view class="trend-chart">
+                <svg class="trend-svg" viewBox="0 0 320 150" preserveAspectRatio="none">
+                  <g v-for="(g, gi) in benefitTrend.grids" :key="'bg' + gi">
+                    <line class="trend-grid" x1="34" :y1="g.y" x2="310" :y2="g.y" />
+                  </g>
+                  <rect v-for="(b, bi) in benefitTrend.bars" :key="'bb' + bi" class="trend-bar" :class="b.cls" :x="b.x" :y="b.y" :width="b.w" :height="b.h" rx="1" />
+                  <polyline class="trend-line trend-line-fund" :points="benefitTrend.fundPts" />
+                </svg>
+                <text v-for="(g, gi) in benefitTrend.grids" :key="'bgy' + gi" class="trend-axis-y" :style="{ top: (g.y / 150 * 100) + '%' }">{{ g.label }}</text>
+                <text v-for="(m, mi) in benefitTrend.months" :key="'bm' + mi" class="trend-axis-x" :style="{ left: (m.x / 320 * 100) + '%' }">{{ m.label }}</text>
+              </view>
             </view>
           </template>
         </view>
@@ -547,16 +549,18 @@ const publicData = computed(() => {
                 <text class="trend-lg"><text class="trend-swatch trend-swatch-done"></text>已完成工单</text>
                 <text class="trend-lg"><text class="trend-swatch trend-swatch-undone"></text>未完成工单</text>
               </view>
-              <svg class="trend-svg" viewBox="0 0 320 150" preserveAspectRatio="xMidY

[...]

>{{ m.label }}</text>
-              </svg>
+              <view class="trend-chart">
+                <svg class="trend-svg" viewBox="0 0 320 150" preserveAspectRatio="none">
+                  <g v-for="(g, gi) in repairTrend.grids" :key="'g' + gi">
+                    <line class="trend-grid" x1="34" :y1="g.y" x2="310" :y2="g.y" />
+                  </g>
+                  <rect v-for="(b, bi) in repairTrend.bars" :key="'b' + bi" class="trend-bar" :x="b.x" :y="b.y" :width="b.w" :height="b.h" rx="1" />
+                  <polyline class="trend-line trend-line-done" :points="repairTrend.donePts" />
+                  <polyline class="trend-line trend-line-undone" :points="repairTrend.undonePts" />
+                </svg>
+                <text v-for="(g, gi) in repairTrend.grids" :key="'gy' + gi" class="trend-axis-y" :style="{ top: (g.y / 150 * 100) + '%' }">{{ g.label }}</text>
+                <text v-for="(m, mi) in repairTrend.months" :key="'m' + mi" class="trend-axis-x" :style="{ left: (m.x / 320 * 100) + '%' }">{{ m.label }}</text>
+              </view>
             </view>
           </template>
         </view>
@@ -829,14 +833,15 @@ $xs: 4px; $sm: 8px; $md: 12px; $lg: 16px; $xl: 24px;
 .trend-wrap { display: flex; flex-direction: column; gap: $sm; }
 .trend-legend { display: flex; flex-wrap: wrap; gap: $md; }
 .trend-lg { display: inline-flex; align-items: center; gap: 4px; font-size: 14px; color: $on-variant; }
-.trend-swatch { width: 10px; height: 10px; border-radius: 2px; flex: none; }
+.trend-swatch { display: inline-block; width: 10px; height: 10px; border-radius: 2px; flex: none; }
 .trend-swatch-add { background: $primary; }
 .trend-swatch-done { background: $emerald; }
 .trend-swatch-undone { background: #ff8400; }
-.trend-svg { width: 100%; height: 150px; }
+.trend-chart { position: relative; width: 100%; height: 150px; }
+.trend-svg { display: block; width: 100%; height: 150px; }
 .trend-grid { stroke: $outline-variant; stroke-width: 1; stroke-dasharray: 3 3; opacity: .5; }
-.trend-axis { fill: $on-variant; font-size: 14px; }
-.trend-month { text-anchor: middle; }
+.trend-axis-y { position: absolute; left: 0; width: 9.375%; text-align: right; transform: translateY(-50%); font-size: 12px; color: $on-variant; }
+.trend-axis-x { position: absolute; bottom: 2.7%; transform: translateX(-50%); font-size: 12px; color: $on-variant; white-space: nowrap; }
 .trend-bar { fill: $primary; opacity: .85; }
 .trend-line { fill: none; stroke-width: 2; stroke-linejoin: round; stroke-linecap: round; }
 .trend-line-done { stroke: $emerald; }
[stderr]
warning: in the working copy of 'src/pages/home/index.vue', LF will be replaced by CRLF the next time Git touches it
warning: in the working copy of 'src/pages/home/index.vue', LF will be replaced by CRLF the next time Git touches it

[exit code: 0]

(Omitted 742 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-V4ZWmp\session-ee637487fff9\76cc25b25df4-ops_bash.txt. Use read with offset/limit, or grep this path to search within it.)
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: (no new output)
[status: completed, exit code: 0]
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房防汛C端"; cwdSource="workingDirectory"]

欢迎将web站点部署到uniCloud前端网页托管平台，高速、免费、安全、省心，详见：https://uniapp.dcloud.io/uniCloud/hosting
DONE  Build complete.
EXIT=0

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "trend_chart_fix",
  "goal": "Fix trend chart labels",
  "summary": "On 2026-12-07, src/pages/home/index.vue was changed so benefit and repair trend charts use a .trend-chart wrapper, SVG preserveAspectRatio becomes none, y-axis and x-axis labels render as absolutely positioned HTML text, swatches become inline-block, and related CSS was updated. A background build named \"Build H5 bundle after chart fix\" started, and the H5 build completed with EXIT=0.",
  "ranges": "13,28-77",
  "source_extraction_id": "64924b1d6520442eb69562805882b2b7",
  "version": 1,
  "memory_type": "events"
}
-->