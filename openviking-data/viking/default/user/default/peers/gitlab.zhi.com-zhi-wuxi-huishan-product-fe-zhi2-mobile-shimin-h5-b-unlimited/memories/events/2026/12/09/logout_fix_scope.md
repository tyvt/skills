# Summary
The user confirmed the scope for ZenTao bug 7390: both 物业手持B端 and 苏住房防汛C端 must be changed to fix three logout issues — G-end logout staying on the current page showing logged-out state with a click-to-login button, B-end logout still showing a logged-in name, and post-logout clicks on home/workbench/statistics/organization redirecting to Su Xiaofu login instead of the portal login page. Acceptance requires both repos building, agent-browser screenshot verification of all three points confirmed by the user, commit/push, writing back to ZenTao 7390 with screenshots, and clearing process artifacts.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...7 |
8 | ## 原始目标
9 | 用户原话：`http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7390 防汛C端和当前物业手持B端都要改，当前物业手持端退出登录之后用户信息没清空`
10 | - 经 ask_user_question 确认：①两仓都改（物业手持B端 + 苏住房防汛C端）；②7390 全部 3 点都修（G端退出停留当前页显示未登录/按钮改点击登录；B端退出后姓名显示已登录需改未登录；退出后点首页/工作台/统计概览/组织架构跳苏小服登录页需改门户登录页）。
11 | - 验收：两仓构建通过 + agent-browser 实机截图验证 3 点 + 用户确认后提交推送 + 回写禅道 7390（附图）+ 过程产物清零。...

<!-- MEMORY_FIELDS
{
  "event_name": "logout_fix_scope",
  "goal": "confirm bug fix scope",
  "summary": "The user confirmed the scope for ZenTao bug 7390: both 物业手持B端 and 苏住房防汛C端 must be changed to fix three logout issues — G-end logout staying on the current page showing logged-out state with a click-to-login button, B-end logout still showing a logged-in name, and post-logout clicks on home/workbench/statistics/organization redirecting to Su Xiaofu login instead of the portal login page. Acceptance requires both repos building, agent-browser screenshot verification of all three points confirmed by the user, commit/push, writing back to ZenTao 7390 with screenshots, and clearing process artifacts.",
  "ranges": "7-9",
  "source_extraction_id": "ea15962aaf934d3a9645132f7e4883ec",
  "version": 1,
  "memory_type": "events"
}
-->