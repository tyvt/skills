
# Lease One Thing V1 仓库
遗留的 V1 仓库，作为 story1546 SUFB 登录与接口迁移的只读参考。

## 仓库事实
- 当前分支为 master。
- 分支 origin/shiqu-dev 存在。
- 本任务禁止切换到用户指定的分支。

## 关键锚点
- SfbUserController.java 与 SfbUserServiceImpl.java 的第 53、90 行。
- SfbUserRemoteService.java 第 23 行，以及 SsoLoginCallBackController.java。
- TJyUserInfoController.java。
- CommonDataDetailUtils.java 第 46 行，以及 CommonDataListUtils.java 第 47 行。
- RentController.java；SUFB SSO 参考端点为 /transaction/user/sfb/login。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "code_repository",
  "name": "lease_one_v1",
  "source_extraction_id": "6857f536cf444409870db4778b7e1b6c",
  "version": 1,
  "memory_type": "entities"
}
-->