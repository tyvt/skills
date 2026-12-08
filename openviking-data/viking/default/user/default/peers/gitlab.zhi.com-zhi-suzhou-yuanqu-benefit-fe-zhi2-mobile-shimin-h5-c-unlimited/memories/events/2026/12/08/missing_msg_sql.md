# Summary
On 2026-12-08, the user checked property service logs after 16:35 and found no msg-related SQL; recent SQL was for t_work_order_category and t_order.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited]**: [cwd: resolvedFrom="D:\\repository\\园区V2H5"; cwdSource="workingDirectory"]
=== msg-related SQL ===
=== all recent SQL after 16:35 ===
2026-12-08 16:35:38.855 [main] DEBUG - traceId[] parentSpanId[] spanId[] - c.z.p.w.c.m.W.selectList [debug,137] - ==>  Preparing: SELECT id,category_type,category_name,category_image,facility_definition_id,applicable_objects,sort_order,accept_time_limit,process_time_limit,max_delay_time_limit,timing_type,remark,status,biz_state,approve_state,record_time,record_user,create_user,create_time,update_user,update_time,dept_id,the_state FROM t_work_order_category WHERE the_state='0' AND (category_type = ? AND the_state = ? AND category_name IN (?,?,?,?,?,?,?,?,?,?))
2026-12-08 16:35:38.918 [main] DEBUG - traceId[] parentSpanId[] spanId[] - c.z.p.w.c.m.W.selectList [debug,137] - ==>  Preparing: SELECT id,category_type,category_name,category_image,facility_definition_id,applicable_objects,sort_order,accept_time_limit,process_time_limit,max_delay_time_limit,timing_type,remark,status,biz_state,approve_state,record_time,record_user,create_user,create_time,update_user,update_time,dept_id,the_state FROM t_work_order_category WHERE the_state='0' AND (category_type = ? AND the_state = ? AND category_name IN (?,?,?))
2026-12-08 16:35:38.938 [category-init] DEBUG - traceId[] parentSpanId[] spanId[] - c.z.p.w.c.m.W.selectCount [debug,137] - ==>  Preparing: SELECT COUNT( * ) AS total FROM t_work_order_category WHERE the_state='0' AND (the_state = ? AND category_name IN (?,?,?,?,?,?,?,?,?,?,?,?,?) AND (category_image IS NULL OR category_image = ?))
2026-12-08 16:35:38.943 [category-init] DEBUG - traceId[] parentSpanId[] spanId[] - c.z.p.w.c.m.W.selectCount [debug,137] - ==>  Preparing: SELECT COUNT( * ) AS total FROM t_work_order_category WHERE the_state='0' AND (category_type = ? AND the_state = ? AND category_name IN (?,?,?) AND facility_definition_id IS NULL)
2026-12-08 16:36:00.031 [scheduling-1] DEBUG - traceId[] parentSpanId[] spanId[] - c.z.p.o.m.OrderMapper.selectList [debug,137] - ==>  Preparing: SELECT order_id,order_no,outer_trade_no,user_id,trade_state,pay_state,order_amount,pay_amount,total_amount,pay_time,bus_type,remark,channel_type,pay_mode,project_id,project_name,order_title,order_desc,order_name,user_name,create_user,create_time,update_user,update_time,dept_id,the_state FROM t_order WHERE the_state='0' AND (pay_state = ? AND trade_state = ? AND create_time <= ?)

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "missing_msg_sql",
  "goal": "inspect property SQL logs",
  "summary": "On 2026-12-08, the user checked property service logs after 16:35 and found no msg-related SQL; recent SQL was for t_work_order_category and t_order.",
  "ranges": "13-22",
  "source_extraction_id": "cb163c3e86d645f6914f8b2dbd4b0117",
  "version": 1,
  "memory_type": "events"
}
-->