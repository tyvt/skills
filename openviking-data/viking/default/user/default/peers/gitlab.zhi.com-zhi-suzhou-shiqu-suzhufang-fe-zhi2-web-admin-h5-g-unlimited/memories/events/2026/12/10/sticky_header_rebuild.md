# 摘要
On 2026-11-25, ZenTao 2730 monthly report sticky-header rework was affected by stale dist causing a false double-scroll; after rebuild and redeploy to nginx 8101, live verification passed all three checks, but the verification gate was aborted, so no commit/push/ZenTao writeback was done and the work was handed to hop3; details are in zentao_bug_2730 entity.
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
  "event_name": "sticky_header_rebuild",
  "goal": "Record sticky header rebuild",
  "summary": "On 2026-11-25, ZenTao 2730 monthly report sticky-header rework was affected by stale dist causing a false double-scroll; after rebuild and redeploy to nginx 8101, live verification passed all three checks, but the verification gate was aborted, so no commit/push/ZenTao writeback was done and the work was handed to hop3; details are in zentao_bug_2730 entity.",
  "ranges": "0-16",
  "source_extraction_id": "a89ecde51920425bb5e972462903da2c",
  "version": 1,
  "memory_type": "events"
}
-->