# HANDOFF-CHAIN-task3014-visitlog-hop16-20261202-1522（实体记录）
记录 hop15→hop16 交接状态，写于 2026-12-02；第4节为 hop15 交接状态，当前诊断见 `task3014_visitlog_gateway_diagnosis`。

## 位置与链路
- 路径：`D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop16-20261202-1522.md`；chain_id=`task3014-visitlog`，hop=15，无 maxHops；终止只看第4节清空，文档冲突以文档为准。
- 2026-12-02 15:20:47 复用会话确认阻塞仍在（四端口均 LISTENING），成本触顶→hop16；hop16 排程 15:26:00（session `514c8685…`），prompt 仅文档路径+第9节+chain 元信息；hop16 按第9步继续并再次触顶交接。

## 目标与步骤
- 目标（禅道 #3014/story 1558）：服务注册到 test 网关、本地代理指向 test 网关；按库表差异 visitLog 走 dev 网关、auth 留 yulin；G 详情 UV 1→2、C 端仅埋点不展示；用户硬约束见第5节。
- 第4节优先级：①G 登录成功（阻塞：后端用户查询500）；②登录后 agent-browser 纯前端 UV 1→2 截图；③验证门（截图→自检→present+内嵌→用户确认）；④三分支提交+禅道#3014附图回写；⑤hop1低优遗留（8150 smoke、ProcessDetail visitLog）；⑥清理（截图待确认并在回写后删除）。
- 第9步：聚焦后端500，复用会话先确认阻塞仍在，根因见 `$TEMP/cf-9211.log`，决定加列/加头/切dev网关，禁直接调接口绕过；触顶交接hop16。
- 第3节已完成勿重跑：验证码链有效、userLogin 200、auth服务9211注册yulin生效、会话可达、网关visitLog 200、404已解决。

## 根因与未改码
- 根因契约不匹配：Feign `RemoteUserService.java:394-396` 仅发 `@RequestHeader(SecurityConstants.FROM_SOURCE)`，controller `SysUserController.java:290` 要求 `@RequestHeader("zhi-project-id")` 且无默认值；`:313` 同头已有 `defaultValue=INNER` 模式。
- `BANK_AUTH_ENABLED` 缺列（test库/达梦）可能是修头后的第二层阻断。
- 未改码：修复需后端源码修改+重建jar+受控重启9211，与原交接“勿重启9211/jar留到验证完成”冲突；P0要求计划审查+人工确认，无人值守不可自行裁决，原样交接。

## 状态与下一步
- 本跳未跑前端验证门截图、提交推送、禅道回写或清理，均依赖登录成功。
- hop16接续需用户裁决：推进 fix a → G 登录 → 纯前端 UV 1→2 截图 → 验证门 → 三分支提交+禅道回写+清产物；完成前链路不终止。

<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "task3014_visitlog_handoff_hop16",
  "source_extraction_id": "7151efd1d692460fbfd058033637bc72",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 7,
  "memory_type": "entities"
}
-->