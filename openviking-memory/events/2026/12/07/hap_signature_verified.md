# 摘要
# Summary
On 2026-12-07, the signed HAP passed signature verification with SHA-256 digest and SHA384withECDSA; the release certificate is valid from 2026-12-07 11:28:32 to 2029-12-07 11:28:32 under the Huawei CBG Developer Relations CA G2 chain.
# 2026-12-07 (Monday) ChatLog:
**user**: ...12-07 11:59:24.093  INFO - Start verify-app
12-07 11:59:24.094  ERROR -
ERROR: 11011008 Check param failed
Error Message: Param {outProfile} is required, but can not be found

* Try the following:
 > Please input required param

===== APP pack tool usage =====
���� JavaFX Ӧ�ó����������չjavafx.application.Application

[exit code: 0]
**assistant**: Need `-outProfile` for verify. Let me verify properly and find how to build the `.app` pack — likely via hvigor's `assembleApp` task which packages signed HAPs.
**user**: [cwd: resolvedFrom="D:\\repository\\suxiaofu"; cwdSource="workingDirectory"]
12-07 11:59:27.763  INFO - Validity: 2026-12-07 11:28:32 ~ 2029-12-07 11:28:32
12-07 11:59:27.763  INFO - SHA256: F0:5B:BD:E9:41:98:2B:39:3C:C5:A7:9E:0E:BC:52:1C:A3:D8:83:A2:AE:7D:EE:B2:31:B1:32:6F:D8:60:70:C6
12-07 11:59:27.763  INFO - Signature Algorithm: SHA384withECDSA
12-07 11:59:27.763  INFO - Key: EC, key length: 256 bits
12-07 11:59:27.763  INFO - Cert Version: V3
12-07 11:59:27.763  INFO - +++++++++++++++++++++++++++certificate #2 +++++++++++++++++++++++++++++++
12-07 11:59:27.763  INFO - Subject: CN=Huawei CBG Developer Relations CA G2, OU=Huawei CBG, O=Huawei, C=CN
12-07 11:59:27.763  INFO - Issuer: CN=Huawei CBG Root CA G2, OU=Huawei CBG, O=Huawei, C=CN
12-07 11:59:27.763  INFO - SerialNumber: 5e6b835db5a9381f
12-07 11:59:27.763  INFO - Validity: 2020-07-09 10:04:24 ~ 2030-07-07 10:04:24
12-07 11:59:27.763  INFO - SHA256: 0D:AA:8A:96:5B:51:53:12:4F:79:D4:B4:23:78:D0:AC:2F:55:36:AC:B5:FC:E1:92:4F:43:72:3E:97:58:71:80
12-07 11:59:27.763  INFO - Signature Algorithm: SHA384withECDSA
12-07 11:59:27.763  INFO - Key: EC, key length: 384 bits
12-07 11:59:27.763  INFO - Cert Version: V3
12-07 11:59:27.763  INFO - version is: 2, number of block is: 1
12-07 11:59:27.765  INFO - Digest verify result: true, DigestAlgorithm: SHA-256
12-07 11:59:27.794  INFO - verify permission sign success.
12-07 11:59:27.796  INFO - Write certificate chain success!
12-07 11:59:27.800  INFO - verify: Verify success
12-07 11:59:27.800  INFO - verify-app success

[exit code: 0]


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "event_name": "hap_signature_verified",
  "goal": "Verify signed HAP signature",
  "summary": "On 2026-12-07, the signed HAP passed signature verification with SHA-256 digest and SHA384withECDSA; the release certificate is valid from 2026-12-07 11:28:32 to 2029-12-07 11:28:32 under the Huawei CBG Developer Relations CA G2 chain.",
  "ranges": "24-38",
  "source_extraction_id": "cd7029fe038c4e63b4506ea212daaff5",
  "version": 1,
  "memory_type": "events"
}
-->