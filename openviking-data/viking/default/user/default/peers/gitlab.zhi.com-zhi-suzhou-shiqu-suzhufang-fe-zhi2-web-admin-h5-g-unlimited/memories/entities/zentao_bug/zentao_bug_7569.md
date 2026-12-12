# 禅道 Bug 7569
禅道7569是苏住房G zhi2-web-admin 首页公共收益环形图样式修复与提交任务，2026-12-11 完成实施、静态验证与提交推送（子模块与父仓 gitlink 均已推送），禅道回写与产物清理待继续。

## 问题与需求
- 涉及组件文件 `D:\repository\苏住房G\zhi2-web-admin\src\views\home\v2\components\PublicBenefit.vue`。
- 修复目标为公共收益环形图：去除外环 label 与引导线，改为左侧竖排图例（业委会/物管会/物业企业开户数），饼图与图例左右排列，保留中心“监管账户”文本。
- 用户后续要求把标题文字也去掉，并直接提交推送。

## 实现与验证
- 2026-12-11 用户确认实施；助手将 donutOption 单编辑更新后，用户确认 PublicBenefit.vue 已更新。
- 新配置片段显示外环 radius 为 `['44%', '70%']`、中心 `['68%', '50%']`，内环 radius 为 `['0%', '43%']` 且 silent、z=10、tooltip=false；tooltip formatter 使用 `realValue`。
- 静态预览使用临时目录 `C:\Users\Administrator\AppData\Local\Temp\zentao-7569\preview.html` 和禅道7569截图同款数据 24/39/54、中心117。
- 最终验证截图为 `C:\Users\ADMINI~1\AppData\Local\Temp\zentao7569-final-20261211-182126.png`，显示标题已去掉、label 已去、图例竖排与饼图左右排列。
- 助手说明后端 8080 未启动，页面内实机验证受阻；使用加载真实 donutOption 配置的静态预览出图。

## 构建与提交状态
- npm test（test 模式 Vite 构建）通过，build-baseline 于 2026-12-11 18:11:51+08:00 启动、50 秒后 exitCode=0。
- version.json 显示版本 2.6.1、构建时间 2026/12/11 18:11:53、gitHash 575fd3f82、分支 develop/v2.6.2-suzhufang、环境 production。
- ESLint 对目标文件检查结果为 exit 0。
- 子模块 develop/v2.6.2-suzhufang 提交并推送 `9aeac19474cc0d8eb15d5920b189998565d23bd6`（fix(home-v2): 公共收益环形图去label改图例并左右排列），git ls-remote 核对一致。
- 2026-12-11 hop2 父仓先 pull --rebase（原 behind=1）成功，只暂存 gitlink（f47f80f→9aeac19）、提交 `3275be69dd65daa90d5ec078cd623691fe6d0ffd` 并推送，本地/远程 SHA 一致；预存未跟踪文件 `_review.json`/`decrypt-tool.html`/`worktrees/` 禁 add。
- 剩余待办：禅道 7569 comment 回写须附最终图 `zentao7569-final-20261211-182126.png`（走新禅道 DBX 连接 `4027e274-2f63-49e6-8a8d-5f25eb1e6c5e`，回写通道读 zentao-analyzer references/dbx.md）；图落地后清理 `.task-state/`、`$env:TEMP\zentao-7569\`、两张验证 png，回写完成前禁删最终图。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7569",
  "source_extraction_id": "78ac728ea92d41ca96f00356010d3a0a",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->