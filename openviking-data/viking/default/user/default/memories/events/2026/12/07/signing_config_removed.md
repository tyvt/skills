# Summary
The plaintext signingConfig was removed from D:\repository\suxiaofu\build-profile.json5 on 2026-12-07 so hvigor would build an unsigned package.
# 2026-12-07 (Monday) ChatLog:
**assistant**: Root cause confirmed: hvigor's signing task requires IDE-encrypted passwords (tied to DevEco's `material/` vault), while the CLI `hap-sign-tool.jar` accepts plaintext. Since the user gave a plaintext password, I'll switch to the documented CLI signing path: build unsigned HAP/APP, sign with `hap-sign-tool`, verify. First, remove the plaintext signingConfig so hvigor builds unsigned.
**user**: The file D:\repository\suxiaofu\build-profile.json5 has been updated successfully.
**user**: The file D:\repository\suxiaofu\build-profile.json5 has been updated successfully.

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