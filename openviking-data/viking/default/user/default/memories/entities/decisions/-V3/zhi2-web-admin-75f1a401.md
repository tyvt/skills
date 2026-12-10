---
decision_id: -V3/zhi2-web-admin-75f1a401
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 75f1a401120c75c2ab68acc3792b5442067f11bc
created: 2026-11-02
dedup_key: 0f2dbf392a92c164
---

# fix(tool): 修复流程定义详情页 BPMN 图画布空白 (BpmnJS is not defined)



Process/index.vue 依赖副作用导入 ./bpmn-js.min.js 隐式挂全局 BpmnJS，
Vite 构建时 UMD 走 module.exports 分支不写 globalThis.BpmnJS，导致
mounted 抛 ReferenceError，modeler 未初始化、画布空白。改为显式默认
导入 import BpmnJS from './bpmn-js.min.js'，不再依赖隐式全局。

禅道 Bug #6006

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->