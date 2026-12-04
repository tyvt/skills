# HANDOFF-CHAIN-task3014-visitlog-hop16-20261202-1522
记录 hop15→hop16 交接状态，写于 2026-12-02；第 4 节为 hop15 交接状态，当前诊断见 `task3014_visitlog_gateway_diagnosis`。

## 位置与链路
- 路径：`D:/plan/苏住房防汛C端/HANDOFF-CHAIN-task3014-visitlog-hop16-20261202-1522.md`；chain_id=`task3014-visitlog`，hop=15，无 maxHops；终止只凭第 4 节清空、不看跳数；文档冲突时以文档为准。
- 2026-12-02 15:20:47 复用会话确认阻塞仍在（四端口均 LISTENING），成本触顶→交接 hop16；hop16 排程 15:26:00（session `514c8685…`），prompt 仅文档路径 + 第 9 节 + chain 元信息。
- hop16 按第 9 步继续，触顶再次交接。

## 目标与待办
- 目标（禅道 #3014 / story 1558）：服务注册到 test 网关、本地代理指向 test 网关；按库表差异 visitLog 走 dev 网关，auth 服务留在 yulin；G 详情 UV 1→2、C 端仅埋点不展示；agent-browser 纯前端验证，禁直接调接口绕过；用户硬约束见文档第 5 节。
- 第 4 节优先级：① G 登录成功（阻塞：后端用户查询 500）；② 登录后 agent-browser 纯前端 UV 1→2 截图；③ 验证门（截图→自检→present+内嵌→用户确认）；④ 三分支提交 + 禅道 #3014 附图回写；⑤ hop1 低优遗留（8150 smoke、ProcessDetail visitLog）；⑥ 清理（截图待确认并在回写后删除）。
- 第 9 步：聚焦后端 500，复用会话，先确认阻塞仍在，根因见 `$TEMP/cf-9211.log`，决定加列/加头/切 dev 网关，禁直接调接口绕过；触顶交接 hop16。
- 第 3 节已完成，勿重跑：验证码链有效、userLogin 200、auth 服务 9211 注册 yulin 生效、会话可达、网关 visitLog 200、404 已解决。

## 根因与不改码
- 根因精确为契约不匹配：Feign `RemoteUserService.java:394-396` 仅发送 `@RequestHeader(SecurityConstants.FROM_SOURCE)`，controller `SysUserController.java:290` 要求 `@RequestHeader("zhi-project-id")` 且无默认值；`:313` 同头已有 `defaultValue=INNER` 模式。
- `BANK_AUTH_ENABLED` 缺列（test 库/达梦）可能是修头后的第二层阻断。
- 未改码：修复需后端源码修改 + 重建 jar + 受控重启 9211，与原交接“勿重启 9211 / jar 留到验证完成”冲突；P0 要求计划审查 + 人工确认，无人值守链路不可自行裁决，原样交接。

## 状态与下一步
- 本跳未跑前端验证门截图、提交推送、禅道回写或清理，均依赖登录成功。
- hop16 接续需用户裁决：推进 fix a → G 登录 → 纯前端 UV 1→2 截图 → 验证门 → 三分支提交 + 禅道回写 + 清产物；完成前链路不终止。


<!-- MEMORY_FIELDS
{
  "category": "tech_doc",
  "name": "task3014_visitlog_handoff_hop16",
  "source_extraction_id": "e45dc2084476413c9fcd3e54847e662d",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 5,
  "memory_type": "entities"
}
-->