# C端登录数据模型
后端仓库 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 C 端登录涉及 `UserLoginInfo`、`CtLoginToken`、`LoginUser`、`SysUser` 与 `JsonResult` 数据模型（2026-12-11 查证）。

## Token 模型
- `UserLoginInfo.java` 位于 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-utils\src\main\java\com\zhishu\common\core\loginInfo\UserLoginInfo.java`；文件内可见 `private Map<String, String> extensions;`，token/userId 等字段未直接给出，当时判断应在父类或通过其他方式获取。
- `CtLoginToken extends UserLoginInfo`（@Schema“C端用户token模型”，作者 jianhua，2023-07-18）字段：token、userId、phone、password、nickName、realNameStatus（0未实名/1已实名）、realName、certificateType、certificateNumber。

## 用户与结果模型
- `LoginUser` 字段：token、userid、username、loginTime、expireTime、ipaddr、sysUser。
- `SysUser` 有 `private Long userId;`；`JsonResult` 有 `public T getCheckedData()` 方法（L90），二者由用户在 2026-12-11 查证。

## 令牌工具类位置
- `JwtUtils` 位于 common-utils，提供 `public static String createToken(Map<String, Object> claims)`，并有 `getTokenType`、`getToken`、`getUserId`、`getUserName`、`getValue` 等解析方法；密钥常量未记录。
- `TokenService` 源码位于 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-utils\src\main\java\com\zhishu\common\security\service\TokenService.java`。
- 2026-12-11 用户列出其他令牌服务源码路径：common-framework 的 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-framework\src\main\java\com\zhishu\report\config\JimuReportTokenService.java`；zhi3-external 苏州园区房产服务的 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-external\src\main\java\com\zhishu\external\suzhou\yuanqu\realestate\service\RealEstateRemoteTokenService.java`、`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-external\src\main\java\com\zhishu\external\suzhou\yuanqu\realestate\service\RealEstateTokenService.java`、`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-external\src\main\java\com\zhishu\external\suzhou\yuanqu\realestate\service\impl\RealEstateTokenServiceImpl.java`；zhi3-external 通用令牌服务的 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-external\src\main\java\com\zhishu\external\token\service\ITokenService.java`、`D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-external\src\main\java\com\zhishu\external\token\service\impl\TokenServiceImpl.java`。

<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "cend_login_data_models",
  "source_extraction_id": "7160603596ae46d98c0e9fdd482dc5d1",
  "version": 3,
  "memory_type": "entities"
}
-->