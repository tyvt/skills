# 摘要
代码改动后需重跑 npm run build，并从部署面板查询 /market-monitor 实机地址，使用 agent-browser 以 1920×1080 全页截图保存到 $env:TEMP\mm-logo-YYYYMMDD-HHMMSS.png，read_image 自检后在正文内嵌正斜杠绝对路径与尖括号并提出五项自检，经 ask_user_question 用户确认后才提交推送；截图在用户确认前禁止删除。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...`:12-33`/`:168-191` 不动。
3. 改动后重跑 `npm run build` 确认 exit=0（对比基线）。
4. 前端验证门：部署面板查 /market-monitor 实机地址 → agent-browser 1920×1080 全页截图落 `$env:TEMP\mm-logo-YYYYMMDD-HHMMSS.png` → `read_image` 自检 → `present` + 正文内嵌（正斜杠绝对路径 + 尖括号 + 五项自检）→ `ask_user_question` 用户确认 → 才提交推送。
5. 提交推送（子模块+父仓，按 submodule-commit，`GIT_EDITOR=true`）；清理过程产物（`.task-state/`、截图在用户确认后才删）。

## 关键决策与约束
`chain_id=门户趋势大屏logo系统配置对齐`、`hop=3`、`maxHops=10`、`原始目标=新做的这个大屏的logo改为和原来的大屏一样，从系统配置里面读取，展示也改成完全一样`、`完成判定=趋势大屏 logo 与 React 设计稿展示完全一致（w-9 h-9 圆角描边阴影容器 + w-5 h-5 兜底 + 保留配置读取）+ 前端验证门用户确认 + 代码提交推送 + 产物清零`。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...- Playwright chromium 1161 已装好，勿再 `npx playwright install`。
- 前端验证截图路径须 `$env:TEMP\mm-logo-YYYYMMDD-HHMMSS.png`；内嵌正斜杠绝对路径 + 尖括号 + 五项自检；图在用户确认前禁删。

## 新会话第一步
1. 先回报目标与待办（第2节原始目标 + 第4节未完成），勿重跑已完成项；第一动作读第5节 chain 元信息：第4节非空且 hop=3<10 → 继续。
2. 先做第4节第1项：一次 `ask_user_question` 完成计划人工确认（确认实施/继续修改），确认后回填 approved_sha256 + status approved + human_confirmed true。
3. 改 `MarketHeader.vue:11` 容器 class → 重跑 build → 前端验证门（1920×1080 截图入会话 + 用户确认）→ 提交推送 → 产物清零。若再次触顶按本 skill 交接 hop=4。


<!-- MEMORY_FIELDS
{
  "event_name": "趋势大屏logo前端验证门安排",
  "goal": "安排前端验证",
  "summary": "代码改动后需重跑 npm run build，并从部署面板查询 /market-monitor 实机地址，使用 agent-browser 以 1920×1080 全页截图保存到 $env:TEMP\\mm-logo-YYYYMMDD-HHMMSS.png，read_image 自检后在正文内嵌正斜杠绝对路径与尖括号并提出五项自检，经 ask_user_question 用户确认后才提交推送；截图在用户确认前禁止删除。",
  "ranges": "43-45,58-61",
  "source_extraction_id": "01a4aa0764a040e0886d6ab2105fb8b8",
  "version": 1,
  "memory_type": "events"
}
-->