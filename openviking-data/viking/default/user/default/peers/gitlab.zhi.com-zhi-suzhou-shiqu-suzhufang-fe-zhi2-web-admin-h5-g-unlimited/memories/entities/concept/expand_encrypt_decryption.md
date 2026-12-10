# 摘要
# expand.encrypt response decryption
The expand.encrypt scheme protects API response bodies with a hybrid RSA and AES flow shared by the G-end and C-end Suzhufang projects.
## Algorithm
- RSA/ECB/PKCS1Padding decrypts the AES key from the response key field.
- The decrypted AES key is 16 bytes, so AES-128-CBC is used rather than AES-256.
- AES/CBC/PKCS5Padding (PKCS7) with an all-zero IV (00000000000000000000000000000000) decrypts the data field.
- tryRsaDecrypt retries base64url-normalized ciphertext (dash to plus, underscore to slash, padding restored).
- A response is treated as encrypted when header x-encrypt equals true or the body has string key and data fields with no code.
## Key Handling
- The private key is resolved from VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY, falling back to an embedded default base64 private key shipped in the source.
- Both PKCS8 and PKCS1 PEM formats are tried until JSEncrypt loads a valid private key; the RSA decryptor is then cached.
- The C-end src/utils/responseDecrypt.ts uses ESM imports of crypto-js and jsencrypt instead of relying on index.html globals.
## Implementation Notes
- Browser Web Crypto API cannot perform RSA PKCS1-v1_5 decryption and reports an unrecognized algorithm name.
- A self-contained offline HTML decryptor needs inlined CryptoJS plus a pure-JS BigInt RSA implementation.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "concept",
  "name": "expand_encrypt_decryption",
  "source_extraction_id": "23d4304c3a984b68b991bdc4753a44a8",
  "version": 1,
  "memory_type": "entities"
}
-->