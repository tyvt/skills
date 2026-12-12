---
decision_id: -V3/zhi2-web-admin-9c9eec37-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: 9c9eec37f98ef8207dc24c9cdd0654c799be37c8
created: 2026-11-02
dedup_key: bug_fix:86f913c589de09de
memory_type: bug_fix
---

# fix(register): 机构注册/企业注册返回首页按来源原路返回门户(#5995)



对外门户(9001)的机构注册入口按 registerUrl 整页跳转到管理端(9002)注册单页，
注册单页原来的返回首页只做站内 \.replace('/login')，导致停留在 9002
登录/注册页而不是用户最初进入的 9001 门户。

- 新增 src/utils/portalBack.js：解析原路返回目标——同协议跨源 referrer 优先，
  否则取参数配置 sys.portal.index.url，最后兜底站内 /login。
- InstitutionRegisterPage.finishRegister、companyRegister.goLogin 改用该逻辑，
  返回首页/取消/完成均整页回跳来源门户。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->