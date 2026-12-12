# Summary
2026-12-11，助手核对后确认库中 hash 经 python bcrypt 验证匹配 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/password}}`（True），账号 active 状态有效，验证码 `Gnmi` 通过校验（否则会报“验证码错误或已失效”），并排除交接文档预设的两条分支；失败点唯一锁定在 `CendLoginService.java:86` 的 `matchesPassword(...)`，判断几乎必然是远程 `getUserInfo` 返回的 `SysUser.password` 为 null/被安全过滤清空，而非库中 hash 错误。
# 2026-12-11 (Friday) ChatLog:
**assistant [peer=D--repository----------H5]**: 决定性证据链已完整闭合，且排除了交接文档预设的两条分支。核对当前事实：库中 hash 经 python bcrypt 验证**确实匹配 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/password}}`**（`True`），验证码 `Gnmi` 也通过了（否则会报"验证码错误或已失效"）。因此失败点唯一锁定在 `CendLoginService.java:86` 的 `matchesPassword(...)`——几乎必然是**远程 `getUserInfo` 返回的 `SysUser.password` 为 null/被清空**（安全过滤），而非库中 hash 错误。

本会话成本已严重触顶（155k>150k，且本跳持续告警）。按交接规则，把决定性发现与最后一公里的明确动作写成交接文档，排下一跳接续。

先写交接文档（增量骨架，遵循模板）：
**user [peer=D--repository----------H5]**: <path>D:\plan\苏州市区租赁一件事H5\HANDOFF-CHAIN-cend-login-realuser-hop26-20261211-1843.md</path>
<type>file</type>
<content>
Created file
</content>

<!-- MEMORY_FIELDS
{
  "event_name": "C端登录失败点锁定",
  "goal": "登录排障定位",
  "summary": "2026-12-11，助手核对后确认库中 hash 经 python bcrypt 验证匹配 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/password}}`（True），账号 active 状态有效，验证码 `Gnmi` 通过校验（否则会报“验证码错误或已失效”），并排除交接文档预设的两条分支；失败点唯一锁定在 `CendLoginService.java:86` 的 `matchesPassword(...)`，判断几乎必然是远程 `getUserInfo` 返回的 `SysUser.password` 为 null/被安全过滤清空，而非库中 hash 错误。",
  "ranges": "4-5",
  "source_extraction_id": "1c6d25b3a0ce4ec2a3beae051d6e7d36",
  "version": 1,
  "memory_type": "events"
}
-->