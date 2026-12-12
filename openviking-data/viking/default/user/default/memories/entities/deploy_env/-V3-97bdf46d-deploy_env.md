---
decision_id: -V3-97bdf46d-deploy_env
source_repo: 苏州市房地产监测V3
commit_sha: 97bdf46dd1920144fa12cfdd87180f67df2d1e80
created: 2026-10-30
dedup_key: deploy_env:b1ec817057e2e0cc
memory_type: deploy_env
---

# docs: 建立前端规范文档体系（AGENTS.md + 仓库内 skill + 新人手册）



参考苏住房分支的文档结构，按本仓库当前源码重写全部结论：

- AGENTS.md：仓库边界、技术栈基线、全局注入契约、列表/详情/接口/子表/弹窗/样式/E2E/验证共 12 类强约束、7 条禁止事项
- .agents/skills：frontend-page-guide（通用页面接入）、szfc-page-guard（本项目业务守卫 + 交付证据）
- docs/frontend：README 索引、mixins-guide（18 个 mixin 逐个章节）、components-guide（组件接线与陷阱）、page-recipes（4 个完整 SFC 范式 + 附件上传）、verification（7 条 check 脚本 + 交付矩阵）、common-errors（E-001~E-019 台账）
- 前端技术信息.md：校正 Vite 8.3.5 / vite-ng-plugin-vue2 1.0.0 / UnoCSS 66.12.0，补 Node、浏览器与部署形态
- detail-template-long-labels.md：标签宽度改为源码实际的 LABEL_CHAR_WIDTH=14 + LABEL_HORIZONTAL_PADDING=32

按源码纠正的既有说法：zs-dialog 档位实为 500/1000（非 700/1100）；构建产物输出到父仓库根 dist/；当前 lint 基线为红（3 条 check 脚本存量命中）；E2E 未设 E2E_BASE_URL 会自行拉起 dev server。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->