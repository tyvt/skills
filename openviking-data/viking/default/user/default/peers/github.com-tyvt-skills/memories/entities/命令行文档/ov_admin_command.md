# ov admin 命令（记录）
`ov admin` 管理账号、用户、角色、组和 API key，需要管理员/root 权限。

## 账号
- `ov admin list-accounts --sudo` 用 root API key 列出账号。
- `list-accounts` 与 `delete-account <account-id>` 仅 ROOT 可用。
- `create-account <account-id>` 创建账号及其第一个管理员用户。
- `ov admin regenerate-key <account-id> <user-id> --seed <seed>` 按种子生成可预测 API key。
- `set-account-settings <account-id>` 更新允许列表中的设置。

## 用户
- `register-user <account-id> <user-id>` 注册用户。
- `list-users <account-id>` 列出账号下用户。
- `remove-user <account-id> <user-id>` 移除用户。
- `set-role <account-id> <user-id> <role>` 设置角色，ROOT 或本账号 ADMIN 可用。

## 用户组管理
- `create-group <account-id> <group-id>` 创建用户组。
- `list-groups <account-id>` 列出用户组。
- `delete-group <account-id> <group-id>` 删除空用户组。

## 用户组成员
- `list-group-members <account-id> <group-id>` 列出组成员。
- `add-group-member <account-id> <group-id> <user-id>` 添加组成员。
- `remove-group-member <account-id> <group-id> <user-id>` 移除组成员。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "命令行文档",
  "name": "ov_admin_command",
  "source_extraction_id": "c6d962f3ab2c47b094defedfd3afcb9b",
  "version": 1,
  "memory_type": "entities"
}
-->