---
audit_status: valid
last_checked: 2026-11-28T20:52:26+08:00
verdict_note: 苏住房C ZsUploader.vue 含 buildUploadPayload、watermark 实存；交接链技术前提与代码一致。
---

# ZT2920 C 端 H5 水印迁移交接链
禅道 2920 C 端 H5 水印迁移在 zhi2-mobile-shimin-h5-zhishu-c-unlimited 项目中的交接链，于 2026-11-26 续接。

## 链路设置
- 关联禅道任务 2920；交接文档为 `D:\plan\苏住房C\HANDOFF-CHAIN-zt2920-c-h5-watermark-hop2-20261126-095841.md`，第 9 节定义目标和后续步骤。
- 指令是按第 9 节第 2 步修复水印和相册图片选择，不重做已完成项。
- hop4 中链路读取第 4/5/9 节并确认 hop4；首要待办是在 8185 上取得实机证据——显示可见的 "time/location" 水印，下一步是对 `buildUploadPayload` 和 H5 canvas 用法做窄读取。

## 完成
- 2026-11-26 03:15-03:16，链 `zt2920-c-h5-watermark` 的 hop6 完成禅道 2920 图片回写（验证图片 fileID=24555，zt_action id=100256，已评论），并清空 `$TEMP/zt2920/`。
- 链路终止，未排下一跳；构建、部署、agent-browser 验证、用户确认以及提交+推送均复用早期各跳，未重跑。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "zt2920_watermark_handoff",
  "source_extraction_id": "8636480e7e67417d8e200320f8bf5f11",
  "version": 1,
  "memory_type": "entities"
}
-->