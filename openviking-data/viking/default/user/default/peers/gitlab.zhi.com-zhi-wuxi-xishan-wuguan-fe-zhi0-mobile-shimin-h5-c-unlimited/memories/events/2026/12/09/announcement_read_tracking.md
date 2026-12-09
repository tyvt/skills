# Summary
On 2026-12-09, announcement read/unread tracking for ZenTao task 1497 was implemented in the property server. Added `MsgService.read(@RequestBody List<Long> msgIds)` and `markRead(List<Long> msgIds)` for the current login user with idempotent marking and a concurrent-conflict warning log, plus `withReadFlag(PageResult<SysMsgVo>, Long userId)` to backfill read status from SysMsgVo to AnnouncementVo via batch read-record lookup, and expanded `page(...)` parameters. Added Liquibase changelog `classpath:liquibase/dm/sql/changelog/v2.6.2-zt1497-msg-read.sql` creating table `T_MSG_READ_RECORD` (ID, MSG_ID, USER_ID, READ_TIME, CREATE_USER, CREATE_TIME, UPDATE_USER, UPDATE_TIME, DEPT_ID, THE_STATE), one record per user-announcement read status with (USER_ID, MSG_ID) unique.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: ...=== property: added method signatures/comments ===
+            public JsonResult<PropertyContractVo> getById(Long propertyContractId) {
+    public PageResult<AnnouncementVo> page(
+     * 公告标记已读
+     *
+     * @param msgIds 公告ID列表
+     */
+    @ApiOperation("公告标记已读")
+    public JsonResult<Void> read(@RequestBody List<Long> msgIds) {
+     * 公告标记已读（按当前登录用户 + 公告ID列表）
+     *
+     * @param msgIds 公告ID列表
+     */
+    private MsgReadRecordMapper msgReadRecordMapper;
+    public PageResult<AnnouncementVo> page(Integer pageNum, Integer pageSize, String code, String displayLocation, List<String> msgType, String keyWord, String startTime, String endTime,String isEffective, String msgBizType) {
+     * 按当前用户回填公告已读状态：SysMsgVo -> AnnouncementVo，批量查已读记录
+     */
+    private PageResult<AnnouncementVo> withReadFlag(PageResult<SysMsgVo> src, Long userId) {
+     * 公告标记已读（当前登录用户，幂等）
+     */
+    public void markRead(List<Long> msgIds) {
+                log.warn("公告标记已读并发冲突 userId={}, msgId={}", userId, msgId, e);
+        <sqlFile path="classpath:liquibase/dm/sql/changelog/v2.6.2-zt1497-msg-read.sql"/>

=== property new SQL changelog ===
-- ============================================================
-- 禅道1497 公告已读未读：新增公告-用户已读记录表
-- 一条记录 = 某用户对某条公告的已读状态；(USER_ID, MSG_ID) 唯一
-- ============================================================

CREATE TABLE "T_MSG_READ_RECORD"
(
"ID" BIGINT NOT NULL,
"MSG_ID" BIGINT NOT NULL,
"USER_ID" BIGINT NOT NULL,
"READ_TIME" TIMESTAMP(0),
"CREATE_USER" VARCHAR(128 CHAR),
"CREATE_TIME" TIMESTAMP(0),
"UPDATE_USER" VARCHAR(128 CHAR),
"UPDATE_TIME" TIMESTAMP(0),
"DEPT_ID" INT,
"THE_STATE" VARCHAR(8 CHAR) DEFAULT '0',
NOT CLUSTER PRIMARY KEY("ID")) STORAGE(ON "MAIN", CLUSTERBTR);

COMMENT ON TABLE T_MSG_READ_RECORD IS '公告已读记录表';
COMMENT ON COLUMN T_MSG_READ_RECORD.ID IS '主键ID';
COMMENT ON COLUMN T_MSG_READ_RECORD.MSG_ID IS '公告消息ID(sys_msg.msg_id)';
COMMENT ON COLUMN T_MSG_READ_RECORD.USER_ID IS '用户ID';
COMMENT ON COLUMN T_MSG_READ_RECORD.READ_TIME IS '已读时间';
COMMENT ON COLUMN T_MSG_READ_RECORD.CREATE_USER IS '创建者';
COMMENT ON COLUMN T_MSG_READ_RECORD.CREATE_TIME IS '创建时间';
COMMENT ON COLUMN T_MSG_READ_RECORD.UPDATE_USER IS '更新者';
COMMENT ON COLUMN T_MSG_READ_RECORD.UPDATE_TIME IS '更新时间';
COMMENT ON COLUMN T_MSG_READ_RECORD.DEPT_ID IS '权限ID/部门ID';
COMMENT ON COLUMN T_MSG_READ_RECORD.THE_STATE IS '删除状态 0正常 1已删除';
[stderr]
warning: in the working copy of 'zhi2-property-server/src/main/java/com/zhishu/property/msg/service/MsgService.java', LF will be replaced by CRLF the next time Git touches it

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "announcement_read_tracking",
  "goal": "Implement announcement read tracking",
  "summary": "On 2026-12-09, announcement read/unread tracking for ZenTao task 1497 was implemented in the property server. Added `MsgService.read(@RequestBody List<Long> msgIds)` and `markRead(List<Long> msgIds)` for the current login user with idempotent marking and a concurrent-conflict warning log, plus `withReadFlag(PageResult<SysMsgVo>, Long userId)` to backfill read status from SysMsgVo to AnnouncementVo via batch read-record lookup, and expanded `page(...)` parameters. Added Liquibase changelog `classpath:liquibase/dm/sql/changelog/v2.6.2-zt1497-msg-read.sql` creating table `T_MSG_READ_RECORD` (ID, MSG_ID, USER_ID, READ_TIME, CREATE_USER, CREATE_TIME, UPDATE_USER, UPDATE_TIME, DEPT_ID, THE_STATE), one record per user-announcement read status with (USER_ID, MSG_ID) unique.",
  "ranges": "4-22",
  "source_extraction_id": "cccc667dd82a4027b3ac1b39a1b98944",
  "version": 1,
  "memory_type": "events"
}
-->