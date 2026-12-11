# 苏住房防汛C端移动查询H5
面向苏住房防汛C端的移动查询 H5 项目，由 Lead 负责构建协调、产物校验与验收。

## 登录页
- 主登录页（`src/pages/login/index.vue`，参考站 8443 版）提供「用户登录 / 机构登录」两 tab，均为账号密码登录。
- 图形验证码始终请求后端（同源 /api 反代），点击可刷新；票据免登期间登录内容被门闩隐藏，门闩释放且无 token 后才加载验证码。
- 验证码登录（身份证后四位）与子系统选择页已迁移至门户 H5 仓库，不在本仓库实现。

## 构建
- 生产构建命令为 `bun run build:h5`（无管道、纯参数方式）。
- 编排器的 execution 快路径通道会被拒绝，属于 P0-4 已知边界；需改用 op:"full" 明确指令要求真实执行构建。
- 2026-11-16 该构建成功执行，exit 0，构建产物时间为 11:01:39。

## 部署与产物
- 构建产物位于 dist 目录，nginx 直接读取 dist，已部署生效。
- 构建完成后需先快速校验产物新鲜度，再执行 E2E。

## 验收
- E2E 使用 package.json 中实际定义的 e2e 脚本执行，脚本名需以 package.json 为准，不能凭记忆或假设使用。
- `tests/e2e/monthly-report-3098.spec.ts` 覆盖禅道 3098「物业管理信息月报移动端」：全部接口用 `page.route` mock，不依赖真实后端与登录态；本地 nginx 8150 提供已构建 dist，不启动 dev server。
- 该 E2E 覆盖入口跳转（住房服务 → 月报列表）、列表 → 详情、填报暂存、下一项、提交成功、失败提示（必填校验 + 接口失败）。
- mock 接口为 `/property/monthlyReport/page`、`/detail`、`/save`、`/submit`；测试数据 reportYear=2026、reportMonth=2026-11、regionName=姑苏区、id=2116560838901526530。

<!-- MEMORY_FIELDS
{
  "category": "前端项目",
  "name": "苏住房防汛C端移动查询H5",
  "source_extraction_id": "c2e4a898f22349d9adfd3ac21bcbbd45",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->