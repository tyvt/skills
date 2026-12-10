# 共有人卡片显隐任务
这是 `D:/repository/苏州市区租赁一件事H5` 中共有人信息表单的显示、移动端输入反馈与新增共有人交互修复任务。

## 目标与验收
- 用户最初反馈：共有人信息默认「否」时下方不该展示共有人卡片，选「是」才展示；卡片里的输入框不能填写。
- 验收口径：默认「否」隐藏卡片；选「是」显示卡片；移动端输入框有可见焦点/光标反馈；点击「继续添加共有人」后新增卡片可见且可填写。

## 环境与约束
- 工作目录 `D:/repository/苏州市区租赁一件事H5`，分支 master；开工快照 dirty=22，只改目标文件，别碰其他脏文件。
- 目标文件 `src/pages/leaseContract/stepHouseInfo.vue`；8202 是用户实际预览端口，8090 是 portal 项目非本仓，8100 未用，8123 是本次临时 python http.server（pid 10216）服务本仓 `dist/build/h5`。
- 用户身份默认 DSH 用户；P0 前端验证门要求 agent-browser 实机验证、截图入会话（present + 内嵌正斜杠绝对路径、尖括号、带时间戳）且用户确认后才能提交/收尾。
- 扩展范围改动前还需 ask_user_question 二次人工确认并回填计划 approved_sha256、status=approved、human_confirmed=true。

## 已知坑
- 禁止在 src 大目录直接 grep/glob，会触发 orchestrator-gate 拒绝和 explore-outsource 门禁；已知目标文件直接局部 read 或单文件 grep。
- agent-browser 用环境变量 `AGENT_BROWSER_SESSION=task-1febfccb2285`，不要用 `--session` 参数。
- uni-app picker（共有人信息）不在 a11y 树；需 eval 强制展开 `.uni-picker-mask` display 与 `.uni-picker-custom` transform，再点 `.uni-picker-item`；confirm 按钮 DOM 会重建，分两次 eval 执行。
- 全局 `user-select:none` 来自 uni-app 编译 CSS（`dist/build/h5/assets/index-DqQUgUF-.css`），src 内无此规则；覆盖须作用于 input 元素本身。
- 不要删除用户 8202 的部署；8123 临时服务是本次为验证新起；caret-color 不要写 `#...` 占位。

<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "coowner_card_visibility",
  "source_extraction_id": "45f778b6a86d4d3abb2812b9b0f0ce43",
  "version": 1,
  "memory_type": "entities"
}
-->