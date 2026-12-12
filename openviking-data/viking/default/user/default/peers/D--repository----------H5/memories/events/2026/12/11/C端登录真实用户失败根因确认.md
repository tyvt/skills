# Summary
2026-12-11 诊断确认：C端登录用真实凭据失败的根因是凭据用户名仅存在于 presale 本地达梦库 172.9.3.1:5236，而用户查询 getByUserName 与令牌签发 getTokenByUsername 经 Feign 访问 common-framework 用户库 172.9.1.1（苏住房dev），后者无此用户。修复方向未定：方案B 从 presale 本地数据源查 SYS_USER 并在本地签 token（需改代码），或数据修复在 common-framework 库建号（免改代码重编译，更贴合“创建用户、用真实用户登录”目标）；因成本警告升级，两者均需新会话聚焦处理。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=D--repository----------H5]**: I've spent too long diagnosing. Decisive facts: `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}` exists in presale's own DB (172.9.3.1:5236), but both user lookup and token issuance go through Feign to a common-framework that can't find it. I'll implement the handoff's direction (B): query SYS_USER from presale's local datasource and sign the token locally. Let me verify the needed beans/APIs exist in presale.
...
**assistant [peer=D--repository----------H5]**: I've diagnosed enough. Root cause: `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}` exists in presale's own DB (172.9.3.1) but not in common-framework's user DB (172.9.1.1 / 苏住房dev), which is what `getByUserName` and `getTokenByUsername` query. The cleanest fix matching the original goal ("create a user, test with real user") is to create the account in common-framework's DB — a data fix, no code change or recompile. Let me verify that DB's table structure first.
**user [peer=D--repository----------H5]**: | TOTAL |
|---|
| 35003 |
(1 rows, 4ms)

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录真实用户失败根因确认",
  "goal": "确认登录失败根因",
  "summary": "2026-12-11 诊断确认：C端登录用真实凭据失败的根因是凭据用户名仅存在于 presale 本地达梦库 172.9.3.1:5236，而用户查询 getByUserName 与令牌签发 getTokenByUsername 经 Feign 访问 common-framework 用户库 172.9.1.1（苏住房dev），后者无此用户。修复方向未定：方案B 从 presale 本地数据源查 SYS_USER 并在本地签 token（需改代码），或数据修复在 common-framework 库建号（免改代码重编译，更贴合“创建用户、用真实用户登录”目标）；因成本警告升级，两者均需新会话聚焦处理。",
  "ranges": "18,29-30",
  "source_extraction_id": "b6abadc2fc7e4801aaf39cf50cc185f2",
  "version": 1,
  "memory_type": "events"
}
-->