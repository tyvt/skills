# Summary
2026-12-12 `LeaseContractCendController.java` 的 `currentUserId()` 增加 JWT 兜底：登录态为空时从 `SecurityUtils.getAccessToken()` 取已裁剪前缀 token，再用 `JwtUtils.getUserId(accessToken)` 解析 uid；同时补齐 JwtUtils/StrUtil import，用户确认文件更新成功。
# 2026-12-12 (Saturday) ChatLog:
**assistant [peer=D--repository----------H5]**: Defect A applied. Now defect B — Controller fallback. Adding the JwtUtils import and updating `currentUserId()`.
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\controller\LeaseContractCendController.java has been updated successfully.
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\controller\LeaseContractCendController.java has been updated successfully.
**assistant [peer=D--repository----------H5]**: Controller now uses `StrUtil` — need to add that import.
**user [peer=D--repository----------H5]**: The file D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\src\main\java\com\zhishu\presale\leaseContract\contract\controller\LeaseContractCendController.java has been updated successfully.
...
**user [peer=D--repository----------H5]**: == Vue 200 ==
      setTimeout(() => uni.redirectTo({ url: '/pages/leaseContract/index' }), 600)
== Controller currentUserId ==
  73:     /** 当前登录用户ID(未登录返回null) */
  74:     private Long currentUserId() {
  75:         if (SecurityUtils.isLogin()) {
  76:             LoginInfo loginInfo = SecurityUtils.getLoginInfo();
  77:             if (loginInfo != null && loginInfo.getUserId() != null) {
  78:                 return loginInfo.getUserId();
  79:             }
  80:         }
  81:         // Redis 命中失败但 token 有效时,从已验签 JWT 的 user_id claim 兜底取 uid。
  82:         try {
  83:             String accessToken = [REDACTED];
  84:             if (StrUtil.isNotBlank(accessToken)) {
  85:                 String uid = JwtUtils.getUserId(accessToken);
  86:                 if (StrUtil.isNotBlank(uid)) {
  87:                     return Long.valueOf(uid);
  88:                 }
  89:             }
  90:         } catch (Exception ignore) {
  91:             // 验签失败/非法 token 维持未登录语义,返回 null
== ServiceImpl mine fallback ==...

<!-- MEMORY_FIELDS
{
  "event_name": "控制器用户ID兜底修复",
  "goal": "补齐控制器兜底",
  "summary": "2026-12-12 `LeaseContractCendController.java` 的 `currentUserId()` 增加 JWT 兜底：登录态为空时从 `SecurityUtils.getAccessToken()` 取已裁剪前缀 token，再用 `JwtUtils.getUserId(accessToken)` 解析 uid；同时补齐 JwtUtils/StrUtil import，用户确认文件更新成功。",
  "ranges": "53-58,77-85",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 1,
  "memory_type": "events"
}
-->