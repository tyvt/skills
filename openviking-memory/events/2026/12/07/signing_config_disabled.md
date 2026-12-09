# Summary
On 2026-12-07, build-profile.json5 was changed to signingConfigs=[] and the product signingConfig line was removed after plaintext password in signingConfigs caused hvigor 00303116.
# 2026-12-07 (Monday) ChatLog:
**user**: ...20 | - `build-profile.json5` 当前 signingConfigs=[]、product 已移除 signingConfig 行（明文密码方案在 hvigor 报 00303116 要求≥32位加密密码，已放弃）。...
...
**user**: ...jar CLI 用；不能写进 build-profile.json5/.sign/sign-config.json5（hvigor 要求 IDE 加密密文≥32位）。
35 | - 构建环境变量必须设置：DEVECO_SDK_HOME="D:/DevEco Studio/sdk"（Windows 正斜杠格式）；...
...
**user**: ...json5 的 signingConfigs 或 .sign/sign-config.json5：hvigor 调用 DecipherUtil.decryptPwd 要求密文≥32位偶数长度，必报 00303116。...

<!-- MEMORY_FIELDS
{
  "event_name": "signing_config_disabled",
  "goal": "Disable signing config",
  "summary": "On 2026-12-07, build-profile.json5 was changed to signingConfigs=[] and the product signingConfig line was removed after plaintext password in signingConfigs caused hvigor 00303116.",
  "ranges": "17,26,40",
  "source_extraction_id": "7faddee8e1034138b4db69d930834372",
  "version": 1,
  "memory_type": "events"
}
-->