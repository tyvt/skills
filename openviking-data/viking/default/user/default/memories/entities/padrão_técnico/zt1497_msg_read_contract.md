# 需求 1497 的消息读取契约
关于 ZenTao 需求 1497 的 property 后端对公告支持 `readFlag` 的技术卡片。

## 契约限制
- `SysMsgVo` (`common-framework-api/.../SysMsgVo.java:27-198`) 没有 `readFlag`，也没有 `msgRangeId`。
- `updateReadFlag` (`MsgRangeServiceImpl.java:138-145`) 属于 MsgRange 域，而公告的 `msgId` 不是同一实体，因此不能直接应用于公告。

## 本地实现
- property 域创建公告-用户读取表 `T_MSG_READ_RECORD`，包含 `UK(USER_ID,MSG_ID)`；`/property/msg/page` 为当前用户填充 `readFlag`，并新增专门用于将公告标记为已读的接口，且不改动 MsgRange 域。
- B1 代码已在本地实现且尚未提交：Liquibase 脚本 `v2.6.2-zt1497-msg-read.sql` 已在 `master.xml` 中注册，`MsgReadRecord.java`、`MsgReadRecordMapper.java`、`AnnouncementVo.java`（`extends SysMsgVo+readFlag`），`MsgService`/`MsgServiceImpl` 的改动（`page` 带 `readFlag`，`markRead` 幂等），以及 `MsgController`（`GET /page` 返回 `AnnouncementVo`；`POST /read`）。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->