# 后端密码校验实现
后端仓库 `D:\repository\苏州市房地产检测V3后端仓库-wt-story1546-cend` 的 `com.zhishu.security.auth` 认证实现与数据模型于 2026-12-11 查证，用于判断 C 端账号密码登录可复用设施。

## 密码校验流程
- `AuthServiceImpl.validateForProperty(username, password)`（594-）为内部方法、不可远程调用。
- 该方法解密密码并校验非空及 8-16 位长度、用户名长度。
- 方法按用户名查用户，失败改用手机号 `getUinfo`；校验状态后以 `SecurityUtils.matchesPassword(decryptedPassword, user.getPassword())` 比对，不符抛“用户密码错误”。

## 本地 BCrypt 比对
- `SecurityUtils`（`common-utils/src/main/java/com/zhishu/common/security/utils/SecurityUtils.java`）对 zhi3-presale 可见：`matchesPassword(rawPassword, encodedPassword)`（L193）内部为 `new BCryptPasswordEncoder().matches(rawPassword, encodedPassword)`（L194-195）。
- 2026-12-11 确认可在 zhi3-presale 本地比对密码；此前“zhi3-presale 未见 BCrypt 设施”的判断已被 `SecurityUtils` 推翻。


<!-- MEMORY_FIELDS
{
  "category": "后端认证模块",
  "name": "password_validation",
  "source_extraction_id": "da4644c69c664d649c040586f938419b",
  "version": 1,
  "memory_type": "entities"
}
-->