# C端Token认证链
苏州市房地产检测V3后端仓库（worktree story1546-cend）中把请求头解析为登录信息并写入 SecurityContextHolder 的拦截器与工具链，2026-12-12 定位。

## 拦截器与注册
- `common-utils/.../security/interceptor/HeaderInterceptor.java` 的 `preHandle` 从 header 读 `token`/`user_id`/`user_name`，经 `AuthUtil.getLoginInfo()` 解析；非空则验过期后 `SecurityContextHolder.set(LOGIN_INFO, loginInfo)`，`afterCompletion` 调 `remove()`。
- `common-utils/.../security/config/WebMvcConfig.java` 注册 `HeaderInterceptor`：`addPathPatterns("/**")`、`excludeUrls` 为空、order(-10)，全局生效。
- `common-framework` 的 `report/filter/ReportFilter.java`、`report/config/JimWebMvcConfigurer.java` 也实现/注册 `HandlerInterceptor`（JimuReport 相关）；排查中 `common-framework` 未发现 C 端 token 写入点。

## 常量与工具
- `SecurityConstants`：`AUTHORIZATION_HEADER="authorization"`、`TOKEN_KEY="token"`、`USER_ID_KEY="user_id"`、`USER_NAME_KEY="user_name"`、`LOGIN_INFO="login_info"`。
- `AuthUtil.getLoginInfo()` 委托 `authLogic.getLoginInfo()`；`getCtUserLoginInfo`/`convert2Ct` 把 `UserLoginInfo` 转为 `CtUserLoginInfo` 并填充 realName/phone/idType/idNumber 等扩展字段。
- `SecurityUtils` 经 `SecurityContextHolder` 读取 `userId`/`userName`/`userToken`/`LOGIN_INFO`。

## C端登录入口与待查
- `zhi3-presale/.../leaseContract/contract/controller/LeaseContractCendController.java` 的 `login`（含 `cendLoginService.isSsoMode()` 分支）与 `loginByTicket` 走 `CendLoginService`；`currentUserId()` 注入申请用户ID作 C 端我的租赁隔离键，前端无需传。
- 2026-12-12 已核实（原待确认项）：C端 createToken 签发 TokenType.USER，TokenService.getLoginInfo 支持 USER 分支，getRedisTokenKey 与签发 Redis key 一致，代码层 token 链闭合；SecurityUtils.getAccessToken 从 Authorization header（replaceTokenPrefix 裁剪 Bearer 前缀）与 token header 取 token，兜底 request.getParameter(TokenConstants.REPORT_TOKEN)；AuthUtil.getLoginInfo→AuthLogic→TokenService 委托链一致。运行时 C 端实际发送头是否与解析链一致仍需实机确认。
- 2026-12-12 代码层确认：C端 H5 `统一请求封装` 的 `authHeader()` 发送 `{ Authorization: 'Bearer ' + token }`（token 来自 pinia `useIdentityStore`），与 `SecurityUtils.getAccessToken()` 的 Authorization 头解析一致，发送头与解析链在代码层闭合。
- 2026-12-12 实现确认：Controller `currentUserId()` 与 ServiceImpl `mine()` 均在 Redis/loginInfo 命中失败但 token 有效时，通过 `SecurityUtils.getAccessToken()` 取已裁剪前缀 token，再 `JwtUtils.getUserId()` 读取 user_id claim；Controller 补 JwtUtils/StrUtil import，ServiceImpl 补 JwtUtils import，ServiceImpl 保留异常时 `applicantUserId=null` 不过滤返回全库真实统计的语义。

<!-- MEMORY_FIELDS
{
  "category": "代码架构",
  "name": "C端Token认证链",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "peer_id": "D--repository----------H5",
  "version": 4,
  "memory_type": "entities"
}
-->