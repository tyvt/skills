# LeaseContractCendController
`LeaseContractCendController` 是 Story1546 租赁合同备案 C 端控制器，使用 `/leaseContract/c` 前缀并只支持个人备案。

## 定位
- 位于 `com.zhishu.presale.leaseContract.contract.controller`，文件为 `zhi3-presale/src/main/java/com/zhishu/presale/leaseContract/contract/controller/LeaseContractCendController.java`。
- 注释说明为“租赁合同备案-C端(Story1546 苏服办个人住房租赁备案)”，独立于管理端前缀 `/leaseContract/c`。
- 不挂 `@RequiresPermissions`；从登录态取当前用户，并按 `APPLICANT_USER_ID` 隔离。
- 端点对齐 `story1546-C端接口设计.md` 3.1–3.11；仅支持个人（无企业/信用代码）。
- `@author zhishu`，`@date 2026-12-09`。

## 可见依赖
- 已见 imports 包括 IPage、LoginInfo、SecurityUtils、BaseController、JsonResult、SubmitInfoDto 与多个 leaseContract 相关 DTO/VO/service。
- 已见 imports 包括 coOwner、lessee、lessor 相关批量保存/删除/分页/查询 DTO，以及 `LeaseContractService`、`LeaseContractCoOwnerService`、`LeaseContractLesseeService`、`LeaseContractLessorService`。
- 已见 imports 包括 `org.springframework.beans.BeanUtils`、`Autowired`、`Validated`、`PostMapping`、`RequestBody`、`RequestMapping`、`RestController`。
- 已见 contract 域 imports：`LeaseContractExtensionSaveDto`、`LeaseContractIdDto`、`LeaseContractSaveDto`、`LeaseContractVerificationDto`、`LeaseContractVo` 与通配 `contract.domain.cend.*`；另见 `java.util` 的 `ArrayList`、`HashMap`、`List`、`Map`。

## 关键方法（2026-12-12 核对）
- 类注解 `@RestController` + `@RequestMapping("/leaseContract/c")`，继承 `BaseController`；注入 `leaseContractService`、`lesseeService`、`lessorService`、`coOwnerService`、`cendCaptchaService`。
- `currentUserId()`：`SecurityUtils.isLogin()` 且 loginInfo.userId 非空则直接返回 uid；否则从已验签 JWT 的 user_id claim 兜底取 uid；验签失败/非法 token 返回 null。
- `captcha()` `POST /user/captcha`（登录图形验证码，非生产账号密码登录用）：调 `cendCaptchaService.generate()` 取 `CaptchaPair`，返回 `CendCaptchaVo(clientId, imgBase64)`；文本存 Redis，登录校验后立即失效。
- `loginByTicket()` `POST /user/loginByTicket`（3.1 苏服办 ticket 换本地登录态）：2026-12-12 见其尾部含 try-catch，异常时 `logger.warn("C端ticket登录异常", e)` 并返回 `JsonResult.fail(401, "登录失败")`；此前记录为空壳 `TODO(B4)`。
- `propertyRightVerification()` L150-155（3.2 产权核验+建档 BIZ_STATE=0）：`dto.setApplicantUserId(uid == null ? null : String.valueOf(uid))` 后调 `leaseContractService.propertyRightVerification(dto)` 返回 Long；固定个人权利人分支、不校验房屋归属发起人。
- `verificationInfo()` L160-169（3.3 按 id 回填核验信息）：接收 `LeaseContractIdDto`，`getDetail` 后 `BeanUtils.copyProperties` 到 `CendVerificationVo` 并 `setBizState`，数据取自主表落库值。
- `save()` L174-179（3.4 分步暂存/保存）：upsert 保持 BIZ_STATE=0，写入 `applicantUserId` 后调 `leaseContractService.save(dto)` 返回 Long。
- `detail()` L184-195（3.5 备案详情含办理进度节点）：`getDetail` 后复制到 `CendDetailVo`，`setStatusLabel(statusLabel(bizState, approveState))`、`setProgress(buildProgress(bizState, approveState))`。
- `mine()` L201-204（3.6 我的备案申请列表四态统计）：按 APPLICANT_USER_ID 隔离，当前返回空壳统计保证接口可用，调 `leaseContractService.mine(dto)`。
- `submit()` L209 `POST /submit`（3.7 提交备案申请）：沿用现有提交校验。

<!-- MEMORY_FIELDS
{
  "category": "后端控制器",
  "name": "cend_controller",
  "source_extraction_id": "2e0d679b9f7d4508ad5bb16b81908b39",
  "peer_id": "D--repository----------H5",
  "version": 4,
  "memory_type": "entities"
}
-->