# Summary
2026-12-07，suxiaofu HarmonyOS 应用打包产物上传 AppGallery 时报错误码996（未知异常导致软件包解析失败）。确认根因是包内 HAP 文件名 entry-default-signed.hap 与 pack.info 中 packages[0].name=entry-default 不一致，需让 HAP 文件名与 pack.info 的 name 完全相同。
# 2026-12-07 (Monday) ChatLog:
**user**: 错误码：996，表示：未知异常导致软件包解析失败
...
**assistant**: **结论**：996 根因是包内 HAP 文件名与 `pack.info` 的 `name` 不一致；已将 HAP 由 `entry-default-signed.hap` 改为 `entry-default.hap` 重新打包签名，修正版已交付：`D:\repository\suxiaofu\signed-out\suxiaofu-release-final.app`。

**证据**：包内条目现为 `pack.info` + `entry-default.hap`（与 `packages[0].name=entry-default` 一致）；APP 与内含 HAP 双层 `verify-app success`；SHA256 `56cbbee0…b59775b3e4`。参考 [996 命名不一致案例](https://bbs.itying.com/topic/67db760e0b369e004a850040) 与 [华为官方错误码说明](https://developer.huawei.com/consumer/cn/doc/app/agc-help-package-errorcode-0000002312513009)。

**待定**：请用修正版重新上传；若仍报 996，按官方说明属平台侧未知异常，需提交工单联系华为技术支持。

<!-- MEMORY_FIELDS
{
  "event_name": "HAP文件名不一致根因确认",
  "goal": "确认报错根因",
  "summary": "2026-12-07，suxiaofu HarmonyOS 应用打包产物上传 AppGallery 时报错误码996（未知异常导致软件包解析失败）。确认根因是包内 HAP 文件名 entry-default-signed.hap 与 pack.info 中 packages[0].name=entry-default 不一致，需让 HAP 文件名与 pack.info 的 name 完全相同。",
  "ranges": "19,101-105",
  "source_extraction_id": "79a66c8286344638bef8e59ba352c751",
  "version": 1,
  "memory_type": "events"
}
-->