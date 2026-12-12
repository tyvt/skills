# 租赁合同备案C端后端接口
story1546-cend 工作树 zhi3-presale 的 LeaseContractCendController.java 提供个人住房租赁备案 C 端接口。

## 位置与路由
- 工作树 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend`；控制器 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.java`；包 `com.zhishu.presale.leaseContract.contract.controller`；前缀 `/leaseContract/c`。
- 端点对齐 `story1546-C端接口设计.md` 3.1–3.11；注释作者 `zhishu`、日期 2026-12-09，源码路径由用户 2026-12-11 提供。
- 仅支持个人用户，不支持企业或统一社会信用代码；这是 C 端提交接口源码状态，不等同管理端附件上传模式。

## 权限与提交
- 不挂 `@RequiresPermissions`，从登录态取当前用户，按 `APPLICANT_USER_ID` 隔离。
- 2026-12-12 源码：`/verificationInfo` 从 `getDetail` 回填 `CendVerificationVo` 并设置 `bizState`；`/save` 注入 `applicantUserId` 后保持 `BIZ_STATE=0`；`/detail` 回填 `CendDetailVo` 状态标签与进度；管理端 `LeaseContractController.java` 也有 `/save`。
- 2026-12-12 注释：“我的备案申请列表(四态统计)”设计按 `APPLICANT_USER_ID` 隔离与筛选，当前实现返回空壳统计以保证接口可用。
- `POST /leaseContract/c/submit`：`submit(@RequestBody SubmitInfoDto dto)` 调 `leaseContractService.submit(dto)` 后返回 `JsonResult.success(true)`；`SubmitInfoDto` 字段与约束见 `submit_info_dto`。

## 登录端点
- 已含 `/user/loginByTicket`、`/propertyRightVerification`、`/verificationInfo`、`/save`、`/detail`；2026-12-11 增 `/user/login` 并填写 `loginByTicket`/`currentUserId`。
- `@PostMapping("/user/captcha")` 的 `captcha()`（2026-12-11 核对新增）返回 `JsonResult<CendCaptchaVo>`（一次性 `clientId` 与 base64 图片 `imgBase64`），内部调 `cendCaptchaService.generate()` 得 `CendCaptchaService.CaptchaPair`。
- `/user/login`=`login(@RequestBody @Validated CendLoginDto dto)`：先 `cendLoginService.isSsoMode()`；sso 返回 `JsonResult.fail(403, "当前环境不支持账号密码登录")`，否则 `cendLoginService.login(dto)`；`CendLoginException` 及其他异常返回 `JsonResult.fail(401, "账号或密码错误")`。
- `/user/loginByTicket`=`loginByTicket(@RequestBody @Validated CendLoginByTicketDto dto)`，调 `cendLoginService.loginByTicket(dto)`；异常返回 `JsonResult.fail(401, "登录失败")`。
- `BaseController` 有 `protected final Logger logger = LoggerFactory.getLogger(this.getClass())` 而非 `log`；两处 `log.warn` 改为 `logger.warn` 以避免新增 `@Slf4j`。`currentUserId()`（2026-12-12 源码 :74-94）先用 `SecurityUtils.isLogin()`/`getLoginInfo()` 取 userId；未命中则从 header 取 accessToken，非空白时调 `JwtUtils.getUserId(accessToken)` 读已验签 JWT 的 `user_id` claim 并 `Long.valueOf(uid)` 返回，验签失败/非法 token 返回 `null`；用户确认控制器和服务文件多次更新成功。

<!-- MEMORY_FIELDS
{
  "category": "租赁备案C端技术",
  "name": "lease_contract_cend",
  "source_extraction_id": "88cc4680b5814c90986f762c927111f5",
  "source_extraction_ids": [
    "656ba470fb814f3a86a991bd892dc860",
    "bbe5063976fa4916a38890350971a6be"
  ],
  "version": 10,
  "memory_type": "entities"
}
-->