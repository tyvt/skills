# Summary
On 2026-12-08, the current blocker was that the dev DM database lacked the T_MSG_READ_RECORD table, so /page returned 500 with '发生未知异常' and '无效的表或视图名[T_MSG_READ_RECORD]'; Liquibase reported shouldRun=false and the flags --spring.liquibase.enabled=true, -Dliquibase.should-run=true, and -Dspring.liquibase.should-run=true had no effect.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...20 | ## 未完成
21 | 1. **[P0·当前卡点] 建表**：dev DM 库缺 `T_MSG_READ_RECORD`，`/page` 500、`发生未知异常`、`无效的表或视图名[T_MSG_READ_RECORD]`（log `property-local7.log:254-263`）。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: ...21 | 1. **[P0·当前卡点] 建表**：dev DM 库缺 `T_MSG_READ_RECORD`，`/page` 500、`发生未知异常`、`无效的表或视图名[T_MSG_READ_RECORD]`（log `property-local7.log:254-263`）。Liquibase 日志始终 `did not run because 'shouldRun' false`；已试 `--spring.liquibase.enabled=true`、`-Dliquibase.should-run=true`、`-Dspring.liquibase.should-run=true` 均无效。下一步查 Nacos `application.yml`/`zhi2-property....

<!-- MEMORY_FIELDS
{
  "event_name": "read_table_missing",
  "goal": "record missing table blocker",
  "summary": "On 2026-12-08, the current blocker was that the dev DM database lacked the T_MSG_READ_RECORD table, so /page returned 500 with '发生未知异常' and '无效的表或视图名[T_MSG_READ_RECORD]'; Liquibase reported shouldRun=false and the flags --spring.liquibase.enabled=true, -Dliquibase.should-run=true, and -Dspring.liquibase.should-run=true had no effect.",
  "ranges": "19,47-49",
  "source_extraction_id": "e5615bf70e654ae184accc5aa0c3b504",
  "version": 1,
  "memory_type": "events"
}
-->