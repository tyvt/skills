---
decision_id: -V3/zhi2-web-admin-bd4c83f6-bug_root_cause
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: bd4c83f66d4d96ae0a8c56b755bdcffd3938fc94
created: 2026-10-28
dedup_key: bug_root_cause:f59aff207257e367
memory_type: bug_root_cause
changed_files: .../certificate/appendixBusCode.js,.../certificate/appendixStateFlow.js,.../certificate/conLandLic/changeDetail.vue,.../certificate/conLandLic/detail.vue,.../certificate/consLic/changeDetail.vue,.../certificate/consLic/detail.vue,.../certificate/planLic/changeDetail.vue,.../certificate/planLic/detail.vue,.../certificate/stateLandLic/changeDetail.vue,.../certificate/stateLandLic/detail.vue
---

# ﻿feat(certificate): 四证要件上传统一为要件包宫格并修正 busCode 解析



问题：建设用地规划许可证要件上传在新增/变更/列表入口显示「暂无附件」，
另三证（不动产权证书、建设工程规划许可证、建筑工程施工许可证）
正证仍用单文件上传、变更页无要件面板，四证行为不一致。

根因：要件区 busCode 仅从路由 meta.busCode 取，而新增、变更、
列表直达详情等入口没有该 meta，导致要件清单拉不到而降级为空态。

改造：
- 新增 appendixBusCode.js：busCode 按 meta -> 路由名/路径命中证书名 ->
  业务名精确/最长前缀兜底解析，变更包优先于正证包；统一可操作态判定
- 新增 appendixStateFlow.js：新增态注入 attachGroupId，保存时回传后端回挂附件
- 八页（四证正证 + 变更）统一为 AppendixPackageSection + requirement-grid
- busId：有主键用主键，新增态用 attachGroupId
- 保存前统一走 beforeSaveHook -> checkRequiredAppendix 校验必传要件
- 移除证书目录内遗留的 zs-file-upload 单文件上传

影响范围：仅证书管理目录，未改动公共组件附件栈

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->