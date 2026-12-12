# Summary
2026-12-11 诊断 Story1546 C端账号密码登录失败根因：账号 2094740000000000001 在运行时库 Dameng-dev2 存在且有效（STATUS=0、DEL_FLAG=0，密码 hash 小写/原样两种形式均匹配），在苏住房dev（172.9.1.1:5236）查无此账号；本地仅运行 zhi3-presale（PID 21204）与 dbx agent JRE，未启动 common-framework 系统微服务。RemoteUserService.getUserInfo 经 Feign 调用 COMMON_FRAMEWORK，服务不可用时 fallback 返回 null，导致提示“账号或密码错误”，根因为 Feign 目标服务不可用而非本地 DB 数据问题。排查中查询达梦 USER_TAB_COLUMNS 视图报 DMException（无效的表或视图名）；zhi3-presale/target 下 application.log 与 error.log 均为空（SIZE=0），logback 路径未加载。
# 2026-12-11 (Friday) ChatLog:
**user [peer=D--repository----------H5]**: lower: True
as-is: True
**assistant [peer=D--repository----------H5]**: Hash matches. The failure is in the remote user lookup (Feign). Let me check status/del_flag columns that the remote service likely filters.
**user [peer=D--repository----------H5]**: Error: dbx/dbx_query reported an error:
Error [DBX_TOOL_ERROR]: Agent RPC error (-1): dm.jdbc.driver.DMException: 第1 行附近出现错误:
无效的表或视图名[USER_TAB_COLUMNS]
DBX_AGENT_ERROR_DATA:{"contractVersion":1,"category":"sql","retryable":false,"sessionDisposition":"keep","stage":"execute","operationOutcome":"unknown","agentSessionId":"8b942c27d372415fa64b78f3fa27c8d3","sqlState":"22000","vendorCode":-2106,"exceptionClass":"dm.jdbc.driver.DMException"}
**user [peer=D--repository----------H5]**: | USER_ID | USER_NAME | STATUS | DEL_FLAG |
|---|---|---|---|
| 2094740000000000001 | {{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}} | 0 | 0 |
(1 rows, 11ms)
...
**user [peer=D--repository----------H5]**: SIZE=0 MTIME=12/11/2026 09:36:22
...
**assistant [peer=D--repository----------H5]**: The failure is likely a DB mismatch: {{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}} was inserted into Dameng-dev2 (presale business DB), but `RemoteUserService.getUserInfo` goes through the system microservice, which may read `COMMON_FRAMEWORK.SYS_USER` from a different DB (苏住房dev, 172.9.1.1). Let me check both DBs for the account.
**user [peer=D--repository----------H5]**: Error: dbx: tool not found
**user [peer=D--repository----------H5]**: | ID | Name | Group Path | Type | Host | Port | Database | Note |
| --- | --- | --- | --- | --- | --- | --- | --- |
| e04d6343-852e-40cb-b822-b205b071f6a6 | 老禅道 |  | mysql | mysql.zhi.com | 3306 | zentao |  |
| d4e4e9b7-06e4-4487-b8bf-4c4270255c61 | 房地产监测V3 |  | dameng | dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com | 5236 |  |  |
| 4027e274-2f63-49e6-8a8d-5f25eb1e6c5e | 新禅道 |  | mysql | 192.168.1.87 | 13306 | zentao |  |
| 70d787c5-043c-41eb-9721-e4538276e305 | 苏住房测试 |  | dameng | dameng.v2.suzhufang.shiqu.suzhou.test.zhi.com | 5236 |  |  |
| cd09bd70-ae23-44a9-8aaa-540f5e1c3318 | 门户Dameng-dev |  | dameng | 192.168.1.101 | 15236 | ZHISHU_PORTAL |  |
| b88a0070-0b16-4e5a-bf22-82392b8e7e70 | 门户Dameng-dev2 |  | dameng | dameng.v2.fangchanzonghe.shiqu.suzhou.dev.zhi.com | 5236 | ZHISHU_PORTAL |  |
| b08963ef-5200-44d7-bb17-b251dcd9d525 | 榆林G-物管后端(Dameng) |  | dameng | dameng.v2.wuguan.all.yulin.test.zhi.com | 5236 | COMMON_FRAMEWORK |  |
| 6b8a0640-2a7e-412c-b69c-48ba9266c846 | 惠山dev-自治模块(Dameng) |  | dameng | dameng.v2.product.huishan.wuxi.dev.zhi.com | 5236 |  |  |
| 131f47ca-1268-433d-9e81-c9fc32831b86 | 苏住房dev |  | dameng | 172.9.1.1 | 5236 |  |  |
| dcdf34d5-33ef-4308-951c-968aed384b1c | 园区benefit-dev-Dameng |  | dameng | dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com | 5236 | ZHISHU_MAINTENANCE |  |
| ced4af6e-997b-47af-aee0-3e1729b188b8 | 园区benefit-dev-Dameng-auth |  | dameng | dameng.v2.benefit.yuanqu.suzhou.dev.zhi.com | 5236 | ZHISHU_MAINTENANCE |  |
| 4907c1ed-c7fd-4aa8-b9d7-f4b580022631 | 自治-test-192.168.1.110 |  | dameng | 192.168.1.110 | 15236 | ZHISHU_AUTONOMY |  |
| 317db4b2-9855-41f6-83aa-b6910d6e107a | 自治-惠山dev-5236 |  | dameng | dameng.v2.benefit.xishan.wuxi.dev.zhi.com | 5236 | ZHISHU_AUTONOMY |  |
| 955b8940-19ca-42b9-a2fe-e55d7b032e23 | 达梦 Dameng_w6zs |  | dameng | dameng.v2.cunliangfang.all.huaian.dev.zhi.com | 5236 |  |  |
**user [peer=D--repository----------H5]**: | USER_ID | USER_NAME | NICK_NAME | STATUS | DEL_FLAG |
|---|---|---|---|---|
(0 rows, 4ms)
**assistant [peer=D--repository----------H5]**: The account exists only in Dameng-dev2 (the presale runtime DB), not 苏住房dev. But `RemoteUserService.getUserInfo` is a Feign call to the system microservice, which may read a different DB or be unreachable. Let me check running Java services and locate the Feign client definition.
**user [peer=D--repository----------H5]**: [stderr]
ParserError:
Line |
   1 |  … ndLine.Substring(0,[Math]::Min(220,$_.CommandLine.Length))}'} | Forma …
     |                                                                ~
     | Unexpected token '}' in expression or statement.
