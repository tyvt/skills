---
decision_id: -C--064644e3-bug_fix
source_repo: 苏住房防汛C端
commit_sha: 064644e39018be6b169f22b1cccf02e231515cfc
created: 2026-11-09
dedup_key: bug_fix:ed2bd5e5ba21e043
memory_type: bug_fix
---

# fix(portal): 我的页用户信息改用登录接口返回结果，不再调用C端profile接口



管理端登录接口 /v2.0/security/auth/login 已返回完整用户信息
(nickName/userName/userId/phone/roles…)，此前「我的」页仍调用 C 端
profile 接口(/v2.0/security/ctAuth/profile)取用户信息，属跨端误用。

- request.ts: 新增登录用户信息本地缓存 setLoginUser/getLoginUser/clearLoginUser
- flood.ts: 登录成功后缓存登录返回的用户信息(合并 user 与扁平 data，剔除 token)；
  注销时清空
- portalData.ts: fetchMine 改用本地登录用户信息，去掉 queryUser(profile) 调用
- 补充单测：缓存读写、fetchMine 取登录用户信息

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->