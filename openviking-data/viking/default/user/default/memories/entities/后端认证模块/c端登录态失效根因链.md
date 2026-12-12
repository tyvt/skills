# C端登录态失效根因链
2026-12-12 对苏州市区租赁一件事 H5/后端「建档 APPLICANT_USER_ID=NULL、isLogin()=false」问题的根因排查结论：链路已闭合，但最底一层未定死。

## 根因链
- `LOGIN_INFO` 唯一写入入口 = `HeaderInterceptor:34`（common-utils，由 `WebMvcConfig` 注册 `/**`、order=-10），条件 `loginInfo!=null`。
- `loginInfo` 来源链：`AuthUtil.getLoginInfo()` → `AuthLogic.getLoginInfo()` → `TokenService.getLoginInfo()` → `SecurityUtils.getAccessToken()`（:134-152，从 `Authorization` header 取 token）。
- 结果：`isLogin()=false` → `currentUserId()=null` → 建档 `APPLICANT_USER_ID=NULL`。
- 最底一层（token 解析失败 vs 拦截器未生效）需实机日志才能定死，按 P0 停止深挖并转交接。

## 前端取证
- `request.js:11-18` 的 `authHeader()` 从 pinia identity store 取 token，发送 `Authorization: 'Bearer ' + token`；401（且非 login/captcha）时 `setLogin({})` 清登录态并 `reLaunch /pages/login/index`。
- `stores/identity.js` state 为 applicantType/token/userId/userName，`setLogin(info)` 读写键名同为 `token` 等 → 前端 store 键名不一致假设被排除。

## Token 签发与注入
- C 端 token 由同一套 `RemoteAuthService.getTokenByUsername(...,INNER)` 服务端 `createToken` 签发（`CendLoginService:86/121`）。
- Controller `currentUserId()`（`LeaseContractCendController:72-78`）依赖 `SecurityUtils.isLogin()`/`getLoginInfo().getUserId()`；`propertyRightVerification`(:134-139) 与 `save`(:158-163) 均用其注入 applicantUserId。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "C端登录态失效根因链",
  "source_extraction_id": "fe6018883b8844cab60ea5de65aac097",
  "version": 1,
  "memory_type": "entities"
}
-->