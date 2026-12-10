---
decision_id: -G--f9a97bea
source_repo: 苏找房G端
commit_sha: f9a97bea73a860ded90fce905464ae0e7cf27d4b
created: 2026-11-12
dedup_key: 053aa51a77b82d9b
---

# fix(security): getToken 接口增加 AES 密文校验(VUL-20261104155309778683)



- 新增 src/utils/getTokenCipher.js：AES/CBC/Pkcs7 生成 cipherText(明文 时间戳|nonce)
- src/api/system.js getRegisterToken 改为 params 携带 cipherText
- src/views/login.vue register() 增加密文生成失败兜底提示
- 三份 .env 增加 VUE_APP_GET_TOKEN_AES_KEY/IV
- package.json 新增 crypto-js 依赖

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->