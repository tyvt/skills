# C端登录验证码障碍与方案
Story1546 C端登录验证码端点无法引用 hop8 落在 common-framework 的验证码服务层，hop12 起改在 zhi3-presale 自建轻量验证码。

## 结构障碍
- hop8 将 `CtAuthPictureCodeServiceImpl`（`generateCaptchaForClient`/`verifyCaptchaForClient`）放在 `common-framework` 模块。
- C端 controller 在 `zhi3-presale`，其 pom 依赖链仅 `szfc-mgmt / common-api / common-utils`（hop10 编译日志四模块无 common-framework），编译期找不到 `com.zhishu.security.ctAuth.service` 包。
- hop12 精确读 `zhi3-presale/pom.xml`：`artifactId` 仅 szfc-mgmt(父)/zhi3-presale/common-api + spring/seata/dm/mysql 等，无 common-framework；hop11 直接注入该 service 编译失败（`MVN_EXIT=1`），已回退。

## 方案决定
- hop12 采用方案①：在 `zhi3-presale` 自建轻量验证码（Java 原生 `BufferedImage`/`Graphics2D` + `RedisService`），不复用 hop8 的 common-framework 实现、不 import 任何 common-framework 类。
- hop8 的 common-framework 实现保留不动（勿删勿回退），仅 C端另起一套。
- 未采用方案②（C端走 security 独立服务接口）与方案③（给 `zhi3-presale` 加 common-framework 依赖，须先确认无循环依赖）。

## 依赖与约束
- `RedisService` 在 `common-utils/src/main/java/com/zhishu/common/redis/service/RedisService.java`（common-utils 在 zhi3-presale 依赖链内可用）；`common-api/.../core/utils/RedisUtil.java`、`RedisConstants.java` 亦可见。
- `RedisService` 为 common-utils 内 public class，在 zhi3-presale 已有 ≥4 处现成 import：`TContrContractMainInfoServiceImpl.java:23`、`SpecialContractRatioServiceImpl.java:16`、`PresalePermitCancelServiceImpl.java:15`、`PresalePermitExtendServiceImpl.java:16`。
- RedisService 方法签名：`setCacheObject(String,T)` / `setCacheObject(String,T,Long,TimeUnit)` / `getCacheObject(String)` / `deleteObject(String)` / `expire(String,long)`。
- 编译命令固定为 JDK21 `mvn -pl zhi3-presale -am -DskipTests package`（不 clean，clean 会因 target jar 被占用失败）；JDK8 勿用。登录前无 userId，验证码键须用一次性 clientId/uuid 并在校验后失效；错误统一返回 401 不暴露用户存在；生产 sso 登录接口用 404/403 防绕过，验签密钥走配置项不硬编码。

## 实现参考与落点
- hop8 参考实现（`common-framework/.../CtAuthPictureCodeServiceImpl.java:101-144`）：原生 `java.awt`（BufferedImage/Graphics2D/Font/Color/Random），键 `CtConstants.CT_PICTURE_CODE + ":" + "client:" + clientId`，`redisService.setCacheObject(key, captchaText)` 写入，校验 `getCacheObject` 后立即 `deleteObject`（一次性、无论对错），`code.equalsIgnoreCase(cached.toString())`。
- 无需 Hutool 佐证：hop8 用原生 `java.awt`，zhi3-presale pom 无 hutool 依赖、源码无 `cn.hutool` 引用。
- controller 落点：`LeaseContractCendController.java`（279 行，hop11 回退后干净）：1-6 import 已有 LoginInfo/SecurityUtils/JsonResult，:16 cend.domain 通配导入，:51-53 @RestController+@RequestMapping("/leaseContract/c")，:55-62 四个 @Autowired service，:64-71 currentUserId()，:79-85 loginByTicket TODO 空壳；captcha/login 端点加在此类。
- `CendLoginVo`（@Data+@ApiModelProperty+Serializable，字段 token/userId/userName/idNumberMask）可作新 VO 模板；cend 目录现有 9 个 Cend*Vo/Dto；`JsonResult.success(T)`/`success(String,T)`/`fail(String)`/`fail(Integer,String)` 可用。


<!-- MEMORY_FIELDS
{
  "category": "技术方案",
  "name": "C端登录验证码障碍与方案",
  "source_extraction_id": "9c6f7d41098e44448b1e459c63f5d102",
  "peer_id": "D--repository----------H5",
  "version": 4,
  "memory_type": "entities"
}
-->