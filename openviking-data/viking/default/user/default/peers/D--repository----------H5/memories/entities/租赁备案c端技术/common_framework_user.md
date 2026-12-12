# common-framework用户服务
common-framework 用户查询服务在 Story1546 登录链路中被 presale 通过 Feign 调用，其控制器、降级与网关行为已在 2026-12-11 排障中查证。

## Feign与降级
- `RemoteUserService.java:28` `@FeignClient(contextId=remoteUserService, value=FeignServiceConstants.COMMON_FRAMEWORK=common-framework, fallbackFactory=RemoteUserFallbackFactory)`；`RemoteUserFallbackFactory.java:35-37` 的 getUserInfo 返回 `JsonResult.fail("获取用户失败:"+msg)`（data=null）。
- common-framework 无 auth 门禁：`SysUserController.java:274-280` 的 `@PostMapping("/getByUserName")` 仅 `@RequestHeader(ZHI_PROJECT_ID,defaultValue=inner)`、无 status 过滤；`SysUserServiceImpl.java:334-336` → `userMapper.selectUserByUserName`；`SysUserMapper.xml:525-528` SQL=`selectUserVo where u.user_name=#{userName}`。

## 控制器映射
- `SysUserController.java:84` 类级 `@RequestMapping("/system/user")`；getByUserName 按 `query.getUserName()` 查 SysUser，查不到返回 `JsonResult.fail("用户名或密码错误")`，找到则 buildLoginUser 并按 resolveDefaultCompanyRecordId 装配默认企业。
- `SysUserController.java:121` `@PostMapping("/getByLoginAlias")` 按登录别名/企业登录名取用户（一人多企业）；controller 读 `@RequestHeader(RequestHeaders.ZHI_PROJECT_ID,defaultValue=inner)`，常量 `ZHI_PROJECT_ID="zhi-project-id"`。
- Feign `RemoteUserService.getUserInfo` 发的是 `@RequestHeader(SecurityConstants.FROM_SOURCE)`，即裸调所用 from-source。

## 实例与网关
- Nacos naming.log `DEFAULT_GROUP@@common-framework` 有 `172.10.1.1:9211`(12-02)、`172.10.12.20:9211`(12-08)，本机 Test-NetConnection 两 IP:9211 均 True。
- `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-framework\src\main\resources\bootstrap.yml`：server.port=9211、spring.application.name=common-framework、profiles.active=dev、Nacos nacos.dev.zhi.com namespace `suzhou-shiqu-fangchanzonghe`（username nacos、password 脱敏）、shared-configs 依次 application/shared-druid/shared-redis/shared-seata/frontend-config.yml、multipart max-file-size 100MB / max-request-size 1000MB、allow-bean-definition-overriding=true、logging 文件 logs/${spring.application.name}/debug.log；本地配置未见 context-path。
- 直调 `POST /system/user/getByUserName` 带 `from-source:inner` 得 404；根路径 `/` 返回 `{"code":500,"message":"Token校验失败，无权限访问！"}`，说明 9211 有安全网关拦截。
- 2026-12-11 用 `curl.exe` 复测（PowerShell `@{}` hashtable 被 harness 转义破坏报 ParserError）：`172.10.1.1:9211`(18:21:01) 与 `172.10.12.20:9211`(18:21:01) 精确路径均返回 Spring Boot 404 JSON，前缀 `/common-framework/`、`/api/`、`/framework/`(18:21:43) 也全 404；Nacos `/nacos/v1/cs/configs` 返回 403 Forbidden「unknown user!」无法取 common-framework.yml；助手推断精确路径 404 系 Nacos 配置中的 context-path 前缀所致。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "租赁备案C端技术",
  "name": "common_framework_user",
  "source_extraction_id": "168c33249fa34eef9113ee40d6dbcebf",
  "version": 1,
  "memory_type": "entities"
}
-->