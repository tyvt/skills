---
decision_id: -V3/zhi2-web-admin-2727444d-bug_root_cause
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 2727444d03d6dbc2c1835c895954a1f99b247c0a
created: 2026-11-02
dedup_key: bug_root_cause:13518b02e1c385a2
memory_type: bug_root_cause
source_issue: 5988
changed_files: .../project-certificate-appendix-view.spec.js,.../components/AppendixFileThumbnail.vue,.../components/certificate/ProjectConsLicPanel.vue,.../components/certificate/ProjectPlanLicPanel.vue,.../certificate/ProjectStateLandLicPanel.vue,.../customerProject/utils/certificateAttachment.js
---

# fix(projectManagement): 项目备案证书要件上传查看态不显示已上传图片



禅道 bug 5988。查看证书弹窗的要件上传只渲染空缩略图/空上传位，不显示已上传的图片。

根因两处：
1. 面板直接 v-model=form.attachmentUrl，而附件字段在不同接口下不一致
   （详情接口给 attachmentUrl，联合证照列表行上给 appendixList/appendixUrls），
   取不到值就落到空态。
2. AppendixFileThumbnail 的 el-image 带 lazy，弹窗内未触发滚动/交叉观察时
   只渲染 100x100 灰底占位，图片始终不出现。

修复：
- 新增 utils/certificateAttachment.js，把 attachmentUrl / attachmentUrls /
  appendixUrls / appendixList 等归一化成 zs-file-upload 需要的值（只读不改写入格式）。
- 三个证书面板（不动产权 / 建设工程规划 / 建筑工程施工）改用归一化 computed。
- 缩略图去掉 lazy，缩略图数量少，直接加载。

新增 e2e/projectManagement/project-certificate-appendix-view.spec.js 回归用例。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->