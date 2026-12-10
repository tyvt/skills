
# 摘要
2026-12-07，从 D:\repository\suxiaofu\build-profile.json5 移除了明文 signingConfig，使 hvigor 构建未签名包。
# 2026-12-07（星期一）ChatLog：
**assistant**：根本原因已确认：hvigor 的签名任务需要 IDE 加密密码（绑定 DevEco 的 `material/` vault），而 CLI 的 `hap-sign-tool.jar` 接受明文。既然用户给了明文密码，我改用文档化的 CLI 签名路径：构建未签名 HAP/APP，用 `hap-sign-tool` 签名，再验证。先移除明文 signingConfig 让 hvigor 构建未签名包。
**user**：文件 D:\repository\suxiaofu\build-profile.json5 已成功更新。
**user**：文件 D:\repository\suxiaofu\build-profile.json5 已成功更新。


<!-- MEMORY_FIELDS
{
  "event_name": "signing_config_removed",
  "goal": "Remove plaintext signing config",
  "summary": "The plaintext signingConfig was removed from D:\\repository\\suxiaofu\\build-profile.json5 on 2026-12-07 so hvigor would build an unsigned package.",
  "ranges": "137-140",
  "source_extraction_id": "f53ddcd6097d42e9a753bcd439160004",
  "version": 1,
  "memory_type": "events"
}
-->