---
decision_id: -G/zhi2-web-admin-ecf0afcf
source_repo: 苏住房G/zhi2-web-admin
commit_sha: ecf0afcf506db2a4877900d5d09d34b126b8e0d3
created: 2026-10-27
dedup_key: 04756a92616bd275
---

# bug 5759 【苏住房本地测试环境】共有资金-其他租赁合同，业务状态选择审核中筛选出了已备案的数据



资源类型三个备案列表页（广告位/公共场地/其他资源）在 getPageQueryParams 中
把 bizState 硬编码为 '2'（已备案），导致用户在下拉框选择审核中后，
查询参数在提交前被覆盖，恒查已备案数据。

- 移除三处 bizState = '2' 硬编码，业务状态改为尊重用户筛选
- 业务状态筛选字段去掉 visible: !this.isShow，三个页面统一显示
- 业务状态字典由 BIZ_STATE 改为 biz_state，避免部分环境 1/2 文案与后端编码颠倒

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->