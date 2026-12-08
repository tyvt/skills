# Summary
On 2026-12-08, the Taicang property management menu horizontal-line bug was fixed in `zhi1-web-admin/src/layout/components/TopNav/index.vue`: async `routers`/menu data made `menu.children[0]` empty on first render, so `visibleNumber` was based on an empty menu; after refresh, cached data made the menu display normally. The fix added a `menu.children[0]` fallback (L65), a `routers` watcher to recalculate menus (L114-118), a `mounted` `$nextTick` forced rerender (L129), and a `Math.max(1, parseInt(...))` lower bound (L140). The submodule commit `e284521337dd08dcf8ad942ecc28d465973e810e` and parent gitlink commit `a0d888e85d53e56657023fc12a7d8df52053e538` were pushed and matched remote SHAs.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: ..."sql": "INSERT INTO zt_action (objectType,objectID,product,project,execution,actor,action,date,comment,files,extra,`read`,efforted,vision) VALUES ('bug',7343,'<product>','<project>','<execution>','tiany','resolved',NOW(),'<b>【根因】</b>首次进入页面时 routers/菜单数据为异步加载，TopNav 初始渲染取 menu.children[0] 时数据尚未就绪，visibleNumber 依据空菜单计算导致顶部菜单渲染成一条横线；刷新后数据已缓存、同步可用，故显示正常。<br/>\n<b>【修复】</b>zhi1-web-admin/src/layout/components/TopNav/index.vue：① menu.children[0] 增加空值兜底（L65）；② 新增 routers watcher，路由就绪后重算菜单（L114-118）；③ mounted 中 $nextTick 强制重渲染（L129）；④ visibleNumber 下限夹取 Math.max(1, parseInt(...))（L140）。<br/>\n<b>【验证】</b>agent-browser 实机验证：首次进入与刷新后顶部菜单均完整显示（工作中心/从业主体/综合查询/项目管理/物业管理/更多功能），运行时 topMenus=10、visibleNumber=5、routers=10；lint 与 build 均 exitCode=0，修复特征已在产物命中。下图为首次进入与刷新后验证截图：<br/>\n<b>【提交】</b>子模块 commit e284521337dd08dcf8ad942ecc28d465973e810e，父仓 gitlink commit a0d888e85d53e56657023fc12a7d8df52053e538，均已推送并与远端 SHA 核对一致。<p><img src=\"{26225.png}\" alt=\"index.php?m=file&amp;f=read&amp;t=png&amp;fileID=26225\" /></p><p><img src=\"{26226.png}\" alt=\"index.php?m=file&amp;f=read&amp;t=png&amp;fileID=26226\" /></p>','26225,26226','fixed',0,0,'rnd');",
    "session_id": "<session_id>"...

<!-- MEMORY_FIELDS
{
  "event_name": "topnav_bug_fixed",
  "goal": "Record bug fix",
  "summary": "On 2026-12-08, the Taicang property management menu horizontal-line bug was fixed in `zhi1-web-admin/src/layout/components/TopNav/index.vue`: async `routers`/menu data made `menu.children[0]` empty on first render, so `visibleNumber` was based on an empty menu; after refresh, cached data made the menu display normally. The fix added a `menu.children[0]` fallback (L65), a `routers` watcher to recalculate menus (L114-118), a `mounted` `$nextTick` forced rerender (L129), and a `Math.max(1, parseInt(...))` lower bound (L140). The submodule commit `e284521337dd08dcf8ad942ecc28d465973e810e` and parent gitlink commit `a0d888e85d53e56657023fc12a7d8df52053e538` were pushed and matched remote SHAs.",
  "ranges": "63-69",
  "source_extraction_id": "d97b31cebc094e0bb864992b1dac335e",
  "version": 1,
  "memory_type": "events"
}
-->