[exit code: 1]
**user [peer=D--repository----------H5]**: PID=24252 :: "C:\Users\Administrator\.dbx\agents\jre-21\bin\java.exe" -XX:+IgnoreUnrecognizedVMOptions -Dfile.encoding=UTF-8 -Dsun.stdout.encoding=UTF-8 -Dsun.stderr.encoding=UTF-8 -Djava.net.useSystemProxies=fals
PID=21204 :: "D:\sdk\apps\temurin21-jdk\current\bin\java.exe" -jar D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\zhi3-presale\target\zhi3-presale-3.0.0-SNAPSHOT.jar
**assistant [peer=D--repository----------H5]**: Only presale (PID 21204) and the dbx agent JRE are running — no local system microservice. `getUserInfo` is a Feign call; if its target is down it returns null → "账号或密码错误". Let me confirm the Feign target/fallback and check network reachability.
**user [peer=D--repository----------H5]**: D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-api\src\main\java\com\zhishu\commonApi\system\api\user\RemoteUserService.java
**user [peer=D--repository----------H5]**: [token-guard] read 未带 offset/limit 且共 406 行（>300）。先 grep 定位，或带 offset/limit 分段读，不要整读。
**user [peer=D--repository----------H5]**: <path>D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-api\src\main\java\com\zhishu\commonApi\system\api\user\RemoteUserService.java</path>
<type>file</type>
<content>
1: package com.zhishu.commonApi.system.api.user;
2:
3: import com.zhishu.common.core.constant.SecurityConstants;
4: import com.zhishu.common.web.domain.JsonResult;
5: import com.zhishu.common.web.domain.PageResult;
6: import com.zhishu.commonApi.common.constant.FeignServiceConstants;
7: import com.zhishu.commonApi.system.api.role.domain.RoleUserDto;
8: import com.zhishu.commonApi.system.api.user.domain.*;
9: import com.zhishu.commonApi.system.api.user.factory.RemoteUserFallbackFactory;
10: import com.zhishu.commonApi.system.api.userCompany.domain.SysUserCompany;
11: import com.zhishu.commonApi.system.api.userRole.domain.SysUserRole;
12: import org.springframework.cloud.openfeign.FeignClient;
13: import org.springframework.validation.annotation.Validated;
14: import org.springframework.web.bind.annotation.PathVariable;
15: import org.springframework.web.bind.annotation.PostMapping;
16: import org.springframework.web.bind.annotation.RequestBody;
17: import org.springframework.web.bind.annotation.RequestHeader;
18: import org.springframework.web.bind.annotation.RequestParam;
19:
20: import java.util.List;
21: import java.util.Map;
22:
23: /**
24:  * 用户服务
25:  *
26:  * @author ruoyi
27:  */
28: @FeignClient(contextId = "remoteUserService", value = FeignServiceConstants.COMMON_FRAMEWORK, fallbackFactory = RemoteUserFallbackFactory.class, primary = false)
29: public interface RemoteUserService {
30:
31:     /**
32:      * 通过用户名查询用户信息
33:      *
34:      * @param user 用户名
35:      * @param source   请求来源
36:      * @return 结果
37:      */
38:     @PostMapping("/system/user/getByUserName")
39:     JsonResult<LoginUser> getUserInfo(
40:             @RequestBody SysUser user,
41:             @RequestHeader(SecurityConstants.FROM_SOURCE) String source);
42:
43:
44:     /**
45:      * 通过用户Id查询用户信息
46:      *
47:      * @param userId 用户名
48:      * @param source   请求来源
49:      * @return 结果
50:      */
51:     @PostMapping("/system/user/getByUserId")
52:     JsonResult<LoginUser> getUserInfoByUserId(
53:             @RequestBody Long userId,
54:             @RequestHeader(SecurityConstants.FROM_SOURCE) String source);
55:
56:     /**
57:      * 根据用户名批量获取用户信息
58:      */
59:     @PostMapping("/system/user/listByUserNames")
60:     JsonResult<List<SysUser>> listByUserNames(@RequestBody List<String> usernames);
61:
62:     /**
63:      * 通过用户id批量查询用户信息
64:      *
65:      * @return
66:      */
67:     @PostMapping("/system/user/listByUserIds")
68:     JsonResult<List<SysUser>> listByUserIds(@RequestBody List<Long> userIds);
69:
70:     /**

(Showing lines 1-70 of 504. Use offset=71 to continue.)
</content>
**assistant [peer=D--repository----------H5]**: Only presale is running locally — no common-framework service. `getUserInfo` Feign-calls `COMMON_FRAMEWORK`; if its fallback triggers, user is null → "账号或密码错误". Let me confirm the fallback behavior and check Nacos registration.
**user [peer=D--repository----------H5]**: D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend\common-api\src\main\java\com\zhishu\commonApi\system\api\user\factory\RemoteUserFallbackFactory.java

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录失败根因定位",
  "goal": "登录失败诊断",
  "summary": "2026-12-11 诊断 Story1546 C端账号密码登录失败根因：账号 2094740000000000001 在运行时库 Dameng-dev2 存在且有效（STATUS=0、DEL_FLAG=0，密码 hash 小写/原样两种形式均匹配），在苏住房dev（172.9.1.1:5236）查无此账号；本地仅运行 zhi3-presale（PID 21204）与 dbx agent JRE，未启动 common-framework 系统微服务。RemoteUserService.getUserInfo 经 Feign 调用 COMMON_FRAMEWORK，服务不可用时 fallback 返回 null，导致提示“账号或密码错误”，根因为 Feign 目标服务不可用而非本地 DB 数据问题。排查中查询达梦 USER_TAB_COLUMNS 视图报 DMException（无效的表或视图名）；zhi3-presale/target 下 application.log 与 error.log 均为空（SIZE=0），logback 路径未加载。",
  "ranges": "1-6,16,69-125",
  "source_extraction_id": "b3606fd9ebe140fcb966c0c1f8dc6699",
  "version": 1,
  "memory_type": "events"
}
-->