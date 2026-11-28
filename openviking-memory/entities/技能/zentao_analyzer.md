---
audit_status: invalid
last_checked: 2026-11-28T14:39:15+08:00
verdict_note: 实机核对 skills/zentao-analyzer/credentials.py-12-13 与 zentao_file.py-38，两处账号均 tiany、密码为同一明文串，与记忆'两处密码值不同'不符；且把 P0 明文凭据位置固化进记忆，隐私合规风险。
---
# zentao-analyzer
zentao-analyzer 是 D:\repository\skills 中的禅道分析技能，存在已确认保留的 P0 明文凭据配置。

## 凭据位置
- zentao-analyzer/credentials.py:13 硬编码禅道账号 tiany 和明文密码 {{ov_privacy:default:viking://~/privacy/credential/deploy_env-suzhufang-c-local#/values/password}}。
- zentao_file.py:69 也硬编码禅道账号 tiany 和明文密码 {{ov_privacy:default:viking://~/privacy/credential/deploy_env-suzhufang-c-local#/values/password}}。

## 用户决定
- 两处密码值不同，用户确认保持现状。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "zentao_analyzer",
  "source_extraction_id": "0c611c0031524ac09cd6e187f7e25a27",
  "version": 1,
  "memory_type": "entities"
}
-->