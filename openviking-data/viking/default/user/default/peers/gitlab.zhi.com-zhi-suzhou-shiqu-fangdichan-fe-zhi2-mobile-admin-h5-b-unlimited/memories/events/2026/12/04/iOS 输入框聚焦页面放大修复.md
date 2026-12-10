# iOS 输入框聚焦页面放大修复
2026-12-04 用户要求全局修复 H5 在 iOS 聚焦输入框时页面放大的问题。根因为 iOS Safari 在聚焦 computed font-size 小于 16px 的输入框时自动放大页面，而该项目 `src/styles/theme.css` 中存在 13/14/15px 的输入框/文本域字号。用户否决了 `!important` 全覆盖方案，要求直接修改原值，且不用 rpx（rpx 随屏宽换算在窄屏会小于 16px，失去防放大效果）。最终把 6 处（第 110/113/116/248/371/420 行）字号直接改为固定 16px，无 `!important`；`npm run build` 通过（exit 0），构建产物确认含 `font-size:16px`；agent-browser 实机聚焦验证 computed font-size 为 16px、visualViewport.scale=1 保持不变，截图证据经用户确认通过；提交 `005d25a` 推送至 `main`（本地/远程 SHA 一致），无禅道链接故未回写。
# 2026-12-04 (Friday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited]**: H5在iOS里面聚焦输入框页面会放大，全局修复一下
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited]**: I have all the evidence needed. Root cause: iOS Safari auto-zooms when focusing any input with computed font-size < 16px; this project has inputs at 13/14/15px defined entirely in the global stylesheet. Let me write the required plan.
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited]**: The user rejected the blanket `!important` approach and wants the original values changed directly. Let me enumerate every input/textarea element and confirm the affected declarations precisely.
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited]**: Revised plan passed review (v3). It now matches your directive exactly — changing the 6 original declarations from 13/14/15px to a fixed 16px, no `!important`.
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited]**: 修复与验证已完成，截图证据如下（登录页聚焦输入框，computed font-size 16px、visualViewport.scale 保持 1，页面无放大/溢出）：

![验证证据](<C:/Users/Administrator/AppData/Local/Temp/ios-input-focus-20261204-142748.png>)

变更：`src/styles/theme.css` 6 处输入框/文本域字号 13/14/15px → 16px（无 `!important`），构建通过，构建产物已确认字号为 16px。
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited]**: User confirmed. Per the rules I'll commit and push (no ZenTao link, so no write-back). Let me check the pre-commit state first.
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-mobile-admin-h5-b-unlimited]**: 修复完成并已推送。

**结论**：iOS 聚焦输入框页面放大问题已全局修复，改动已提交推送到 `main`（commit `005d25a`，local SHA == remote SHA）。

**关键改动**
- `src/styles/theme.css:110/113/116/248/371/420`：6 处输入框/文本域字号由 13/14/15px 直接改为固定 16px（按你的要求改原值，未用 `!important`、未用 32rpx——rpx 随屏宽换算在窄屏会 <16px 失去防放大效果）。

**验证**
- 计划 3 版审核 PASS、终稿人工确认；`npm run build` 通过（exit 0），构建产物确认含 `font-size:16px`。
- agent-browser 实机聚焦输入框：computed `font-size:16px`、`visualViewport.scale=1`，页面无放大/溢出；截图证据已发会话并经你确认通过。
- 无禅道链接，未回写。过程产物（含 TEMP 截图、构建日志、脚本）已清零。

**交接链**：P0 成本交接已按 skill 落盘 9 节文档；因「未完成项为空」，判定**链路终止（任务完成）**，不排下一跳。

**待定项**：无。

<!-- MEMORY_FIELDS
{
  "event_name": "iOS 输入框聚焦页面放大修复",
  "goal": "修复输入框聚焦放大",
  "summary": "2026-12-04 用户要求全局修复 H5 在 iOS 聚焦输入框时页面放大的问题。根因为 iOS Safari 在聚焦 computed font-size 小于 16px 的输入框时自动放大页面，而该项目 `src/styles/theme.css` 中存在 13/14/15px 的输入框/文本域字号。用户否决了 `!important` 全覆盖方案，要求直接修改原值，且不用 rpx（rpx 随屏宽换算在窄屏会小于 16px，失去防放大效果）。最终把 6 处（第 110/113/116/248/371/420 行）字号直接改为固定 16px，无 `!important`；`npm run build` 通过（exit 0），构建产物确认含 `font-size:16px`；agent-browser 实机聚焦验证 computed font-size 为 16px、visualViewport.scale=1 保持不变，截图证据经用户确认通过；提交 `005d25a` 推送至 `main`（本地/远程 SHA 一致），无禅道链接故未回写。",
  "ranges": "0,28,49,57,174,178,194-198",
  "source_extraction_id": "dd63482ec4434916878e53b539d9a967",
  "version": 1,
  "memory_type": "events"
}
-->