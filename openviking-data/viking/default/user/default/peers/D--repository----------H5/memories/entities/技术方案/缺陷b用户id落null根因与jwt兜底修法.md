# 缺陷B用户ID落NULL根因与JWT兜底修法
2026-12-12 诊断6：苏州市区租赁一件事H5 待提交暂存单 APPLICANT_USER_ID 落 NULL、mine 查不到的根因闭合与不破坏隔离的修法。

## 根因链
- JWT 验签可信且含 uid claim：JwtUtils.java:42-48 parseToken 用 setSigningKey(key).parseClaimsJws(token)，签名无效抛异常；TokenService.java:62-79 createToken 把 getUserIdKey()=SecurityConstants.USER_ID_KEY="user_id"（:77/:297）写入 claims（claimsMap.put(getUserIdKey(), loginInfo.getUserId())）；C 端 AuthServiceImpl.java:400-419 createToken 经 SecurityUtils.matchesPassword 后由 RemoteAuthService.getTokenByUsername(username, INNER) 签 user 类型 token。
- 失效点：TokenService.getLoginInfo(String)(:144-167) 解析 JWT 后仅从 Redis getRedisTokenKey(tokenType,token)(:155/:159) 取 LoginInfo，无 JWT claim 兜底，Redis miss→return null；日志 common-framework/target/logs/common-framework/{info,debug,error}.log 检索「获取用户身份信息失败」无命中→token 解析未抛异常，即 Redis 取 LoginInfo 返回 null（非验签失败）。
- 传导链：HeaderInterceptor.preHandle(:31-35) loginInfo 为 null 不 set LOGIN_INFO→SecurityUtils.isLogin()(:103-106) false→Controller currentUserId()(:72-78) 返回 null→建档 dto.setApplicantUserId(null)(:137)、save(:161) 同样 null→DB 落 NULL。
- DB 取证：SELECT ... FROM ZHISHU_PRESALE.T_LEASE_CONTRACT ORDER BY CREATE_TIME DESC LIMIT 15 → 15 行 APPLICANT_USER_ID 全 NULL，最新 2131579917051998209（2026-12-12 10:40:30，APPLICANT_TYPE=1，BIZ_STATE=0）。

## 前端 token 链（排除前端缺 token）
- request.js:11-18 authHeader() 发 Authorization:'[REDACTED] '+token；identity.js:13-17 setLogin 把 token 存 pinia 内存；login/index.vue:37 登录后 setLogin；App.vue:5-21 无 token 跳登录页。
- token 仅内存、刷新丢失；请求均 200（未被 401 清登录态）→请求带 token 到后端，问题在后端 Redis 解析，不在前端。

## 修法与约束
- 可靠修法（不破坏隔离）：在 currentUserId()（LeaseContractCendController.java:72-78）与 mine() 取 uid 处（LeaseContractServiceImpl.java:1901-1910）增加「LOGIN_INFO 为空但 Authorization token 有效时，从已验签 JWT 的 user_id claim 兜底取 uid」；可信来源＝JwtUtils.parseToken 已验签 claim，不依赖 Redis 缓存命中。
- 禁止删除 mine 的 applicantUserId 过滤来「修」（破坏 Story1546 P0①隔离、放行 17 行 NULL applicantType 单据）；不得回退到 tokenType/claim key 假设重查。
- 文件锚点：TokenService.java:62-79(createToken 写 user_id claim)/:135-167(getLoginInfo 失效点 :144-167)/:290-295(getRedisTokenKey)/:297(getUserIdKey)；JwtUtils.java:42-48(parseToken 验签)/:130-132(getValue)；SecurityConstants.java(USER_ID_KEY="user_id"/LOGIN_INFO="login_info")；HeaderInterceptor.java:27-41；SecurityUtils.java:103-106/134-152。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术方案",
  "name": "缺陷B用户ID落NULL根因与JWT兜底修法",
  "source_extraction_id": "4a11a575374b4dc0a62f3da8f20065c7",
  "version": 1,
  "memory_type": "entities"
}
-->