# Correção confirmada no código-fonte（记录）
Em 2026-12-07, a leitura de `src/pages/home/index.vue` confirmou que os templates usavam `benefitTrend.months` e `repairTrend.months` e que os blocos computados convertiam `month` em rótulos como `7月`; o assistente concluiu que o código-fonte já continha a correção, mas o navegador ainda mostrava `2026-07`.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房防汛C端; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏住房防汛C端\src\pages\home\index.vue (Lines 480-499 of 894) ===
[Notice: revision=36e0f671c17187fa232298f8dd3846f028b974c9a7c0bbb3b7df6e4aa5394c5e; bytes=47839.]
480 |             <view v-else class="trend-wrap">
481 |               <view class="trend-legend">
482 |                 <text class="trend-lg"><text class="trend-swatch trend-swatch-org"></text>开户主体数</text>
483 |                 <text class="trend-lg"><text class="trend-swatch trend-swatch-acc"></text>监管账户数</text>
484 |                 <text class="trend-lg"><text class="trend-swatch trend-swatch-agr"></text>已签约专户数</text>
485 |                 <text class="trend-lg"><text class="trend-swatch trend-swatch-fund"></text>资金总额</text>
486 |               </view>
487 |               <view class="trend-chart">
488 |                 <svg class="trend-svg" viewBox="0 0 320 150" preserveAspectRatio="none">
489 |                   <g v-for="(g, gi) in benefitTrend.grids" :key="'bg' + gi">
490 |                     <line class="trend-grid" x1="34" :y1="g.y" x2="310" :y2="g.y" />
491 |                   </g>
492 |                   <rect v-for="(b, bi) in benefitTrend.bars" :key="'bb' + bi" class="trend-bar" :class="b.cls" :x="b.x" :y="b.y" :width="b.w" :height="b.h" rx="1" />
493 |                   <polyline class="trend-line trend-line-fund" :points="benefitTrend.fundPts" />
494 |                 </svg>
495 |                 <text v-for="(g, gi) in benefitTrend.grids" :key="'bgy' + gi" class="trend-axis-y" :style="{ top: (g.y / 150 * 100) + '%' }">{{ g.label }}</text>
496 |                 <text v-for="(m, mi) in benefitTrend.months" :key="'bm' + mi" class="trend-axis-x" :style="{ left: (m.x / 320 * 100) + '%' }">{{ m.label }}</text>
497 |               </view>
498 |             </view>
499 |           </template>
[Notice: 20 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=500; omitted=395; matched=894; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Line 496 uses `benefitTrend`. Let me check the repair trend section and both computed definitions.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房防汛C端; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏住房防汛C端\src\pages\home\index.vue (Lines 548-567 of 894) ===
[Notice: revision=36e0f671c17187fa232298f8dd3846f028b974c9a7c0bbb3b7df6e4aa5394c5e; bytes=47839.]
548 |                 <text class="trend-lg"><text class="trend-swatch trend-swatch-add"></text>本月新增工单</text>
549 |                 <text class="trend-lg"><text class="trend-swatch trend-swatch-done"></text>已完成工单</text>
550 |                 <text class="trend-lg"><text class="trend-swatch trend-swatch-undone"></text>未完成工单</text>
551 |               </view>
552 |               <view class="trend-chart">
553 |                 <svg class="trend-svg" viewBox="0 0 320 150" preserveAspectRatio="none">
554 |                   <g v-for="(g, gi) in repairTrend.grids" :key="'g' + gi">
555 |                     <line class="trend-grid" x1="34" :y1="g.y" x2="310" :y2="g.y" />
556 |                   </g>
557 |                   <rect v-for="(b, bi) in repairTrend.bars" :key="'b' + bi" class="trend-bar" :x="b.x" :y="b.y" :width="b.w" :height="b.h" rx="1" />
558 |                   <polyline class="trend-line trend-line-done" :points="repairTrend.donePts" />
559 |                   <polyline class="trend-line trend-line-undone" :points="repairTrend.undonePts" />
560 |                 </svg>
561 |                 <text v-for="(g, gi) in repairTrend.grids" :key="'gy' + gi" class="trend-axis-y" :style="{ top: (g.y / 150 * 100) + '%' }">{{ g.label }}</text>
562 |                 <text v-for="(m, mi) in repairTrend.months" :key="'m' + mi" class="trend-axis-x" :style="{ left: (m.x / 320 * 100) + '%' }">{{ m.label }}</text>
563 |               </view>
564 |             </view>
565 |           </template>
566 |         </view>
567 |       </view>
[Notice: 20 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=568; omitted=327; matched=894; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: The x-axis uses `repairTrend.months` (line 562), but line 255 changed `rows[].month`. Let me check how `months` is derived.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房防汛C端; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏住房防汛C端\src\pages\home\index.vue (Lines 260-289 of 894) ===
[Notice: revision=36e0f671c17187fa232298f8dd3846f028b974c9a7c0bbb3b7df6e4aa5394c5e; bytes=47839.]
260 |   if (!rows.length) return null
261 |   const maxVal = Math.max(1, ...rows.flatMap(r => [r.add, r.done, r.undone]))
262 |   const W = 320, H = 150, left = 34, right = 10, top = 12, bottom = 34
263 |   const plotW = W - left - right, plotH = H - top - bottom
264 |   const step = plotW / rows.length
265 |   const y = (v: number) => top + plotH - (v / maxVal) * plotH
266 |   const cx = (i: number) => left + step * (i + 0.5)
267 |   const barW = Math.min(18, step * 0.4)
268 |   return {
269 |     bars: rows.map((r, i) => ({ x: cx(i) - barW / 2, y: y(r.add), w: barW, h: top + plotH - y(r.add) })),
270 |     donePts: rows.map((r, i) => `${cx(i)},${y(r.done)}`).join(' '),
271 |     undonePts: rows.map((r, i) => `${cx(i)},${y(r.undone)}`).join(' '),
272 |     grids: [0, 0.5, 1].map(f => ({ y: top + plotH - f * plotH, label: fmt(Math.round(maxVal * f)) })),
273 |     months: rows.map((r, i) => ({ x: cx(i), label: r.month })),
274 |   }
275 | })
276 |
277 | /** ④ 图表趋势：消费累计口径 stats.benefit.trendList，三序列（开户主体数/监管账户数/已签约专户数）柱 + 资金总额折线，空值按 0，空数组走空态。 */
278 | const benefitTrend = computed(() => {
279 |   const rows = (stats.benefit?.trendList ?? []).filter(t => t).map(t => ({
280 |     month: String(t?.month ?? '').match(/-(\\d{1,2})$/)?.[1] ? `${Number(String(t.month).match(/-(\\d{1,2})$/)![1])}月` : String(t?.month ?? ''),
281 |     org: num(t?.orgNum) ?? 0,
282 |     acc: num(t?.accountNum) ?? 0,
283 |     agr: num(t?.agreementNum) ?? 0,
284 |     fund: num(t?.fundAmount) ?? 0,
285 |   }))
286 |   if (!rows.length) return null
287 |   const maxBar = Math.max(1, ...rows.flatMap(r => [r.org, r.acc, r.agr]))
288 |   const maxLine = Math.max(1, ...rows.map(r => r.fund))
289 |   const W = 320, H = 150, left = 34, right = 10, top = 12, bottom = 34
[Notice: 1 rendered line(s) use reversible escapes; ops_edit_file matches oldText as raw bytes first, then as this displayed form decoded.]
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=290; omitted=605; matched=894; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited]**: Both computed blocks have the fix. Browser is likely serving a stale bundle. Let me check what JS chunk the browser loaded and force a cache-busting reload.

<!-- MEMORY_FIELDS
{
  "event_name": "Correção confirmada no código-fonte",
  "goal": "confirmar correção no código",
  "summary": "Em 2026-12-07, a leitura de `src/pages/home/index.vue` confirmou que os templates usavam `benefitTrend.months` e `repairTrend.months` e que os blocos computados convertiam `month` em rótulos como `7月`; o assistente concluiu que o código-fonte já continha a correção, mas o navegador ainda mostrava `2026-07`.",
  "ranges": "98-151",
  "source_extraction_id": "64f2fb549e754d62a844f80d1427fcb7",
  "version": 1,
  "memory_type": "events"
}
-->