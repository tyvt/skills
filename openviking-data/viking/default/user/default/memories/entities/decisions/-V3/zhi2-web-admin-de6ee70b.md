---
decision_id: -V3/zhi2-web-admin-de6ee70b
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: de6ee70bb82a254c75c27c25b81196efe9533451
created: 2026-11-04
dedup_key: 065dad218923270f
---

# fix(bug6180): 业务状态数字转中文 & 预售许可按钮显隐与提交后刷新



1) 预售资金银行监管各模块“业务状态”显示数字：
- zs-table-column 的 bizStateColumnOptions 兜底改用 getGlobalBizStateOptions()
  (响应式读取全局 biz_state 字典)，不再依赖非响应式的全局 mixin data 快照
  this.bizStateOptions，避免字典晚于组件就绪时永久为空、码值显示为数字。
- utils/dict.js getDicts 空结果不再写入缓存，避免首次空响应把整个会话字典
  钉成空数组；同时对 res 做空安全处理。

2) 预售许可申请(bug6180 第二类)：
- 编辑态(列表点编辑)隐藏“电子签/提交”按钮：showSignButton/showSubmitButton
  由 formMode !== 'add' 收敛为 formMode === 'view'。
- 保存成功后切查看态：editCallback 刷新详情后 changeFormState('view')，
  避免“保存后保存按钮还在”。
- 提交后刷新：查看态提交时路由不变、formMode watch 不触发，改为提交成功后
  显式 await refreshDetailSnapshot() 再切 view，确保 bizState 与按钮更新。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->