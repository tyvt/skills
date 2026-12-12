---
decision_id: --0998dfed-bug_fix
source_repo: 昆山市民
commit_sha: 0998dfedc5d6476634bdfe490a0716904d3164ec
created: 2026-11-12
dedup_key: bug_fix:2e4590d836fc68c2
memory_type: bug_fix
---

# feat: 新增响应解密拦截器（参考昆山G端）



- 响应头 x-encrypt 为 true 时，用平台 RSA 私钥解出 AES 密钥，
  再以 AES-CBC/PKCS7（全 0 IV）解密 res.data.data，还原为原始 JSON
- 新增 jsencrypt-polyfill：小程序/Node 无 window 时补齐全局垫片，
  避免 jsencrypt 加载即崩溃（影响 MP-WEIXIN 构建）
- 新增依赖 crypto-js@4.1.1、jsencrypt@3.0.0-rc.1

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->