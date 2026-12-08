# Summary
On 2026-12-07, the Su Housing G fund audit page at the local route rendered blank while API and chunk requests succeeded, and Vue repeatedly threw TypeError: t.getSortOrder is not a function. Source checks established that the inline template calls undefined getSortOrder and handleRemoteSort while the component only uses listMixins, remoteSort columns are enabled, and queryParams lacks orderBy and sort.
# 2026-12-07 (Monday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...[error] {stack: "TypeError: t.getSortOrder is not a function
    at…p://localhost:8167/assets/js/vue.min.js:6:107397)", message: "t.getSortOrder is not a function"}
[error] {stack: "TypeError: t.getSortOrder is not a function
    at…tp://localhost:8167/assets/js/vue.min.js:6:22707)", message: "t.getSortOrder is not a function"}
[error] {stack: "TypeError: t.getSortOrder is not a function
    at…tp://localhost:8167/assets/js/vue.min.js:6:22707)", message: "t.getSortOrder is not a function"}
[error] {stack: "TypeError: t.getSortOrder is not a function
    at…tp://localhost:8167/assets/js/vue.min.js:6:22707)", message: "t.getSortOrder is not a function"}
[error] {stack: "TypeError: t.getSortOrder is not a function
    at…tp://localhost:8167/assets/js/vue.min.js:6:22707)", message: "t.getSortOrder is not a function"}
[error] {stack: "TypeError: t.getSortOrder is not a function
    at…tp://localhost:8167/assets/js/vue.min.js:6:22707)", message: "t.getSortOrder is not a function"}
[error] {stack: "TypeError: t.getSortOrder is not a function
    at…tp://localhost:8167/assets/js/vue.min.js:6:22707)", message: "t.getSortOrder is not a function"}
[error] {stack: "Error: There are no steps defined to iterate
    a…tp://localhost:8167/assets/js/vue.min.js:6:22707)", message: "There are no steps defined to iterate"}
===NETWORK last 12===
[33296.2609] GET http://localhost:8167/api/v2.0/article/richText/page?pageNum=1&pageSize=7&publishState=1&parentDeptId=494439248&type=1 (XHR) 200
[33296.2780] GET http://localhost:8167/assets/index-C7f2zCe3.js (Script) 200
[33296.2781] GET http://localhost:8167/assets/listMixins-D2iQFAeu.js (Script) 200
[33296.2782] GET http://localhost:8167/assets/index-C-3BoqND.js (Script) 200
[33296.2783] GET http://localhost:8167/assets/ListTemplate-T2rBEMOm.js (Script) 200
[33296.2784] GET http://localhost:8167/assets/ParentView-CMGXMGt4.js (Script) 200
[33296.2785] GET http://localhost:8167/version.json?t=1796613169782 (Fetch) 200
[33296.2786] GET http://localhost:8167/assets/index-DbMcTm5A.js (Script) 200
[33296.2787] GET http://localhost:8167/assets/index-Wo7J6Wek.css (Stylesheet) 200
[33296.2788] GET http://localhost:8167/api/v2.0/system/dictData/listByType/contract_cost_type (XHR) 200
[33296.2789] GET http://localhost:8167/api/v2.0/system/dictData/listByType/fund_declare_audit_state (XHR) 200
[33296.2790] GET http://localhost:8167/api/v2.0/maintenance/fundDeclare/approval/page?pageNum=1&pageSize=10 (XHR) 200

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: **Root cause found with runtime evidence**: the console shows repeated `TypeError: t.getSortOrder is not a function`. The component loads (chunk `index-C7f2zCe3.js` 200, API `fundDeclare/approval/page` 200) but Vue's render throws, producing the blank page. Let me confirm the source-level cause with targeted greps.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ...scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=4; matchedTotal=4.]
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:22 |         <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:30 | import listMixins from '@/mixins/listMixins'
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:31 | import template from '@/mixins/ListTemplate.js'
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:47 |   mixins: [listMixins],
[Notice: 4 items displayed; complete=true; TruncatedBy: none; nextOffset=4; omitted=0; total=4; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: The template calls `getSortOrder`/`handleRemoteSort` (line 22), but `mixins: [listMixins]` (line 47) only — the imported `template` from `ListTemplate.js` (line 31) is never registered. Let me verify where these methods are actually defined.
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房G; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=1; skippedFiles=0; skipReasons={}; matchedObserved=4; matchedTotal=4.]
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:22 |         <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:55 |   data() {
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:78 |   computed: {
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:220 |   methods: {
[Notice: 4 items displayed; complete=true; TruncatedBy: none; nextOffset=4; omitted=0; total=4; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: `getSortOrder` and `handleRemoteSort` are referenced **only** in the template (line 22) and never defined anywhere. Let me read the template and methods to understand the intended fix pattern.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房G; cwdSource=workingDirectory.]
=== FILE: D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue (Lines 1-55 of 258) ===
[Notice: revision=1d65db401e91be5f0057f6be5fc83da6b31be2e46314e4d625a7d8b8817dc11e; bytes=7698.]
1 | <template>
2 |   <div class="list-container">
3 |     <zs-search-form :formItems="formItems" :queryParams="queryParams" @query="handleQuery" @reset="resetQuery"></zs-search-form>
4 |     <div class="list-card">
5 |       <ListOperationButtonContainer>
6 |         <zs-button v-for="(button, index) in operationButtons" :key="index" v-bind="button.attrs" v-on="button.listeners">
7 |           {{
8 |             button.label
9 |           }}
10 |         </zs-button>
11 |       </ListOperationButtonContainer>
12 |       <zs-table
13 |         ref="table"
14 |         :data="tableData"
15 |         :row-key="primaryKey"
16 |         @selection-change="handleSelectionChange"
17 |         :summary-method="showMethod"
18 |         :show-summary="showSummary"
19 |         v-loading="loading"
20 |         :border="border">
21 |         <zs-table-column type="index" label="序号"/>
22 |         <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
23 |         <zs-operate-column :moduleName="moduleName" :businessName="businessName" :buttons="buttons" />
24 |       </zs-table>
25 |       <zs-pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />
26 |     </div>
27 |   </div>
28 | </template>
29 | <script>
30 | import listMixins from '@/mixins/listMixins'
31 | import template from '@/mixins/ListTemplate.js'
32 |
33 | const SUMMARY_AMOUNT_PROPS = ['totalAmountY', 'declareAmount']
34 |
35 | const AUDIT_STATE_LABEL_COLORS = Object.freeze({
36 |   未指派: '#DDB612',
37 |   待受理: '#1677FF',
38 |   待初审: '#FA8C16',
39 |   已初审: '#19CEAB',
40 |   复审中: '#BF6FEF',
41 |   已备案: '#52C41A'
42 | })
43 |
44 | export default {
45 |   template: template,
46 |   name: 'FundDeclare',
47 |   mixins: [listMixins],
48 |   components: {},
49 |   props: {
50 |     fundType: {
51 |       type: String,
52 |       default: ''
53 |     }
54 |   },
55 |   data() {
[Notice: 55 items displayed; complete=false; TruncatedBy: worker-limit; nextOffset=56; omitted=203; matched=258; failed=0.]
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
===ListTemplate.js head===
export default `
  <div class="list-container">
    <zs-search-form :formItems="formItems" :queryParams="queryParams" @query="handleQuery" @reset="resetQuery"></zs-search-form>
    <div class="list-card">
      <ListOperationButtonContainer :listName="listName" :showListName="showListName"><zs-button v-for="(button, index) in operationButtons" :key="index" v-bind="button.attrs" v-on="button.listeners">{{ button.label }}</zs-button></ListOperationButtonContainer>
      <zs-table ref="table" :key="tableColumnsKey" :data="tableData" :row-key="primaryKey" @selection-change="handleSelectionChange" :summary-method="showMethod" :show-summary="showSummary" v-loading="loading" :border="border" :row-style="tableRowStyle" :bottom-summary-items="summaryItems" :bottom-summary-variant="bottomSummaryVariant">
        <zs-select-column v-if="selectable" :selectable="isSelectable" />
        <zs-table-column type="index" label="序号" />
        <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" />
        <zs-operate-column :moduleName="moduleName" :businessName="businessName" :buttons="buttons" />
      </zs-table>
      <zs-pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />
    </div>
  </div>
`
===sibling fundDeclare methods===
zhi2-web-admin/src/views/maintenance/fundAudit/index.vue:22:        <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
zhi2-web-admin/src/views/maintenance/final/index.vue:9:        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
zhi2-web-admin/src/views/maintenance/dispatch/index.vue:21:          :sort-order="column.remoteSort ? getSortOrder(column.prop) : null"
zhi2-web-admin/src/views/maintenance/dispatch/index.vue:22:          :on-sort="handleRemoteSort">
zhi2-web-admin/src/views/maintenance/budget/index.vue:8:        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: The shared `ListTemplate.js` doesn't have those sort bindings — but the SFC inline `<template>` does. In Vue 2 the compiled inline template wins over the `template` option, so line 22 is what renders. Let me find where sibling components define these methods.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房G; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=2785; skippedFiles=2472; skipReasons={"pattern":2472}; matchedObserved=0; matchedTotal=0.]
[Notice: 0 items displayed; complete=true; TruncatedBy: none; nextOffset=0; omitted=0; total=0; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: `getSortOrder`/`handleRemoteSort` are defined **nowhere** in the entire `src`. Let me check how siblings (budget/final) that use the same template line handle it — maybe they have a mixin that fundAudit dropped.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
=== budget ===
8:        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
17:import listMixins from '@/mixins/listMixins'
25:  mixins: [listMixins],
=== final ===
9:        <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
18:import listMixins from '@/mixins/listMixins'
28:  mixins: [listMixins],
=== dispatch ===
21:          :sort-order="column.remoteSort ? getSortOrder(column.prop) : null"
46:import listMixins from '@/mixins/listMixins'
75:  mixins: [listMixins],
264:    // 详情路由不是 listMixins 默认的 `${列表路径}/${id}` → 必须覆写
=== zs-table-column sortOrder source ===
zhi2-web-admin/src/components/zs-table-column/zs-table-column.vue:198:      return this.$attrs.sortOrder ?? this.$attrs['sort-order'] ?? null
zhi2-web-admin/src/components/zs-table-column/zs-table-column.vue:225:      delete props.sortOrder
zhi2-web-admin/src/components/zs-table-column/zs-table-column.vue:228:      delete props['on-sort']
zhi2-web-admin/src/components/zs-table-column/zs-table-column.vue:508:      const handler = this.$attrs.onSort || this.$attrs['on-sort']

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: All siblings use the same pattern with only `listMixins`. Let me search the whole `src` (including `.vue`) for where these methods might be globally defined or injected.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房G; cwdSource=workingDirectory.]
changed=0
[Notice: scanComplete=false; pageComplete=true; scannedFiles=2785; skippedFiles=195; skipReasons={"invalid-encoding":195}; matchedObserved=16.]
Next: Narrow path to a smaller readable subdirectory and start a fresh query. Check skipReasons for exclusions and scan gaps. No stable continuation is available for an incomplete traversal.
D:\repository\苏住房G\zhi2-web-admin\src\components\zs-table-column\zs-table-column.vue:14 |               @click.stop="handleRemoteSort('asc')"/>
D:\repository\苏住房G\zhi2-web-admin\src\components\zs-table-column\zs-table-column.vue:18 |               @click.stop="handleRemoteSort('desc')"/>
D:\repository\苏住房G\zhi2-web-admin\src\components\zs-table-column\zs-table-column.vue:507 |     handleRemoteSort(sort) {
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubBankAccountBalance\index.vue:137 |     getSortOrder(field) {
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubBankAccountBalance\index.vue:140 |     handleRemoteSort(orderBy, sort) {
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubRegulatoryAccount\components\BankAccountTable.vue:23 |           :sort-order="getSortOrder('bankAccountBalance')"
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubRegulatoryAccount\components\BankAccountTable.vue:24 |           :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubRegulatoryAccount\components\BankAccountTable.vue:29 |           :sort-order="getSortOrder('queryTime')"
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubRegulatoryAccount\components\BankAccountTable.vue:30 |           :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubRegulatoryAccount\components\BankAccountTable.vue:109 |     getSortOrder(field) {
D:\repository\苏住房G\zhi2-web-admin\src\views\benefit\pubRegulatoryAccount\components\BankAccountTable.vue:112 |     handleRemoteSort(orderBy, sort) {
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\budget\index.vue:8 |         <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\dispatch\index.vue:21 |           :sort-order="column.remoteSort ? getSortOrder(column.prop) : null"
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\dispatch\index.vue:22 |           :on-sort="handleRemoteSort">
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\final\index.vue:9 |         <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:22 |         <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
[Notice: 16 items displayed; complete=false; TruncatedBy: none; nextOffset=16; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: I have definitive runtime evidence. Let me nail down the precise fix by checking the working reference implementation and fundAudit's column config.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
=== benefit reference impl ===
      this.getList()
    }, 500),
    initDict() {
      this.getDicts('ACCOUNT_STATUS').then((response) => {
        this.accountStatusOptions = response.data
      })
    },
    getSortOrder(field) {
      return this.queryParams.orderBy === field ? this.queryParams.sort : null
    },
    handleRemoteSort(orderBy, sort) {
      this.queryParams.orderBy = orderBy
      this.queryParams.sort = sort
      this.queryParams.pageNum = 1
      this.getList()
    },
    getList: debounce(function () {
      if (this.$store.getters.isBTerminalPractitioner) {
        this.queryParams.projectId = this.$store.getters.currentProjectId
      }
      request({
=== fundAudit displayColumns/remoteSort ===
22:        <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
149:          prop: 'sortName'
160:          remoteSort: true
168:          remoteSort: true
176:          remoteSort: true
183:          remoteSort: true
191:          remoteSort: true
=== listMixins sortOrder? ===

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: **Definitive root cause established** with runtime evidence. Before deciding the fix, let me verify two things: whether fundAudit's `queryParams` has `orderBy`/`sort` (determines "add methods" vs "remove bindings"), and why siblings don't crash.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
=== fundAudit queryParams ===
  data() {
    return {
      border: true,
      primaryKey: 'id',
      moduleName: 'maintenance',
      businessName: 'fundDeclare',
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        keyWord: undefined,
        costType: undefined,
        signStateDate: undefined,
        signEndDate: undefined,
        signDate: undefined,
        bizState: undefined,
        auditState: undefined
      },
      showSummary: true,
      costTypeOptions: [],
      auditStateOptions: [],
      deleteType: 'v2'
    }
  },
  computed: {
=== siblings remoteSort count ===
budget: 0
final: 8
dispatch: 4

[exit code: 0]
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: I have the definitive root cause. Let me do one final targeted check on how sibling components that also use `remoteSort` avoid the crash — this determines the correct fix direction.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom=D:\repository\苏住房G; cwdSource=workingDirectory.]
[Notice: scanComplete=true; pageComplete=true; scannedFiles=327; skippedFiles=19; skipReasons={"pattern":19}; matchedObserved=7; matchedTotal=7.]
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\budget\index.vue:8 |         <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\dispatch\components\SurveyorAssignDialog.vue:146 |      * ⚠️ 排序别用 `orderByColumn` / `isAsc`（RuYi 分页参数，后端会拼成 `ORDER BY 列名`，
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\dispatch\index.vue:21 |           :sort-order="column.remoteSort ? getSortOrder(column.prop) : null"
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\dispatch\index.vue:22 |           :on-sort="handleRemoteSort">
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\final\index.vue:9 |         <zs-table-column v-for="column in displayColumns" :key="column.prop" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\fundAudit\index.vue:22 |         <zs-table-column v-for="column in displayColumns" :key="(column.prop || '') + '-' + (column.label || '')" v-bind="column" :sort-order="column.remoteSort ? getSortOrder(column.prop) : null" :on-sort="handleRemoteSort"/>
D:\repository\苏住房G\zhi2-web-admin\src\views\maintenance\maintenanceProject\index.vue:198 |       const { pageNum, pageSize, orderByColumn, isAsc, ...filters } = params
[Notice: 7 items displayed; complete=true; TruncatedBy: none; nextOffset=7; omitted=0; total=7; failed=0.]
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Investigation complete. Let me clean up the process artifacts in TEMP.

<!-- MEMORY_FIELDS
{
  "event_name": "fund_sort_diagnosis",
  "goal": "Diagnose blank fund audit page",
  "summary": "On 2026-12-07, the Su Housing G fund audit page at the local route rendered blank while API and chunk requests succeeded, and Vue repeatedly threw TypeError: t.getSortOrder is not a function. Source checks established that the inline template calls undefined getSortOrder and handleRemoteSort while the component only uses listMixins, remoteSort columns are enabled, and queryParams lacks orderBy and sort.",
  "ranges": "14-34,36-43,47-54,55-73,75-92,93-107,108-143,144-149,154-169",
  "source_extraction_id": "344dca4aeaeb47ad830a5a8f1f0b743a",
  "version": 1,
  "memory_type": "events"
}
-->