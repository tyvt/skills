---
decision_id: estate-manage/common-framework-e0ac1255
source_repo: estate-manage/common-framework
commit_sha: e0ac12557f0226d70d97f76d7e4e0c7190654ae6
created: 2026-06-08
dedup_key: 250f0c7244626d62
---

# fix(auth): 修复E证通实名认证解密信息获取问题



- 使用getDecryptedName()和getDecryptedIdNum()方法获取解密信息
- 添加idType字段获取和空值校验
- 记录E证通核验结果日志
- 将用户实名信息中的证件类型改为动态获取的idType
- 更新实名认证记录中的证件类型字段

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->