
# 租赁一件事 V1
租赁一件事 V1 后端仓库是苏服办用户对接、通用 key 生成和租赁业务控制器的较新来源。

## 访问
- 路径：`D:/repository/租赁一件事V1`。
- 相关分支：`origin/shiqu-dev`。

## 苏服办用户 API
- `SfbUserController.java` 暴露 `/sfb/user/getSfbTokenByTicket`、`/sfb/user/getSfbPersonalUserInfoByToken` 和 `/sfb/user/getSfbLegalUserInfoByToken`。
- `SfbUserRemoteService.java:23/26/29` 用表单数据向 `${sfb.client.url:http://zwrz.xzspj.suqian.gov.cn/}userCenter/sqtyyhzx/sqzw/gateway/interface.do` 发起 Feign POST。
- `SfbUserServiceImpl.java:53/90` 使用 `servicename=ticketValidate` 和 `servicename=findUserByToken`、`sign=MD5(appmark+sec+time)`，并对个人信息做 AES 解密。
- `TJyUserInfoController.java` 在第 52、68、115、124 行附近暴露端点，包括 `/userInfoZuLingV3`、`/getSfbToken`、`/getSfbTokenZuLingV3`、`/userInfoV2` 和 `/userInfoWangQianV3`。

## 登录回调
- `SsoLoginCallBackController.java` 暴露 `/sfb/login`、GET `/sfb/loginByTicket`（`source=LEASE`）、`/sfb/loginByTicketV2`、POST `/sfb/loginByTicketZuLingV3`（`source=LEASE`）和 `/sfb/loginByTicketWangQianV3`。
- `SsoLoginCallBackServiceImpl.java` 用 `uuid`、`cardid`、`name` 和 `mobile` 创建或查找本地用户，然后调用 `TokenService.createToken`。

## 通用工具与租赁 API
- `CommonDataDetailUtils.java:46` 和 `CommonDataListUtils.java:47` 使用相同的 `remoteData` URL，并演示 TreeMap 加 `md5(key)` 生成 `generateKey`。
- 租赁业务控制器包括 `RentController.java` 和 `RentCustomController.java`。


<!-- MEMORY_FIELDS
{
  "category": "software_repo",
  "name": "rental_v1_repo",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "entities"
}
-->