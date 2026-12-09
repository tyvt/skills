# Summary
The 2026-12-09 handoff required the plan to add a co-owner block to the step 2 housing information section, reuse T_LEASE_CONTRACT_CO_OWNER, and require co-owner consent-to-lease proof when HAS_CO_OWNER=1, as detailed by AttachmentBusCode.LEASE_CONTRACT_RECORD and related configuration.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-v3-szfc-mgmt-be]**: ...java` 的 mapping/方法签名；整理“原接口 → 目标接口”对照。
44 | 3. 在 `story1546-后端设计方案.md` 增补详细计划：新增「接口迁移清单」章节（苏服办用户 / 产权核验外部 / 业务接口差异）+「实施方案」+「验证计划」；把两处注意项写入方案：①第二步房源信息加共有人块（复用 `T_LEASE_CONTRACT_CO_OWNER`，`HAS_CO_OWNER=1` 时必传共有人同意出租证明，详见已有 `AttachmentBusCode.LEASE_CONTRACT_RECORD` 与相关配置）②第一步产权核验**没有暂存**（仅第二~五步顶栏暂存，`BIZ_STATE=0` 只在身份确认后产生，产权核验步骤不落暂存）。
45 | 4. 核对当前仓是否已有可复用 API（`common-api` 本次 pull 新增 `RemoteUserService`、`SysUserInfoVo`、`UserDetailVo`、`SysUserLoginAlias` 等；...

<!-- MEMORY_FIELDS
{
  "event_name": "coowner_block_required",
  "goal": "add co-owner block",
  "summary": "The 2026-12-09 handoff required the plan to add a co-owner block to the step 2 housing information section, reuse T_LEASE_CONTRACT_CO_OWNER, and require co-owner consent-to-lease proof when HAS_CO_OWNER=1, as detailed by AttachmentBusCode.LEASE_CONTRACT_RECORD and related configuration.",
  "ranges": "23-25",
  "source_extraction_id": "bc1e1969e82f40d8ac13201b598fa767",
  "version": 1,
  "memory_type": "events"
}
-->