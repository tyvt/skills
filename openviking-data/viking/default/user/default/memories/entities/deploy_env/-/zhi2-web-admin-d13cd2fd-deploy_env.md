---
decision_id: -/zhi2-web-admin-d13cd2fd-deploy_env
source_repo: 园区公共收益/zhi2-web-admin
commit_sha: d13cd2fd22404a8da2cca800083cbd2582fd6c69
created: 2026-11-17
dedup_key: deploy_env:9e783a2724889b1c
memory_type: deploy_env
---

# feat(workOrder): 迁移榆林/苏住房最新报事工单子系统到园区分支



- 从 suzhufang 最新版同步 workOrder 整套模块（alert/order/category/satisfaction/transfer/urge 等 19 文件）
- 图片统一走 resolveServerAssetUrl，适配子目录部署
- 重新落园区本地修复：
  - 6643 operatorObject 多值字典翻译（constants.js formatDictLabels + WorkOrderProgress 合并字典）
  - 5744 详情模块间距保留 12px
  - 5746 受理弹窗输入框左右间距 24px
  - 5579 任务进度空字段不再显示多余短横线
  - 5743 已由上游覆盖（受理时限必填）

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->