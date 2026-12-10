
# 摘要
D:\repository\suxiaofu 处的 HarmonyOS 项目从基于 IDE 的签名切换为使用 hap-sign-tool.jar 的命令行签名，因为 hvigor 的签名任务需要 IDE 加密、与设备绑定的密码，而 hap-sign-tool 接受明文密码。
# 2026-12-07（星期一）聊天记录：
**assistant**: 根因已确认：hvigor 的签名任务需要 IDE 加密的密码（与 DevEco 的 material/ 保险库绑定），而命令行 hap-sign-tool.jar 接受明文。由于用户给出了明文密码，我将切换到有文档说明的命令行签名路径：构建未签名的 HAP/APP，用 hap-sign-tool 签名，再验证。首先移除明文 signingConfig，让 hvigor 构建未签名包。
**user**: 文件 D:\repository\suxiaofu\build-profile.json5 已成功更新。


<!-- MEMORY_FIELDS
{
  "event_name": "cli_signing_adopted",
  "goal": "Adopt CLI signing",
  "summary": "The HarmonyOS project at D:\\repository\\suxiaofu switched from IDE-based signing to CLI signing with hap-sign-tool.jar, because hvigor's signing task requires IDE-encrypted, device-bound passwords while hap-sign-tool accepts plaintext passwords.",
  "ranges": "137-138",
  "source_extraction_id": "f53ddcd6097d42e9a753bcd439160004",
  "version": 1,
  "memory_type": "events"
}
-->