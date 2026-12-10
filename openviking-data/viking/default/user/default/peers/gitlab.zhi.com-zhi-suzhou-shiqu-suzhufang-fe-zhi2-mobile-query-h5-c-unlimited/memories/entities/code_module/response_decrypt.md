# response decrypt.ts（实体记录）


# response_decrypt.ts
C 端 H5 仓库中的一个 TypeScript 工具模块，用于解密 expand.encrypt 响应载荷。

## 描述
- 实现遵循服务端的 ResponseEncryptAdvice 约定，从 G 端 zhi2-web-admin/src/utils/responseDecrypt.js 移植而来。
- 模块位于 D:\repository\苏住房防汛C端 的 src/utils/responseDecrypt.ts。

## 密码学
- RSA/ECB/PKCS1Padding 解密 AES 密钥，AES/CBC/PKCS5Padding 以零 IV 解密响应体。
- 内嵌的默认私钥可用 VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY 覆盖。
- Base64URL 密文先把 - 替换为 +、_ 替换为 /，并补上 = 填充，再重试 RSA 解密。

## 检测
- 当响应头 x-encrypt 为 true，或响应体含有字符串字段 key 与 data 且没有 code 时，isExpandEncryptedResponse 将其标记为已加密。
- decryptExpandResponse 要求 key 与 data 均为字符串，把解密出的 UTF-8 文本解析为 JSON，并对缺少密钥配置、结构无效、RSA 失败或 AES 失败抛出明确错误。

## C 端差异
- C 端版本用 ESM 导入 crypto-js 与 jsencrypt，而不再依赖 index.html 中的全局 CryptoJS。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "category": "code_module",
  "name": "response_decrypt",
  "source_extraction_id": "4943415a663f41a1852f633e5a08c0bb",
  "version": 1,
  "memory_type": "entities"
}
-->