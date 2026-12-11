# decisionRangeIds 为空问题
该问题发生在无锡西山 V2 zhi2-web-admin 的自主决策自检链路中，关注 decisionRangeIds 为何返回空列表。

## 登录与令牌诊断
- 2026-12-09 报告登录 Redis 为 `192.168.1.12:6379`、db `0`、无密码；`login_tokens:user:*` 查询和 `GET` 分别返回 `b'*0\r\n'` 与 `b'$-1\r\n'`。
- 下结论前确认实际 `TheState.VALID`：相关记录 `theState=2`；若 VALID≠2，后备查询本身会为空。JWT payload 仅含 `terminal_type`、`user_id`、`user_name`、`token_type`、`token`，不含 `idNumber`。
- `TokenService.getLoginInfo(String accessToken)` 从 JWT 读取 `tokenType`/`token`，调用 `redisService.getCacheObject(getRedisTokenKey(tokenType, token))` 获取 `AppLoginInfo` 或 `UserLoginInfo`；异常按 info 记录并返回 null。
- `getRedisTokenKey` 对 APP 使用 `CacheConstants.REDIS_APP_TOKEN_KEY + token`，对 USER 使用 `CacheConstants.REDIS_USER_TOKEN_KEY + token`；`getRedisTokenKeyByUserId` 查询 `getRedisUserIdKey(userId) + ":*"` 并执行 `multiGetCacheObject`。
- `SecurityUtils.getCtUserLoginInfo()` 通过 `AuthUtil.convert2Ct` 将 `UserLoginInfo` 转为 `CtUserLoginInfo`，并把 `extensions` 中的 `realName`、`realNameStatus`、`phone`、`idType` 以及来自 `UserExtensionName.ID_NUMBER` 的 `idNumber` 复制过去（`AuthUtil.java:79`）。

## 生成逻辑与数据
- `APPDecisionServiceImpl.java:984,1000-1027` 中 `decisionRangeIds` 由 `selfDecisionRangeIds()` 生成，使用登录用户的 `ctUser.getIdNumber()`，不信任前端参数，查询两张表，即使首行的 `StrUtil.isBlank` 检查不匹配也会失败关闭为空列表。
- autonomy 开发库中给定 `decisionId` 的 `T_DECISION_PLAYER` 为 0 行，`T_DECISION_RESPONSE` 为 1 行，`DECISION_RANGE_ID=2130548907108220989`，加密后的 `DECISION_PLAYER_ID_NUMBER` 以 `9AAD7F29...` 开头。
- 记录的结论是后备逻辑用登录明文身份证号与存储密文身份证号比较；不匹配时返回 `decisionRangeIds: []`，本地日志无异常 warn。

## 验证与处置
- 本地服务已重启并注册到 Nacos `192.168.1.129:9606`，Tomcat 端口 `9606`，PID `19572`；hop3 验证结束但本地服务保持运行供测试。相同 token/参数直调返回 HTTP 200 和 `decisionRangeIds: []`，因此不是路由或部署问题。
- curl 网关解析到 `192.168.1.80/.30`，与本机不同，但本机直调复现空结果；要让 `decisionRangeIds` 非空需修改自检中的身份证号匹配逻辑，涉及上一轮安全加固，需用户确认。
- 禅道 7192 记录投票详情中的楼栋号模糊搜索问题，对应 `zentao_bug_7192`；禅道 7194 记录身份证号双重加密问题，对应 `zentao_bug_7194`。

<!-- MEMORY_FIELDS
{
  "category": "缺陷根因",
  "name": "decision_range_empty",
  "source_extraction_id": "b454ff581b6940e7af3e1eb4140b6491",
  "version": 1,
  "memory_type": "entities"
}
-->