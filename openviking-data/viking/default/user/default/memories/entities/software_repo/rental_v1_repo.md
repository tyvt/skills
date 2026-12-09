# Rental One Thing V1
The V1 Rental One Thing backend repository is the newer source for Sufuban user integration, common key generation, and rental business controllers.

## Access
- Path: `D:/repository/租赁一件事V1`.
- Relevant branch: `origin/shiqu-dev`.

## Sufuban User APIs
- `SfbUserController.java` exposes `/sfb/user/getSfbTokenByTicket`, `/sfb/user/getSfbPersonalUserInfoByToken`, and `/sfb/user/getSfbLegalUserInfoByToken`.
- `SfbUserRemoteService.java:23/26/29` performs Feign POSTs to `${sfb.client.url:http://zwrz.xzspj.suqian.gov.cn/}userCenter/sqtyyhzx/sqzw/gateway/interface.do` with form data.
- `SfbUserServiceImpl.java:53/90` uses `servicename=ticketValidate` and `servicename=findUserByToken`, `sign=MD5(appmark+sec+time)`, and AES decryption for personal information.
- `TJyUserInfoController.java` exposes endpoints around lines 52, 68, 115, and 124, including `/userInfoZuLingV3`, `/getSfbToken`, `/getSfbTokenZuLingV3`, `/userInfoV2`, and `/userInfoWangQianV3`.

## Login Callbacks
- `SsoLoginCallBackController.java` exposes `/sfb/login`, GET `/sfb/loginByTicket` with `source=LEASE`, `/sfb/loginByTicketV2`, POST `/sfb/loginByTicketZuLingV3` with `source=LEASE`, and `/sfb/loginByTicketWangQianV3`.
- `SsoLoginCallBackServiceImpl.java` creates or finds local users using `uuid`, `cardid`, `name`, and `mobile`, then calls `TokenService.createToken`.

## Common Utils And Rent APIs
- `CommonDataDetailUtils.java:46` and `CommonDataListUtils.java:47` use the same `remoteData` URL and demonstrate TreeMap plus `md5(key)` generation for `generateKey`.
- Rent business controllers include `RentController.java` and `RentCustomController.java`.


<!-- MEMORY_FIELDS
{
  "category": "software_repo",
  "name": "rental_v1_repo",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "entities"
}
-->