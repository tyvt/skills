# Summary
2026-12-12 `LeaseContractServiceImpl.java` 的 `mine()` 在 `applicantUserId` 为空时从 `SecurityUtils.getAccessToken()` 取 token 并用 `JwtUtils.getUserId()` 读取 user_id claim，异常时仍置 `applicantUserId=null` 表示不过滤；同时补齐 JwtUtils import，用户确认文件更新成功。
# 2026-12-12 (Saturday) ChatLog:
**assistant [peer=D--repository----------H5]**: Now ServiceImpl `mine()` — add JwtUtils import and the same JWT claim fallback, preserving the isolation guard.
...
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\service\impl\LeaseContractServiceImpl.java has been updated successfully.
**assistant [peer=D--repository----------H5]**: Now update the `mine()` uid block. Let me re-read the exact current text (line numbers shifted by +1).
**user [peer=D--repository----------H5]**: 1901:         // 隔离键取自登录态;无登录态(SSO 未接管/mock)则 null=不过滤,返回全库真实统计
1902:         String applicantUserId = null;
1903:         try {
1904:             if (SecurityUtils.isLogin()) {
1905:                 LoginInfo loginInfo = SecurityUtils.getLoginInfo();
1906:                 Long uid = loginInfo == null ? null : loginInfo.getUserId();
1907:                 applicantUserId = uid == null ? null : String.valueOf(uid);
1908:             }
1909:         } catch (Exception ignore) {
1910:             applicantUserId = null;
1911:         }
1912:
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\service\impl\LeaseContractServiceImpl.java has been updated successfully.
...
**user [peer=D--repository----------H5]**: ...1902:         String applicantUserId = null;
1903:         try {
1904:             if (SecurityUtils.isLogin()) {
1905:                 LoginInfo loginInfo = SecurityUtils.getLoginInfo();
1906:                 Long uid = loginInfo == null ? null : loginInfo.getUserId();
1907:                 applicantUserId = uid == null ? null : String.valueOf(uid);
1908:             }
1909:             // Redis 命中失败但请求带有效 token 时,从已验签 JWT 的 user_id claim 兜底取隔离键。
1910:             if (StrUtil.isBlank(applicantUserId)) {
1911:                 String accessToken = [REDACTED];
1912:                 if (StrUtil.isNotBlank(accessToken)) {
1913:                     String uid = JwtUtils.getUserId(accessToken);
1914:                     if (StrUtil.isNotBlank(uid)) {
1915:                         applicantUserId = uid;
1916:                     }
1917:                 }
1918:             }
1919:         } catch (Exception ignore) {
1920:             applicantUserId = null;
1921:         }
1922:
**assistant [peer=D--repository----------H5]**: All three edits verified. Let me update progress and start the rebuilds in the background per the long-task rule.

<!-- MEMORY_FIELDS
{
  "event_name": "服务实现用户ID兜底修复",
  "goal": "补齐服务兜底",
  "summary": "2026-12-12 `LeaseContractServiceImpl.java` 的 `mine()` 在 `applicantUserId` 为空时从 `SecurityUtils.getAccessToken()` 取 token 并用 `JwtUtils.getUserId()` 读取 user_id claim，异常时仍置 `applicantUserId=null` 表示不过滤；同时补齐 JwtUtils import，用户确认文件更新成功。",
  "ranges": "59,68-75,86-94",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 1,
  "memory_type": "events"
}
-->