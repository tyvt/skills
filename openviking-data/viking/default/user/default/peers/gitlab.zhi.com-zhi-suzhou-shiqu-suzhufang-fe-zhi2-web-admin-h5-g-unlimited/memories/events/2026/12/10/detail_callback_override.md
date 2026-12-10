# Summary
On 2026-12-10, while investigating the missing visit API calls, the assistant found the likely cause: the components, problem, and video detail pages each define their own detailCallback, overriding visitLogMixin's detailCallback that calls getVisitCount and recordVisit. The user supplied visitLogMixin.js and those detail pages for inspection.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: <path>D:\repository\苏住房G\zhi2-web-admin\src\mixins\visitLogMixin.js</path>
<type>file</type>
<content>
1: import form from '@/mixins/form.js'
2: import { recordVisit, getVisitCount } from '@/api/article/visitLog'
3: import { isPublished } from '@/views/article/components/visitBizType'
4:
5: /**
6:  * 学习园地阅读统计埋点 mixin（只在详情查看态触发）
7:  * - 子类需提供 computed visitBizType（后端 bizType），主键取 form[primaryKey]
8:  * - 已发布才 record；count 在查看态读取（未发布展示 0）
9:  * - 全程 try-catch 降级，不阻塞详情展示
10:  */
11: export default {
12:   data() {
13:     return {
14:       visitPv: 0,
15:       visitUv: 0
16:     }
17:   },
18:   computed: {
19:     visitBizId() {
20:       return this.form ? this.form[this.primaryKey] : null
21:     }
22:   },
23:   methods: {
24:     // 覆盖 form.js 的详情回调：先完成原表单回填，再埋点/读数
25:     detailCallback(response) {
26:       form.methods.detailCallback.call(this, response)
27:       this.syncVisitStat()
28:     },
29:     syncVisitStat() {
30:       if (this.formMode !== 'view') return
31:       const bizType = this.visitBizType
32:       const bizId = this.visitBizId
33:       if (bizType == null || bizId == null) return
34:
35:       const refresh = () => getVisitCount(bizType, bizId)
36:         .then((res) => {
37:           const data = (res && res.data) ? res.data : {}
38:           this.visitPv = data.pv || 0
39:           this.visitUv = data.uv || 0
40:         })
41:         .catch(() => {})
42:
43:       refresh()
44:       if (isPublished(this.form.publishState)) {
45:         recordVisit(bizType, bizId).then(refresh).catch(() => {})
46:       }
47:     }
48:   }
49: }

(End of file - total 49 lines)
</content>
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Let me examine the three detail pages to see how the mixin is wired and whether `detailCallback` actually fires.
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: ========== components\detail.vue ==========
   6:         <DetailTemplate v-if="formMode == 'view'" :data="contentInfo">
  87:             <el-col v-if="formMode == 'view'">
  92:             <el-col v-if="formMode == 'view'">
  97:             <el-col v-if="formMode == 'view'">
 106:     <operation-btn-group :moduleName="moduleName" :businessName="businessName" :form="form" :primaryKey="primaryKey"
 107:                          :biz-state="form.bizState" @save="submitForm" @update="getDetail">
 111: <script>import detailMixins from '@/mixins/detailMixins'
 112: import visitLogMixin from '@/mixins/visitLogMixin'
 115: import { toBizType } from './visitBizType'
 122:   mixins: [detailMixins, visitLogMixin],
 131:       primaryKey: 'richTextId',
 177:     visitBizType() {
 247:         visible: this.formMode == 'view'
 260:         visible: this.formMode == 'view'
 272:         visible: this.formMode == 'view'
 298:         visible: this.formMode == 'view'
 310:         visible: this.formMode == 'view'
 413:     initDict() {
 440:     detailCallback(response) {
 457:         .then(() => this.getDetail())
========== problem\detail.vue ==========
   6:         <DetailTemplate v-if="formMode == 'view'" :data="contentInfo">
  53:                   <el-tag :key="tag" v-for="tag in form.keyWordList" :closeable="formMode != 'view'" size="medium"
  65:                   <zs-button v-if="!inputVisible && form.keyWordList.length < 5 && formMode != 'view'"
  96:             <el-col v-if="formMode == 'view'">
 101:             <el-col v-if="formMode == 'view'">
 106:             <el-col v-if="formMode == 'view'">
 116:     <operation-btn-group :moduleName="moduleName" :businessName="businessName" :form="form" :primaryKey="primaryKey"
 117:                          :biz-state="form.bizState" @save="submitForm" @update="getDetail">
 121: <script>import detailMixins from '@/mixins/detailMixins'
 122: import visitLogMixin from '@/mixins/visitLogMixin'
 130:   mixins: [detailMixins, visitLogMixin],
 133:       primaryKey: 'problemId',
 177:     visitBizType() {
 241:         visible: this.formMode == 'view'
 254:         visible: this.formMode == 'view'
 266:         visible: this.formMode == 'view'
 291:         visible: this.formMode == 'view'
 303:         visible: this.formMode == 'view'
 373:     initDict() {
 416:     detailCallback(response) {
 428:         .then(() => this.getDetail())
========== video\detail.vue ==========
   6:         <DetailTemplate v-if="formMode == 'view'" :data="contentInfo">
  57:             <el-col v-if="formMode == 'view'">
  62:             <el-col v-if="formMode == 'view'">
  67:             <el-col v-if="formMode == 'view'">
  72:             <el-col v-if="formMode == 'view'">
  77:             <el-col v-if="formMode == 'view'">
  86:     <operation-btn-group :moduleName="moduleName" :businessName="businessName" :form="form" :primaryKey="primaryKey"
  87:                          :biz-state="form.bizState" @save="submitForm" @update="getDetail">
  91: <script>import detailMixins fro
[token-guard] 结果已截断；logRef=2912194daea34c94b2ec876b55ab8a43，用 p0_log_read 窄读（2000字符/40行）。
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: Found the likely root cause: each page defines its **own** `detailCallback`, which in Vue overrides the mixin's method. Let me read those implementations and the `detailMixins` contract.

<!-- MEMORY_FIELDS
{
  "event_name": "detail_callback_override",
  "goal": "Identify visit API root cause",
  "summary": "On 2026-12-10, while investigating the missing visit API calls, the assistant found the likely cause: the components, problem, and video detail pages each define their own detailCallback, overriding visitLogMixin's detailCallback that calls getVisitCount and recordVisit. The user supplied visitLogMixin.js and those detail pages for inspection.",
  "ranges": "93-132",
  "source_extraction_id": "216762b19a1d4d21ad7ed967d1e7c05a",
  "version": 1,
  "memory_type": "events"
}
-->