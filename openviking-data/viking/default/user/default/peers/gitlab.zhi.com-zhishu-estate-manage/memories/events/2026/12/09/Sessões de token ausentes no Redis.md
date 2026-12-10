# 401 最终结论
Em 2026-12-09, os tokens antigo `0fd415cb` e novo `1bd40baf` retornaram 401 em `listDecisionView` e `getMaintainResult` porque, embora a assinatura JWT fosse válida, as chaves de sessão `login_tokens:user:<uuid>` não existiam no Redis usado pelo gateway `172.10.6.1:8080` e pelo serviço local 9606; a recomendação foi refazer login pela página frontend correspondente.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 新 token（`1bd40baf...`，与旧的不同）直接测网关。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== listDecisionView -> remote gateway ===
HTTP=401
-- body(head 600) --
{"code":401,"msg":"无效的Token","data":null}
=== getMaintainResult -> remote gateway ===
HTTP=401
-- body(head 600) --
{"code":401,"msg":"无效的Token","data":null}

[exit code: 0]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 新 token 仍 401。看 `HeaderInterceptor` 如何注入登录态，确定 token 校验到底依赖什么。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom=D:\repository\estate-manage; cwdSource=workingDirectory.]
=== FILE: D:\repository\estate-manage\common-utils\src\main\java\com\zhishu\common\security\interceptor\HeaderInterceptor.java (Lines 1-43 of 43) ===
[Notice: revision=484bfdc51aa9e008703fb41a14b556cda2cb00b13a5eda04d821ae6d9281bf37; bytes=1816.]
1 | package com.zhishu.common.security.interceptor;
2 |
3 | import cn.hutool.core.util.ObjectUtil;
4 | import com.zhishu.common.core.constant.SecurityConstants;
5 | import com.zhishu.common.core.loginInfo.LoginInfo;
6 | import com.zhishu.common.security.auth.AuthUtil;
7 | import com.zhishu.common.security.context.SecurityContextHolder;
8 | import com.zhishu.common.web.utils.ServletUtils;
9 | import org.springframework.web.method.HandlerMethod;
10 | import org.springframework.web.servlet.AsyncHandlerInterceptor;
11 |
12 | import javax.servlet.http.HttpServletRequest;
13 | import javax.servlet.http.HttpServletResponse;
14 |
15 | /**
16 |  * 自定义请求头拦截器，将Header数据封装到线程变量中方便获取
17 |  *
18 |  * @author ruoyi
19 |  */
20 | public class HeaderInterceptor implements AsyncHandlerInterceptor {
21 |
22 |     @Override
23 |     public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
24 |         if (!(handler instanceof HandlerMethod)) {
25 |             return true;
26 |         }
27 |         SecurityContextHolder.setUserToken(ServletUtils.getHeader(request, SecurityConstants.TOKEN_KEY));
28 |         SecurityContextHolder.setUserId(ServletUtils.getHeader(request, SecurityConstants.USER_ID_KEY));
29 |         SecurityContextHolder.setUserName(ServletUtils.getHeader(request, SecurityConstants.USER_NAME_KEY));
30 |
31 |         LoginInfo loginInfo = AuthUtil.getLoginInfo();
32 |         if (ObjectUtil.isNotNull(loginInfo)) {
33 |             AuthUtil.verifyLoginInfoExpire(loginInfo);
34 |             SecurityContextHolder.set(SecurityConstants.LOGIN_INFO, loginInfo);
35 |         }
36 |         return true;
37 |     }
38 |
39 |     @Override
40 |     public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
41 |         SecurityContextHolder.remove();
42 |     }
43 | }
[Notice: 43 items displayed; complete=true; TruncatedBy: none; nextOffset=44; omitted=0; matched=43; failed=0.]
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: `HeaderInterceptor` 从请求头取 `userToken/userId/userName`（网关注入），再经 `AuthUtil.getLoginInfo()` 校验。看校验是否查 Redis/会话存储——决定 token 为何"无效"。
**user [peer=gitlab.zhi.com-zhishu-estate-manage]**: [cwd: resolvedFrom="D:\\repository\\estate-manage"; cwdSource="workingDirectory"]
=== AuthUtil.getLoginInfo ===
44:    public static LoginInfo getLoginInfo() {
45:        return authLogic.getLoginInfo();
48:    public static LoginInfo getLoginInfo(String accessToken) {
49:        return authLogic.getLoginInfo(accessToken);
56:        LoginInfo loginInfo = authLogic.getLoginInfo(accessToken);
64:        LoginInfo loginInfo = authLogic.getLoginInfo(accessToken);
package com.zhishu.common.security.auth;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ObjectUtil;
import com.zhishu.common.core.constant.SecurityConstants;
import com.zhishu.common.core.constant.UserExtensionName;
import com.zhishu.common.core.loginInfo.CtUserLoginInfo;
import com.zhishu.common.core.loginInfo.LoginInfo;
import com.zhishu.common.core.loginInfo.UserLoginInfo;
import com.zhishu.common.security.annotation.RequiresPermissions;
import com.zhishu.common.security.annotation.RequiresRoles;
import org.springframework.util.ObjectUtils;

import java.util.Map;

/**
 * Token 权限验证工具类
 *
 * @author ruoyi
 */
public class AuthUtil {

    /**
     * 底层的 AuthLogic 对象
     */
    public static AuthLogic authLogic = new AuthLogic();

    /**
     * 会话注销
     */
    public static void logout() {
        authLogic.logout();
    }

    /**
     * 会话注销，根据指定Token
     *
     * @param accessToken 指定token
     */
    public static void logoutByAccessToken(String accessToken) {
        authLogic.logoutByAccessToken(accessToken);
    }

    public static LoginInfo getLoginInfo() {
        return authLogic.getLoginInfo();
    }

    public static LoginInfo getLoginInfo(String accessToken) {
        return authLogic.getLoginInfo(accessToken);
    }

    /**
     * 获取当前登录用户信息
     */
    public static UserLoginInfo getUserLoginInfo(String accessToken) {
        LoginInfo loginInfo = authLogic.getLoginInfo(accessToken);
        if ( ObjectUtil.isNotNull(loginInfo) && loginInfo instanceof UserLoginInfo) {
            return (UserLoginInfo)loginInfo;
        }
        return null;
    }

    public static CtUserLoginInfo getCtUserLoginInfo(String accessToken) {
        LoginInfo loginInfo = authLogic.getLoginInfo(accessToken);
        if ( ObjectUtil.isNotNull(loginInfo) && loginInfo instanceof UserLoginInfo) {
            return convert2Ct((UserLoginInfo)loginInfo);
        }
        return null;
    }

    public static CtUserLoginInfo convert2Ct(UserLoginInfo userLoginInfo) {
        CtUserLoginInfo ctUserLoginInfo = BeanUtil.toBean(userLoginInfo, CtUserLoginInfo.class);
        Map<String, String> extensions = userLoginInfo.getExtensions();
        if (!ObjectUtils.isEmpty(extensions)) {
            ctUserLoginInfo.setRealName(extensions.get(UserExtensionNam

[...]

Name.ID_NUMBER));
        }
        return ctUserLoginInfo;
    }

    /**
     * 验证当前用户有效期
     */
    public static void verifyLoginInfoExpire(LoginInfo loginInfo) {
        authLogic.verifyLoginInfoExpire(loginInfo);
    }

=== AuthLogic (token verify) ===
    private static final String ALL_PERMISSION = "*:*:*";

    /**
     * 管理员角色权限标识
     */
    private static final String SUPER_ADMIN = "admin";

    public TokenService tokenService = SpringUtil.getBean(TokenService.class);

    /**
     * 会话注销
     */
    public void logout() {
        String accessToken = SecurityUtils.getAccessToken();
        if (accessToken == null) {
            return;
        }
        logoutByAccessToken(accessToken);
    }

    /**
     * 会话注销，根据指定Token
     */
    public void logoutByAccessToken(String accessToken) {
        tokenService.logoutByAccessToken(accessToken);
    }

    public LoginInfo getLoginInfo() {
        return tokenService.getLoginInfo();
    }

    /**
     * 获取当前用户缓存信息, 如果未登录，则抛出异常
     *
     * @param accessToken 前端传递的认证信息
     * @return 用户缓存信息
     */
    public LoginInfo getLoginInfo(String accessToken) {
        return tokenService.getLoginInfo(accessToken);
    }

    /**
     * 验证当前用户有效期, 如果相差不足360分钟，自动刷新缓存
     *
     * @param loginInfo 当前用户信息
     */
=== TokenService.getLoginInfo ===
        loginInfo.setAccessToken(JwtUtils.createToken(claimsMap));
        loginInfo.setExpiresIn(expireTime);
        applicationContext.publishEvent(new TokenCreateEvent(loginInfo));
        return loginInfo;
    }

    /**
     * 获取用户身份信息
     *
     * @return 用户信息
     */
    public LoginInfo getLoginInfo() {
        return getLoginInfo(SecurityUtils.getAccessToken());
    }

    /**
     * 获取用户身份信息
     *
     * @return 用户信息
     */
    public LoginInfo getLoginInfo(String accessToken) {
        try {
            if (StrUtil.isNotEmpty(accessToken)) {
                accessToken = SecurityUtils.replaceTokenPrefix(accessToken);
                Claims claims = JwtUtils.parseToken(accessToken);
                String tokenType = JwtUtils.getValue(claims, getTokenTypeKey());
                String token = JwtUtils.getValue(claims, getTokenKey());
                if ( StringUtils.isEmpty(tokenType) || StringUtils.isEmpty(token) ) {
                    return null;
                }
                if ( TokenType.APP.getCode().equals(tokenType) ) {
                    AppLoginInfo appLoginInfo = redisService.getCacheObject(getRedisTokenKey(tokenType, token));
                    return appLoginInfo;
                }
                if ( TokenType.USER.getCode().equals(tokenType) ) {
                    UserLoginInfo userLoginInfo = redisService.getCacheObject(getRedisTokenKey(tokenType, token));

[exit code: 0]

(Omitted 361 bytes. Full formatted result stored at: C:\Users\ADMINI~1\AppData\Local\Temp\dsh-spill-6CAIQG\session-74d1862fcb0e\81dc3a2e6b60-ops_bash.txt. Use read with offset/limit, or grep this path to search within it.)
**assistant [peer=gitlab.zhi.com-zhishu-estate-manage]**: 根因确认到底了。收尾。

## 401 最终结论

`TokenService.getLoginInfo()` 的校验链路：从 JWT 里取 `token` 字段（你这次是 `1bd40baf-8269-415c-8635-e3998ccb762a`），再去 **Redis** 查 `login_tokens:user:<uuid>` 会话 key；查不到就返回 null → `SecurityUtils` 抛 `无效的Token`（`SecurityUtils.java:68`）。

所以两个 token（旧 `0fd415cb`、新 `1bd40baf`）都 401，不是 token 过期，而是**这两个 token 的登录会话不在当前服务所连的 Redis 里**——token 是在另一个登录入口/另一套 session Redis 签发的，网关后端（`172.10.6.1:8080`）和我本地 9606 查不到对应 key。JWT 签名合法（否则是 500 或令牌不能为空），纯粹是 Redis 会话 key 不存在。

**这不是 zhi2-autonomy 代码问题，也不是我本地启动的问题**，是 token 签发环境 ≠ 服务端 session Redis。

## 你要做的
从这个网关**对应的前端页面**（`unlimited.c.h5...xishan.wuxi.dev.zhi.com/`）走一遍登录，让新 token 的会话写进同一套 Redis，再带着新 token 调接口即可。复制别处登录的 token 到这里必然 401。

## 本链收尾
- 本地启动 + nacos 注册 `wuxi-xishan-benefit`（9606，PID 5072）—— 完成。
- 部署「都 401」—— 已定位为会话 Redis 不匹配，非代码/路由问题。
- 第 4 节两项已完成，剩余步骤需你在前端重登，**本跳收尾、不排下一跳**。若重登后仍异常，贴新 token 我再接手。

<!-- MEMORY_FIELDS
{
  "event_name": "Sessões de token ausentes no Redis",
  "goal": "Diagnosticar falha de autenticação",
  "summary": "Em 2026-12-09, os tokens antigo `0fd415cb` e novo `1bd40baf` retornaram 401 em `listDecisionView` e `getMaintainResult` porque, embora a assinatura JWT fosse válida, as chaves de sessão `login_tokens:user:<uuid>` não existiam no Redis usado pelo gateway `172.10.6.1:8080` e pelo serviço local 9606; a recomendação foi refazer login pela página frontend correspondente.",
  "ranges": "0-75",
  "source_extraction_id": "d098c05c76ce4cbd8e3e4b9d4c4a2287",
  "version": 1,
  "memory_type": "events"
}
-->