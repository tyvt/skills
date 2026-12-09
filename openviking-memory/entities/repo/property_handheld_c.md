# 物业手持C端
The 物业手持C端 local app in D:\repository\物业手持B端 was served at http://localhost:8153/#/ and used for bug7390 logout verification.

## Routes
- After reload, the home page showed 暂无新闻公告 and 待办事项 — 暂无待办事项 buttons plus tabs 首页, 工作台, 住房服务, and 我的.
- The 我的 page showed 资讯中心, 任务中心, 退出登录 plus tabs 首页, 工作台, 住房服务, and 我的.
- The profile route was #/pages/mine/index.

## Auth Storage
- During token injection, auth keys were present in both localStorage and sessionStorage.
- The app still showed login because authStorageGet used sessionStorage in dev mode rather than localStorage.
- After both storages held the token, reloading the page let the app read injected auth at boot and show the logged-in home page.

<!-- MEMORY_FIELDS
{
  "category": "repo",
  "name": "property_handheld_c",
  "source_extraction_id": "e46197cd391b400e8846de6fc171201d",
  "version": 1,
  "memory_type": "entities"
}
-->