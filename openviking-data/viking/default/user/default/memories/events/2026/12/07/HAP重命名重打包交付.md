# Summary
2026-12-07，为修复错误码996，将 suxiaofu 应用包内 HAP 由 entry-default-signed.hap 重命名为 entry-default.hap，并以 --replace-pack-info false 重新打包、用 hap-sign-tool.jar 重新签名，交付修正版 D:/repository/suxiaofu/signed-out/suxiaofu-release-final.app（29003 字节，SHA256 56cbbee013a776965f47a282cb2d4d2aa71b895279f728de6cee8db59775b3e4）。包内条目为 pack.info + entry-default.hap，与 packages[0].name=entry-default 一致，APP 与内含 HAP 双层 verify-app success；待用户用修正版重新上传验证。
# 2026-12-07 (Monday) ChatLog:
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
12-07 12:19:28.397  INFO - Start sign-app
12-07 12:19:28.758  INFO - sign-app success
=== entries ===
pack.info
entry-default.hap
=== verify app ===
12-07 12:19:29.168  INFO - Start verify-app
12-07 12:19:29.316  INFO - Digest verify result: true, DigestAlgorithm: SHA-256
12-07 12:19:29.321  INFO - verify-app success
=== verify inner hap ===
12-07 12:19:29.747  INFO - Start verify-app
12-07 12:19:29.941  INFO - Digest verify result: true, DigestAlgorithm: SHA-256
12-07 12:19:29.971  INFO - verify-app success

[exit code: 0]
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
56cbbee013a776965f47a282cb2d4d2aa71b895279f728de6cee8db59775b3e4  /tmp/suxiaofu-appfix/final.app
56cbbee013a776965f47a282cb2d4d2aa71b895279f728de6cee8db59775b3e4  D:/repository/suxiaofu/signed-out/suxiaofu-release-final.app
-rwxrwxrwx 1 Administrators None    29003 Dec  7 12:19 D:/repository/suxiaofu/signed-out/suxiaofu-release-final.app

[exit code: 0]
**user**: Presented D:\repository\suxiaofu\signed-out\suxiaofu-release-final.app
**assistant**: **结论**：996 根因是包内 HAP 文件名与 `pack.info` 的 `name` 不一致；已将 HAP 由 `entry-default-signed.hap` 改为 `entry-default.hap` 重新打包签名，修正版已交付：`D:\repository\suxiaofu\signed-out\suxiaofu-release-final.app`。

**证据**：包内条目现为 `pack.info` + `entry-default.hap`（与 `packages[0].name=entry-default` 一致）；APP 与内含 HAP 双层 `verify-app success`；SHA256 `56cbbee0…b59775b3e4`。参考 [996 命名不一致案例](https://bbs.itying.com/topic/67db760e0b369e004a850040) 与 [华为官方错误码说明](https://developer.huawei.com/consumer/cn/doc/app/agc-help-package-errorcode-0000002312513009)。

**待定**：请用修正版重新上传；若仍报 996，按官方说明属平台侧未知异常，需提交工单联系华为技术支持。

<!-- MEMORY_FIELDS
{
  "event_name": "HAP重命名重打包交付",
  "goal": "修复并重新交付",
  "summary": "2026-12-07，为修复错误码996，将 suxiaofu 应用包内 HAP 由 entry-default-signed.hap 重命名为 entry-default.hap，并以 --replace-pack-info false 重新打包、用 hap-sign-tool.jar 重新签名，交付修正版 D:/repository/suxiaofu/signed-out/suxiaofu-release-final.app（29003 字节，SHA256 56cbbee013a776965f47a282cb2d4d2aa71b895279f728de6cee8db59775b3e4）。包内条目为 pack.info + entry-default.hap，与 packages[0].name=entry-default 一致，APP 与内含 HAP 双层 verify-app success；待用户用修正版重新上传验证。",
  "ranges": "90-105",
  "source_extraction_id": "79a66c8286344638bef8e59ba352c751",
  "version": 1,
  "memory_type": "events"
}
-->