# 租赁一件事 V1
租赁一件事 V1 后端仓库是 story1546 中苏服办用户对接与产权核验接口迁移的只读源码来源。

## 描述
- 路径：`D:/repository/租赁一件事V1`。
- 相关分支：`origin/shiqu-dev`。
- 必须以只读方式检查，使用 `git -C <repo> show origin/<branch>:<path>` 或 `git grep`；不要 checkout 或切换分支。

## 原实现锚点
- 苏服办票据/用户信息接口锚点包括 `SfbUserController.java` 的 `/sfb/user/getSfbTokenByTicket`、`/sfb/user/getSfbPersonalUserInfoByToken`、`/sfb/user/getSfbLegalUserInfoByToken`。
- `SfbUserRemoteService.java:23/26/29` 走 form 表单，`servicename=ticketValidate/findUserByToken`，`sign=MD5(appmark+sec+time)`；个人信息 AES 解密见 `SfbUserServiceImpl.java:53/90`。
- 登录锚点包括 `SsoLoginCallBackController.java` 的 `/sfb/login`、`GET /sfb/loginByTicket`（source=LEASE）、`/sfb/loginByTicketV2`、`POST /sfb/loginByTicketZuLingV3`（source=LEASE）、`/sfb/loginByTicketWangQianV3`。
- 用户信息查询锚点包括 `TJyUserInfoController.java` 的 `/userInfoZuLingV3`、`/getSfbToken`、`/getSfbTokenZuLingV3`、`/userInfoV2`、`/userInfoWangQianV3`。
- 产权核验外部接口 URL `http://221.224.132.158:8763/data-open-platform/serviceInterface/remoteData` 见 `CommonDataDetailUtils.java:46`、`CommonDataListUtils.java:47`；`generateKey` 使用 TreeMap 排序后 md5。

<!-- MEMORY_FIELDS
{
  "category": "软件仓库",
  "name": "rental_v1_repo",
  "source_extraction_id": "d6c97dffe27b4f6aae10578b3a376882",
  "version": 1,
  "memory_type": "entities"
}
-->