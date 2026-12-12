# 防汛C端加密验证码实现
防汛 C 端登录的 AES 加解密、验证码获取和响应解密实现要点。

## AES实现
- `src/utils/aes.ts` 用 AES-256-CBC、PKCS7 padding、Base64 输出；对齐后端 `com.zhishu.common.core.utils.AESUtil` 的 AES/CBC/PKCS5Padding（16 字节块下等价于 PKCS7）。
- AES 常量为 `key = 'A-16-Byte-keyValA-16-Byte-keyVal'`（32 字节，AES-256）、`iv = 'A-16-Byte-String'`（16 字节）；`aesEncrypt`/`aesDecrypt` 使用 crypto-js 与 UTF-8 解析。
- crypto-js 替代手写 AES，因手写 `initTables` 从 2 起循环导致 `SBOX[1]` 缺失、密文与后端不一致；问题记录于 `plan/bug-login-aes-mismatch-20261117.md`。

## 请求与响应
- `src/utils/request.ts` 对 `/v2.0/security/auth/userLogin`、`/v2.0/security/auth/companyLogin` 跳过 authorization；网关验证码用 `GET /v2.0/code` 获取，启用条件为 `body.captchaOnOff !== false` 且 `body.uuid`、`body.data` 均真值。
- `src/utils/responseDecrypt.ts` 解包响应：RSA/ECB/PKCS1Padding 解密 AES key，再用 AES/CBC/PKCS5Padding（PKCS7）、全零 IV 解密 body。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "防汛C端加密验证码",
  "source_extraction_id": "35091fc2d11848448cf558fd3620352b",
  "version": 1,
  "memory_type": "entities"
}
-->