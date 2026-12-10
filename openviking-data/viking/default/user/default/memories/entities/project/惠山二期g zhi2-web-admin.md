
# 惠山二期 G zhi2-web-admin
无锡惠山 2G 期（产品 2.0）是一个物业服务平台的后台前端；缺陷在禅道中跟踪并回写。

## 仓库
- GitLab 项目为 `gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited`；本地路径为 `D:\repository\惠山二期G\zhi2-web-admin`；分支为 `develop/v2.6.2-huishan`；2026-11-29T18:43:07+08:00 的验证确认了仓库/分支的一致性。
- 计划与交接文档位于 `D:\plan\惠山二期G`，包括 `.plan/task2393.md`。

## 路由与代码
- 菜单路由是动态生成的：18 条静态路由，没有停车；动态路由在 Vuex 的 `state.permission.originalRoutes` 中；点击“更多功能”未显示弹窗；收起侧边栏也未显示业务菜单。
- 车位列表组件为 `benefit/parkingSpace/index`，真实路径为 `/ShFund/xqgll/business/parking/parkingSpace`；`router.push` 被路由守卫反弹到 `#/index`，而直接打开真实 hash 路径可行；早先的 `#/benefit/parkingSpace` 是错误的。
- 资金拨付列表路径为 `/benefit/pubAllotNotice`，详情路径为 `/{id}?formMode=view`；直接进入详情会被反弹到 `#/index`；dev 的 `getRouters` 返回 500，因此使用了 dist 静态路由；dev 存在 state=0008/9999 的可撤销单据，如 `2077233286180032514`；列表接口需要 token，dev 插槽账户可用。

## 工作项
- 缺陷修复后回写禅道；已处理项包括 bug 6939（隐藏停车工具栏中的“审批”按钮）、任务 2768（维护投票 URL）以及 bug 6972（开户行必填校验，于 2026-11-25 修复/验证/提交）。
- bug 6950 的详细工作见实体 `bug_6950_cancel_request_method`；bug 6677 见 `bug_6677_position`；任务 2908 见 `zentao_2908_account_unfreeze`。
- 禅道任务 3229（列表字段自定义显示）详见实体 `task_3229`；其实现与回写上下文于 2026-12-09 拆出，构建/推送完成被记录为独立事件。

<!-- MEMORY_FIELDS
{
  "category": "project",
  "name": "惠山二期G zhi2-web-admin",
  "source_extraction_id": "84c00df5d3d24d76a778db0781d56301",
  "version": 20,
  "memory_type": "entities"
}
-->
