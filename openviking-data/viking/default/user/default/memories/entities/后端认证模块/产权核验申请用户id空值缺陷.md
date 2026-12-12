# 产权核验申请用户ID空值缺陷
2026-12-12 对后端仓库 C 端产权核验/租赁记录 applicantUserId 持续为 NULL 的排查结论与运行时证据。

## 代码层结论
- 2026-12-12 排除 tokenType 不匹配假设：C 端 createToken（AuthServiceImpl.java:403/:442）签发 TokenType.USER，TokenService.getLoginInfo 支持 USER 分支，getRedisTokenKey 与签发 Redis key 一致，缺陷B根因范围进一步收窄。
- LeaseContractCendController.java currentUserId()（源码 :74-94）先判 SecurityUtils.isLogin()/getLoginInfo()，未命中则从 header 取 accessToken 并用 JwtUtils.getUserId 读 JWT user_id claim 兜底（异常吞掉返回 null）；propertyRightVerification(:150-155)/save(:175-179) 注入 applicantUserId 仍出现 NULL。
- 兜底原语为 JwtUtils.getUserId() + SecurityUtils.getAccessToken()；曾怀疑 C 端 token 未携带 USER_ID_KEY claim 导致兜底取不到 uid（未证实）。
- 2026-12-12 补充查证兜底依赖：common-gateway 与 common-utils 的 SecurityConstants 均在 :27 定义 USER_ID_KEY="user_id"；两处 JwtUtils 均在 :31 定义 createToken(Map<String, Object> claims)，并在 :89/:99 以 getValue(claims, SecurityConstants.USER_ID_KEY) 读取 user_id；common-gateway JwtUtils（common-gateway/src/main/java/com/zhishu/gateway/common/core/utils/JwtUtils.java）的 getToken(claims) 取 SecurityConstants.TOKEN_KEY。

## 运行时证据
- 2026-12-12 DB 查证：近期 C端 lease_contract 记录（如 2131579917051998209、2131572615083307010、2131572550906261505）APPLICANT_USER_ID 均为 NULL、APPLICANT_TYPE=1、BIZ_STATE=0；后端日志未见 token 解析失败记录，运行时 NULL 根因仍未最终定位。
- 2026-12-12 浏览器 pinia identity store 查证：身份对象 $id=identity、applicantType="1"、token 存在（已脱敏）、userId="2094740000000000001"、userName="C*******"；token 与 userId 均存在于 store 中，NULL uid 并非由前端身份 store 丢失 token 直接造成。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "产权核验申请用户ID空值缺陷",
  "source_extraction_id": "da8968b244244534b7fc9a3daac53dae",
  "version": 1,
  "memory_type": "entities"
}
-->