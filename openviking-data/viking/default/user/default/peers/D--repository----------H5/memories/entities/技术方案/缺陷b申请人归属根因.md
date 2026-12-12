# 缺陷B申请人归属根因
2026-12-12 定位的缺陷B：C端建档 applicantUserId=NULL 导致 mine 查不到暂存单，根因是登录态未写入 SecurityContextHolder。

## 根因链路
- LeaseContractCendController.java:72-78 currentUserId()：!SecurityUtils.isLogin() 返回 null；否则 LoginInfo li=SecurityUtils.getLoginInfo()，返回 li==null?null:li.getUserId()。
- SecurityUtils.java:103-106 isLogin() = SecurityContextHolder.get(SecurityConstants.LOGIN_INFO, LoginInfo.class) != null；currentUserId 依赖 Spring SecurityContextHolder 的 LOGIN_INFO。
- C端 token 登录态存于 pinia 内存并经 Authorization 头（src/api/request.js:11-18）发后端，但未写入 SecurityContextHolder → isLogin()=false → uid=null → 建档落 NULL。
- Controller:136-137（propertyRightVerification）与 :160-161（save）注入 applicantUserId=currentUserId()。

## DB 与查询证据
- 暂存单 LEASE_CONTRACT_ID=2131579917051998209 落库 APPLICANT_USER_ID=NULL / APPLICANT_TYPE=1 / BIZ_STATE=0 / APPROVE_STATE=NULL。
- mineBaseWrapper（LeaseContractServiceImpl.java:1966-1975）在 applicantUserId 非空时 eq(applicantUserId)，NULL 归属单必被排除 → mine 返回 0。
- 建档落点 ServiceImpl:244-263（applicantUserId :256、bizState :257）；save 时 applicantUserId 仅非 null 才更新（:763-764）。

## 修复方向与红线
- 可选修法：(a) 修 C端登录态写入 SecurityContextHolder 的链路；(b) 建档/save 时 uid 为空用其它可信标识兜底；(c) 仅让本次验证单可查（不破坏隔离 P0①、不放行 NULL 全库）。
- 禁止简单删除 mine 的 applicantUserId 过滤来「修复」——会破坏 Story1546 P0①隔离，放行 17 行 NULL applicantType 单据。
- 待查下一步：C端登录拦截器/过滤器如何解析 token（是否写入 SecurityContextHolder 的 LOGIN_INFO、写的是哪种 LoginInfo 子类），再决定修法。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术方案",
  "name": "缺陷B申请人归属根因",
  "source_extraction_id": "0d09698485214af4865f4a4d0870894f",
  "version": 1,
  "memory_type": "entities"
}
-->