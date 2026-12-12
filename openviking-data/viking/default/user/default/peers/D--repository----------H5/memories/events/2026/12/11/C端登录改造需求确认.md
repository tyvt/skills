# Summary
用户在 cend-login-realuser 任务中要求完成 C 端登录改造：按登录用户 ID 存申请人 ID 并用 applicant_user_id 隔离 mine 列表；非生产环境用账号密码+图形验证码登录，仅生产环境用苏服办 SSO；前端补登录页与跳转并删除 mock，用真实用户测试。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: ...处于步骤边界（edit 已落地、后台编译在跑、编译结果未确认）。

## 原始目标（沿用 hop1–hop24，逐字）
- 「还是有数据applicantType没洗是Null」「C端应该根据是不是自己发起的备案申请来过滤这个列表吧？如果没有applicantType，说明这个用户不该看到这条数据」「这样不对啊，应该按照登录用户来，把登录用户的ID存到申请人ID里面，根据申请人ID过滤啊」「先加一下C端用户的登录页面，然后生成一个用户，用真实用户测试，不要再折腾Mock逻辑，mock逻辑都要删除的」「账号密码加图形验证码，只有生产环境使用苏服办sso，其余环境均使用账号密码登录，前端补对应页面和跳转逻辑」。...

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录改造需求确认",
  "goal": "明确C端登录改造需求",
  "summary": "用户在 cend-login-realuser 任务中要求完成 C 端登录改造：按登录用户 ID 存申请人 ID 并用 applicant_user_id 隔离 mine 列表；非生产环境用账号密码+图形验证码登录，仅生产环境用苏服办 SSO；前端补登录页与跳转并删除 mock，用真实用户测试。",
  "ranges": "17-18",
  "source_extraction_id": "34d52c4bef4f4863a7b46d00830c9055",
  "version": 1,
  "memory_type": "events"
}
-->