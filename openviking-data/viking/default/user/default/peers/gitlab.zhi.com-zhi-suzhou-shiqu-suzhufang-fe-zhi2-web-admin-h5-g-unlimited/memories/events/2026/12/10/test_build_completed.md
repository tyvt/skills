# 摘要
On 2026-12-10, a test-mode zhi2-web-admin build run through node scripts/vite-build.mjs build --mode test --logLevel error completed with BASELINE_EXIT=0 and exit code 0; npm warned that workspace config at D:\repository\苏住房G\zhi2-web-admin/.npmrc was ignored, the build saw 31.7GB system memory, 8192MB heap limit and low memory mode false, generated 410 sprite symbols under D:\repository\苏住房G\zhi2-web-admin\public\assets\images\sprite.svg, generated version.json with version 2.6.1, buildTime 2026/12/10 10:13:31, gitHash b7cbadd45, gitBranch develop/v2.6.2-suzhufang and env production, reported Sass @import deprecation warnings saying @import will be removed in Dart Sass 3.0.0 at line 2:9 in AutoScroll.vue, FillOverviewPanel.vue, FillProgressPanel.vue and RescueOverviewPanel.vue under src/views/flood/screen/components, and wrote log C:\Users\ADMINI~1\AppData\Local\Temp\szg-community-fix-baseline-build.log.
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
  "event_name": "test_build_completed",
  "goal": "Record successful test build",
  "summary": "On 2026-12-10, a test-mode zhi2-web-admin build run through node scripts/vite-build.mjs build --mode test --logLevel error completed with BASELINE_EXIT=0 and exit code 0; npm warned that workspace config at D:\\repository\\苏住房G\\zhi2-web-admin/.npmrc was ignored, the build saw 31.7GB system memory, 8192MB heap limit and low memory mode false, generated 410 sprite symbols under D:\\repository\\苏住房G\\zhi2-web-admin\\public\\assets\\images\\sprite.svg, generated version.json with version 2.6.1, buildTime 2026/12/10 10:13:31, gitHash b7cbadd45, gitBranch develop/v2.6.2-suzhufang and env production, reported Sass @import deprecation warnings saying @import will be removed in Dart Sass 3.0.0 at line 2:9 in AutoScroll.vue, FillOverviewPanel.vue, FillProgressPanel.vue and RescueOverviewPanel.vue under src/views/flood/screen/components, and wrote log C:\\Users\\ADMINI~1\\AppData\\Local\\Temp\\szg-community-fix-baseline-build.log.",
  "ranges": "0-16",
  "source_extraction_id": "a89ecde51920425bb5e972462903da2c",
  "version": 1,
  "memory_type": "events"
}
-->