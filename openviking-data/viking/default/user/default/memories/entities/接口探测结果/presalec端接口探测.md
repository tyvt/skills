# presale C端接口探测结果
story1546 分支 `zhi3-presale` 在本地 9213 的接口探测结果，2026-12-11 查证。

## 服务与端口
- jar `zhi3-presale-3.0.0-SNAPSHOT.jar` 监听 `9213`；先前查到 PID 32280，最新连接表显示 PID 21204 持有 `9213`/`8719`，`Get-NetTCPConnection -OwningProcess` 看到 `:::9213`，8080/all 等端口 TCP 拒绝。
- 交接/部署面板中的 8080 已过期；用户选“已启动，重新探测”属实，证实后端启动在 9213。

## 接口结果
- 经 9213 逐接口 POST 探测 C 端接口全部 code=200：loginByTicket（返回 token、userId=null）、mine、detail、verificationInfo、certificate；用真实 id=488 调 submit 触发真实流程。
- 浏览器首次经 8202 同源代理调 loginByTicket 返回 token（工具输出脱敏为 `[REDACTED]`、userId=null），随后浏览器 fetch 同端点返回 token:null（HTTP 200、bodyLen=97）；该端点可能有状态、token 一次性发放。前端 `src/api/leaseContract.js` 已有 `loginByTicket(data)` 封装，后续需查 ticket 参数来源。
- mine 返回真实 list 共20条，含真实 id 2109628820558536706、相城区康元路真实地址；前6条为 `(mock)` 后缀历史种子数据。detail/verificationInfo/certificate 必须用 mine 返回的真实 id，用 id=1 会 400/405；detail 返回 14 个字段（bizState/approveState/houseAddress/lessorNames/lesseeNames 等）。

<!-- MEMORY_FIELDS
{
  "category": "接口探测结果",
  "name": "presaleC端接口探测",
  "source_extraction_id": "54a28df107a74a93863145a41f497b31",
  "version": 1,
  "memory_type": "entities"
}
-->