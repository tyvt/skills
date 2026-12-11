# 苏住房防汛C端移动H5（记录）
该项目是苏州住房防汛（苏住房防汛C端）的 uni-app Vue3 H5 移动查询应用，包含物业月度报表和 shuzhi 仪表盘。

## 身份与工具
- 包名为 `suzhufang-flood-mobile@0.1.0`；仓库为 `zhi/suzhou/shiqu/suzhufang/fe/zhi2-mobile-query-h5-c-unlimited`；本地目录为 `D:\repository\苏住房防汛C端`。
- 工具链包括 uni-app（`uni build`）、Vitest、Node v22.23.4、NPM 10.9.9、bun@1.4.4、Node engine >=22.12.0，以及冻结的 `bun.lock`。
- 缺少 `vue-tsc`/`uni` 条目时，需要先安装依赖再执行 typecheck/build。
- 脚本 `build`、`build:h5` 为 `uni build --outDir ./dist`，`build:mp-weixin` 为 `uni build -p mp-weixin --outDir ./dist-mp-weixin`。

## 持续集成与测试
- 默认分支为 dev（commit 828c2619 作为 detached HEAD），使用 dev profile，经 `/home/gitlab-runner/scripts/nodejs-build.sh` 与 gitlab-runner 16.9.0（`zhi-runner-pre`）构建。
- 测试包含 `tests/request.test.ts`、`tests/photos.test.ts`、`tests/counter.test.ts`、`tests/flood.test.ts`，共 20 个用例。
- H5 使用自定义 tabBar：首页/工作台/住房服务/我的。

## 工作分工
- 负责人分配任务并协调构建；data-builder 在同一 worktree/共享 dist 编辑数据页，构建前必须通知他。
- 早前分工为 tab-aligner 负责工作台/构建，agent 负责 shuzhi 仪表盘；AI 助手实现了 `src/pages/mine/index.vue`。

## 专题卡
- 部署、鉴权/API、月报、UI 样式、构建/交接和验证运行详情分别记录在其他项目实体卡中。


<!-- MEMORY_FIELDS
{
  "category": "软件项目",
  "name": "suzhufang_flood_mobile",
  "source_extraction_id": "a99e9a3db5ff4d4d8d3c56378ca819aa",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 8,
  "memory_type": "entities"
}
-->