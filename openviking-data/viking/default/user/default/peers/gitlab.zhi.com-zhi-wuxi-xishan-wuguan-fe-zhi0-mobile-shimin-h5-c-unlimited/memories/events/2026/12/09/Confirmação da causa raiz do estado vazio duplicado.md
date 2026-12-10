# Confirmação da causa raiz do estado vazio duplicado（记录）
Em 2026-12-09, foi confirmado que `CardList.vue:8` renderiza internamente um `ZsEmpty`, enquanto `DecisionResult.vue:17` e páginas semelhantes adicionam outro fora do componente; com listas vazias, dois estados “sem dados” (“暂无数据”) aparecem juntos. A captura correspondia à página common, e a repetição também foi encontrada nas versões optional e sort. As rotas em `pages_owner` e `pages_ownerV2` foram verificadas.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 根因已定位清楚：`CardList.vue:8` 组件内部自带一个 `ZsEmpty` 空状态，而 `DecisionResult.vue:17` 在它外面又放了一个，列表为空时两者同时渲染，于是出现两个「暂无数据」。截图对应的是普通（common）决策结果页，同样的重复写法在「非遂住房」版和「多选决策」版也存在。

我先看下计划目录和模板，再走计划审批流程。
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 根因已明确：`CardList.vue:8` 内部自带 `ZsEmpty`，决策结果页又在外部重复放了一个，列表为空时两个同时显示。我先确认完整的影响范围和计划模板格式。
...
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\common\DecisionResult.vue:17 |         <ZsEmpty v-show="!list || !list.length" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\common\DecisionResult.vue:18 |         <CardList :list="list" @click="clickCard" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\index.vue:4 |     <ZsEmpty v-show="!list || !list.length" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\DecisionRecord.vue:3 |     <CardList :list="list">
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\DecisionRecord.vue:7 |     </CardList>
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\DecisionResult.vue:21 |         <ZsEmpty v-show="!list || !list.length" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\DecisionResult.vue:22 |         <CardList :list="list" is-link @click="(item) => goDetail(item)" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\detail.vue:3 |     <CardList :list="list">
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\detail.vue:7 |     </CardList>
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\detail.vue:8 |     <ZsEmpty v-show="!list || !list.length" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\sort\DecisionRecord.vue:11 |       <ZsEmpty v-show="!list || !list.length" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\sort\DecisionResult.vue:17 |         <ZsEmpty v-show="!list || !list.length" />
D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\sort\DecisionResult.vue:18 |         <CardList :list="list" is-link @click="clickItem" />
[Notice: 13 items displayed; complete=true; TruncatedBy: none; nextOffset=13; omitted=0; total=13; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 根因清晰：`CardList.vue:8` 组件内部已渲染 `ZsEmpty`，若干决策结果页又在外部重复放了一个，列表为空时两个「暂无数据」同时出现。截图是 common 决策结果页（label 逐字匹配）。

我再确认几项事实：页面注册情况（V2/旧版）、`detail.vue` 结构、以及部署环境（修复后验证要用）。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
=== FILE: D:\repository\无锡锡山业主决策H5\src\pages_owner\decision\optional\detail.vue (Lines 1-30 of 58) ===
[Notice: revision=22d82c0d2bcff913178c79b213f5268d1955ee2c466864a733eace4f907c5ab2; bytes=1229.]
1 | <template>
2 |   <div class="record-page">
3 |     <CardList :list="list">
4 |       <template #title>
5 |         <div class="card-title">决策内容</div>
6 |       </template>
7 |     </CardList>
8 |     <ZsEmpty v-show="!list || !list.length" />
9 |   </div>
10 | </template>
11 |
12 | <script setup>
13 | import { ref } from 'vue'
14 | import { AppDecision } from '@/apiV1/auth'
15 | import { onShow, onLoad } from '@dcloudio/uni-app'
16 | import voteStore from '@/store/vote'
17 |
18 | const list = ref([])
19 | const recordId = ref('')
20 |
21 | onLoad((options) => {
22 |   recordId.value = options.recordId
23 | })
24 | const getList = () => {
25 |   AppDecision({ ownerVoteCode: voteStore.decision.ownerVoteCode, ownerVoteOpinCode: voteStore.decision.ownerVoteOpinCode }).then(({ rows }) => {
26 |     list.value = rows.map(
27 |       (item) => {
28 |         return {
29 |           ...item,
30 |           label: item.optionName,
[Notice: 30 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=31; omitted=28; matched=58; failed=0.]
...
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 我需要确认页面路由注册（用户实际访问 V2 还是旧版），以确定修复范围。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom=D:\repository\无锡锡山业主决策H5; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=31; matchedTotal=31.]
D:\repository\无锡锡山业主决策H5\src\pages.json:118 | \t\t\t"root": "pages_owner",
D:\repository\无锡锡山业主决策H5\src\pages.json:121 | \t\t\t\t\t"path": "decision/index",
D:\repository\无锡锡山业主决策H5\src\pages.json:127 | \t\t\t\t\t"path": "decision/detail",
D:\repository\无锡锡山业主决策H5\src\pages.json:134 | \t\t\t\t\t"path": "decision/needToKnow",
D:\repository\无锡锡山业主决策H5\src\pages.json:140 | \t\t\t\t\t"path": "decision/form",
D:\repository\无锡锡山业主决策H5\src\pages.json:146 | \t\t\t\t\t"path": "decision/common/DecisionResult",
D:\repository\无锡锡山业主决策H5\src\pages.json:152 | \t\t\t\t\t"path": "decision/common/ResultStatistics",
D:\repository\无锡锡山业主决策H5\src\pages.json:158 | \t\t\t\t\t"path": "decision/optional/DecisionResult",
D:\repository\无锡锡山业主决策H5\src\pages.json:164 | \t\t\t\t\t"path": "decision/common/DecisionRecord",
D:\repository\无锡锡山业主决策H5\src\pages.json:170 | \t\t\t\t\t"path": "decision/optional/DecisionRecord",
D:\repository\无锡锡山业主决策H5\src\pages.json:176 | \t\t\t\t\t"path": "decision/optional/detail",
D:\repository\无锡锡山业主决策H5\src\pages.json:182 | \t\t\t\t\t"path": "decision/optional/ResultStatistics",
D:\repository\无锡锡山业主决策H5\src\pages.json:188 | \t\t\t\t\t"path": "decision/sort/DecisionResult",
D:\repository\无锡锡山业主决策H5\src\pages.json:194 | \t\t\t\t\t"path": "decision/sort/DecisionRecord",
D:\repository\无锡锡山业主决策H5\src\pages.json:200 | \t\t\t\t\t"path": "decision/sort/ResultStatistics",
D:\repository\无锡锡山业主决策H5\src\pages.json:227 | \t\t\t"root": "pages_ownerV2",
D:\repository\无锡锡山业主决策H5\src\pages.json:230 | \t\t\t\t\t"path": "decision/index",
D:\repository\无锡锡山业主决策H5\src\pages.json:236 | \t\t\t\t\t"path": "decision/detail",
D:\repository\无锡锡山业主决策H5\src\pages.json:243 | \t\t\t\t\t"path": "decision/needToKnow",
D:\repository\无锡锡山业主决策H5\src\pages.json:249 | \t\t\t\t\t"path": "decision/form",
D:\repository\无锡锡山业主决策H5\src\pages.json:255 | \t\t\t\t\t"path": "decision/common/DecisionResult",
D:\repository\无锡锡山业主决策H5\src\pages.json:261 | \t\t\t\t\t"path": "decision/common/ResultStatistics",
D:\repository\无锡锡山业主决策H5\src\pages.json:267 | \t\t\t\t\t"path": "decision/optional/DecisionResult",
D:\repository\无锡锡山业主决策H5\src\pages.json:273 | \t\t\t\t\t"path": "decision/common/DecisionRecord",
D:\repository\无锡锡山业主决策H5\src\pages.json:279 | \t\t\t\t\t"path": "decision/optional/DecisionRecord",
D:\repository\无锡锡山业主决策H5\src\pages.json:285 | \t\t\t\t\t"path": "decision/optional/detail",
D:\repository\无锡锡山业主决策H5\src\pages.json:291 | \t\t\t\t\t"path": "decision/optional/ResultStatistics",
D:\repository\无锡锡山业主决策H5\src\pages.json:297 | \t\t\t\t\t"path": "decision/sort/DecisionResult",
D:\repository\无锡锡山业主决策H5\src\pages.json:303 | \t\t\t\t\t"path": "decision/sort/DecisionRecord",
D:\repository\无锡锡山业主决策H5\src\pages.json:309 | \t\t\t\t\t"path": "decision/sort/ResultStatistics",
D:\repository\无锡锡山业主决策H5\src\pages.json:357 | \t\t\t\t  "path": "elect/DecisionResult",
[Notice: 31 items displayed; complete=true; TruncatedBy: none; nextOffset=31; omitted=0; total=31; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 根因已确认，不再扩大探索。我现在写计划并送审。

<!-- MEMORY_FIELDS
{
  "event_name": "Confirmação da causa raiz do estado vazio duplicado",
  "goal": "Diagnosticar estado vazio duplicado",
  "summary": "Em 2026-12-09, foi confirmado que `CardList.vue:8` renderiza internamente um `ZsEmpty`, enquanto `DecisionResult.vue:17` e páginas semelhantes adicionam outro fora do componente; com listas vazias, dois estados “sem dados” (“暂无数据”) aparecem juntos. A captura correspondia à página common, e a repetição também foi encontrada nas versões optional e sort. As rotas em `pages_owner` e `pages_ownerV2` foram verificadas.",
  "ranges": "0,55,68-80,81,82-92,114-139,140",
  "source_extraction_id": "b7844545b09f46bb80403eb784813ba8",
  "version": 1,
  "memory_type": "events"
}
-->