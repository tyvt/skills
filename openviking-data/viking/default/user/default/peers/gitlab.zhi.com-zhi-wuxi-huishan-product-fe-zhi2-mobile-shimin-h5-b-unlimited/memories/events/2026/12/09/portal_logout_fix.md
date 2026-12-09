# Summary
On 2026-12-09, the user requested fixing bug 7390 '【苏住房】门户退出：门户退出优化' in both the 防汛C端 and 物业手持B端 apps because logout did not clear user information. The bug was opened by lichandan on 2026-12-08 and assigned to lichandan. Requirements: after B-end logout in 我的, the displayed name must show 未登录 instead of a logged-in state; after G-end logout in 我的, the app must stay on the current page, display 未登录, and relabel logout to 点击登录; navigating to 首页, 工作台, 统计概览, or 组织架构 must open the portal login page rather than the 苏小服 login page. At the time of capture the assistant was still investigating via 禅道/DBX and the worktree snapshot (物业手持B端 on branch main-suzhufang, dirty=7).
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7390
防汛C端和当前物业手持B端都要改，当前物业手持端退出登录之后用户信息没清空
...
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: ...|---|---|---|---|---|---|---|---|---|---|---|---|
| 7390 | 36 | 141 | 1414 | 【苏住房】门户退出：门户退出优化 | <p>[步骤]</p><p></p><p><span>1、从门户登录页面，G端账号登录，在我的，点退出，退出到了苏小服的登录页面，需要停留在当前页面，姓名信息显示未登录，退出登录改为点击登录</span></p><p><span>2、B端账号登录，在我的，点退出，页面姓名仍显示的登录状态，未登录状态不明显，需要显示为 未登录</span></p><p><span>3、点首页，工作台，统计概览，组织....
...
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: | c1 | c2 | c3 | c4 |
|---|---|---|---|
| <p>[步骤]</p><p></p><p><span>1、从门户登录页面，G端账号登录，在我的，点退出，退出到了苏小服的登录页面，需要停留在当前页面，姓名信息显示未登录，退出登录改为点击登录</span></p><p><span>2、B端账号登录，在我的，点退出，页面姓名仍显示的登录状态，未登录状态不明显，需要显示为 未登录</span></p><p><sp | an>3、点首页，工作台，统计概览，组织架构，跳的是苏小服的登录页面，需要是门户的登录页面</span></p><p>[结果]</p><p><img src="{26339.png}" alt="index.php?m=file&amp;f=read&amp;t=png&amp;fileID=26339" /></p><p></p><p><img src=" | {26343.png}" alt="index.php?m=file&amp;f=read&amp;t=png&amp;fileID=26343" /></p><p>[期望]</p><p><img src="{26342.png}" alt="index.php?m=file&amp;f=read&amp;t=png&amp;fileID=26342" /> | </p><p></p> |
(1 rows, 1ms)

<!-- MEMORY_FIELDS
{
  "event_name": "portal_logout_fix",
  "goal": "Fix logout user info clearing",
  "summary": "On 2026-12-09, the user requested fixing bug 7390 '【苏住房】门户退出：门户退出优化' in both the 防汛C端 and 物业手持B端 apps because logout did not clear user information. The bug was opened by lichandan on 2026-12-08 and assigned to lichandan. Requirements: after B-end logout in 我的, the displayed name must show 未登录 instead of a logged-in state; after G-end logout in 我的, the app must stay on the current page, display 未登录, and relabel logout to 点击登录; navigating to 首页, 工作台, 统计概览, or 组织架构 must open the portal login page rather than the 苏小服 login page. At the time of capture the assistant was still investigating via 禅道/DBX and the worktree snapshot (物业手持B端 on branch main-suzhufang, dirty=7).",
  "ranges": "0,65,70-72",
  "source_extraction_id": "7e45ef0c4d3f47758ea50d092176cf2f",
  "version": 1,
  "memory_type": "events"
}
-->