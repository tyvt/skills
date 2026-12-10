# 摘要
On 2026-12-08, the maintenance list blank-page fix removed :sort-order and :on-sort bindings from zs-table-column in src/views/maintenance/dispatch/index.vue and src/views/maintenance/budget/index.vue, leaving v-bind="column"; a global grep found only dispatch, budget, and BankAccountTable with legitimate methods, so only two files changed. Plan D:\plan\苏住房G\6f2875f874e9.md passed review 88/100 (P0=0, approved_sha256=917174b31c4284a50bbe5641da1cef8cd784a4191edb7fcaf6077ced80a64b8f, approved_version=1) and the user confirmed "确认实施 (推荐)"; eslint exit 0 and Vite build exit 0 with only Sass @import deprecation warnings. Real-browser verification stayed blocked by external URL ERR_BLOCKED_BY_CLIENT and unstable captcha/login, no screenshots were produced, commit/push and ZenTao writeback remain pending, and the reviewer P1 item to check dispatch remoteSort columns and the sort-click path is unverified.
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: npm warn config ignoring workspace config at D:\repository\苏住房G\zhi2-web-admin/.npmrc

> zhi2-web-admin@2.6.1 test
> node scripts/vite-build.mjs build --mode test --logLevel error

[vite-build] 系统内存 31.7GB，堆上限 8192MB，低内存模式 false
[vite-build] 生成图标 sprite…
[generate-sprite] 生成 410 个 symbol -> D:\repository\苏住房G\zhi2-web-admin\public\assets\images\sprite.svg
✅ version.json 生成成功: {
  version: '2.6.1',
  buildTime: '2026/12/10 10:13:31',
  gitHash: 'b7cbadd45',
  gitBranch: 'develop/v2.6.2-suzhufang',
  env: 'production'
}
DEPRECATION WARNING [import]: Sass @import rules are deprecated and will be removed in Dart Sass 3.0.0.

More info and automated migrator: https://sass-lang.com/d/import

  ╷
2 │ @import '../screen-motion.scss';
  │         ^^^^^^^^^^^^^^^^^^^^^^^
  ╵
    src\views\flood\screen\components\AutoScroll.vue 2:9  root stylesheet

DEPRECATION WARNING [import]: Sass @import rules are deprecated and will be removed in Dart Sass 3.0.0.

More info and automated migrator: https://sass-lang.com/d/import

  ╷
2 │ @import '../screen-motion.scss';
  │         ^^^^^^^^^^^^^^^^^^^^^^^
  ╵
    src\views\flood\screen\components\FillOverviewPanel.vue 2:9  root stylesheet

DEPRECATION WARNING [import]: Sass @import rules are deprecated and will be removed in Dart Sass 3.0.0.

More info and automated migrator: https://sass-lang.com/d/import

  ╷
2 │ @import '../screen-motion.scss';
  │         ^^^^^^^^^^^^^^^^^^^^^^^
  ╵
    src\views\flood\screen\components\FillProgressPanel.vue 2:9  root stylesheet

DEPRECATION WARNING [import]: Sass @import rules are deprecated and will be removed in Dart Sass 3.0.0.

More info and automated migrator: https://sass-lang.com/d/import

  ╷
2 │ @import '../screen-motion.scss';
  │         ^^^^^^^^^^^^^^^^^^^^^^^
  ╵
    src\views\flood\screen\components\RescueOverviewPanel.vue 2:9  root stylesheet

BASELINE_EXIT=0
LOG=C:\Users\ADMINI~1\AppData\Local\Temp\szg-community-fix-baseline-build.log
[status: completed, exit code: 0]


<!-- MEMORY_FIELDS
{
  "event_name": "maintenance_list_fix",
  "goal": "Record list fix",
  "summary": "On 2026-12-08, the maintenance list blank-page fix removed :sort-order and :on-sort bindings from zs-table-column in src/views/maintenance/dispatch/index.vue and src/views/maintenance/budget/index.vue, leaving v-bind=\"column\"; a global grep found only dispatch, budget, and BankAccountTable with legitimate methods, so only two files changed. Plan D:\\plan\\苏住房G\\6f2875f874e9.md passed review 88/100 (P0=0, approved_sha256=917174b31c4284a50bbe5641da1cef8cd784a4191edb7fcaf6077ced80a64b8f, approved_version=1) and the user confirmed \"确认实施 (推荐)\"; eslint exit 0 and Vite build exit 0 with only Sass @import deprecation warnings. Real-browser verification stayed blocked by external URL ERR_BLOCKED_BY_CLIENT and unstable captcha/login, no screenshots were produced, commit/push and ZenTao writeback remain pending, and the reviewer P1 item to check dispatch remoteSort columns and the sort-click path is unverified.",
  "ranges": "0-16",
  "source_extraction_id": "a89ecde51920425bb5e972462903da2c",
  "version": 1,
  "memory_type": "events"
}
-->