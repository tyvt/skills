# RemoteUserService（实体记录）


# RemoteUserService
Java remote service interface exposing user and company APIs under /system/user.

## 描述
- Located at common-api/src/main/java/com/zhishu/commonApi/system/api/user/RemoteUserService.java.
- Declared as public interface RemoteUserService.

## User Lookup
- POST /system/user/getByUserName and /system/user/getByUserId look up users by name or id.
- POST /system/user/getByPhone, /system/user/getByIdNumber, and /system/user/getByLoginAlias look up users by phone, ID number, or login alias.
- POST /system/user/getUserIdsByNickName returns user ids by nickname.

## Account And Lists
- POST /system/user/listByUserNames and /system/user/listByUserIds list users by names or ids.
- POST /system/user/listByUserGroup, /system/user/listAll, and /system/user/listUserRoleByUserId list groups, all users, or user roles.
- POST /system/user/register, /system/user/addSsoUser, and /system/user/queryThirdLoginUser handle registration or third-party login users.
- POST /system/user/detail, /system/user/getUserInfo, and /system/user provide user detail or info endpoints.
- POST /system/user/updateStatus, /system/user/updatePhone, /system/user/delete, and /system/user/checkAccountOccupied update, delete, or check accounts.

## Company Relations
- POST /system/user/company/bind and /system/user/company/unbind bind or unbind a company.
- POST /system/user/company/listActive and /system/user/company/hasOtherActive query active company state.
- POST /system/user/company/changeActiveByCompany changes active company state.
- POST /system/user/company/replaceRoles and /system/user/company/appendRoles manage company roles.
- POST /system/user/company/resyncPortal resynchronizes portal data.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "java_interface",
  "name": "remote_user_service",
  "source_extraction_id": "0bc042264a98472bb6f77a5d385a1ab6",
  "version": 1,
  "memory_type": "entities"
}
-->