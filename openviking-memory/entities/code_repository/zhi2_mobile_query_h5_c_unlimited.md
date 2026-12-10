# 记录 zhi2-mobile-query-h5-c-unlimited（实体记录）

---
audit_status: valid
last_checked: 2026-11-28T16:14:51+08:00
verdict_note: zhi2-mobile-query-h5-c-unlimited（苏住房防汛C端）存在提交 a8f6c97 与分支 fix/home-visual-20261114，与描述吻合。
---
# zhi2-mobile-query-h5-c-unlimited
苏住房防汛 C 端移动查询 H5 前端仓库；`fix/home-visual-20261114` 已于 2026-11-15 快进合并进 `dev` 并推送 `origin/dev`。

## 仓库属性
- GitLab 项目路径：`gitlab.zhi.com/zhi-suzhou-shiqu-suzhufang-fe/zhi2-mobile-query-h5-c-unlimited`。
- 非嵌套子模块，提交后无需回写父仓 gitlink；由 Lead 负责任务分配与构建协调。

## 提交与首页改造
- 2026-11-14 提交 `a8f6c97`（`a8f6c97652f4ae242135198bc2e3e335f73b527d`）推送 `fix/home-visual-20261114`，本地与远端同步（ahead=0 behind=0）；改动 `src/pages/home/index.vue`、`src/utils/portalData.ts`、`src/styles/theme.css`、`src/components/BottomNav.vue`、`.task-state/home-visual-screenshot-final.png`。
- 首页接入公告、待办、banner、学习与新闻数据映射，调整卡片、标签、空态与图片展示；底栏保留默认五项，仅「我的」改为「个人中心」。
- 2026-11-15 `dev` 仍在共同基线 `04e305a`、`a8f6c97` 为其后代；为避开主 worktree 的 14 处未提交改动，在独立临时 worktree 完成快进合并并推送 `origin/dev`。

## 2026-12-02 联调与验证
- 接续链式任务时加载 `deploy-env`、`web-deploy`、`agent-browser`；8185/8150 返回 200，8080 仍不可达，需先拉起后端再联调 `visitLog`。
- `service-expand` 编译失败，Maven 全量安装因 API 版本不匹配失败；随后查 `dist` 中 API 配置，并尝试经测试环境网关访问远程已注册的 `service-expand`。
- 测试环境 `richText` 接口可用，`visitLog` 仍返回 404；继续核查 `bizType` 与列表接口。
- 浏览器验证中，8187 详情页显示「阅读次数（共阅读人数）：0（0）」；8185 详情未加载完整且本地网关未路由 article API，改用 8187 测试代理做窄验证并截图。
- 后续需请用户确认验证证据并将未完成项写入 hop2 交接；2026-12-02 后续要求为 C 端去掉阅读人次文案、只保留埋点，同时推进本地后端部署，并窄读相关组件与 `syncVisitStat` 实现。

## 2026-12-04 汛前菜单改动与提交
- 用户要求工作台 5 个汛前菜单改名为「物业/街镇/社区/区县/市住建汛前检查」，文字不换行。
- `src/pages/workbench/index.vue` 中汛前入口标题由 `subjectLabel(code)` 改为 `subjectLabel(code) + '汛前检查'`；因 `subjectLabel` 被历史页 Tab 与表单选择器共用，改动仅限定在工作台。
- `src/styles/theme.css` 的 `.app-card-title` 增加 `white-space:nowrap`。
- 提交 `a582271` 推送 `origin/dev`；构建通过，agent-browser 截图确认五个入口单行完整显示并经用户确认。
- 该提交意外带入两个提交前已被暂存的无关文件 `src/components/Skeleton.vue`、`src/pages/history/index.vue`（来自同 worktree 并发进程）。

<!-- MEMORY_FIELDS
{
  "category": "code_repository",
  "name": "zhi2_mobile_query_h5_c_unlimited",
  "source_extraction_id": "2f0a37c2c8ff42ffaa4987d0420e48a3",
  "version": 17,
  "memory_type": "entities"
}
-->