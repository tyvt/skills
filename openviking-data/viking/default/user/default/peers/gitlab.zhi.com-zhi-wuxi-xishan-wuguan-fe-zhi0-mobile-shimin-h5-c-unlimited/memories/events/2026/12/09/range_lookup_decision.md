# Summary
On 2026-12-09, the user chose backend self-resolved decision-range lookup for getMaintainResult instead of relying on a front-end decisionRangeId. The confirmed approach was to derive the login user's rangeIds through SecurityUtils and listDecisionRangeId or listByIdNumberAndDecisionId, set them on the decision response, and use them for record filtering.
# 2026-12-09 (Wednesday) ChatLog:
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 完全可行，而且后端**已经具备**这套能力——不需要依赖前端传参。

**结论**：`getMaintainResult` 可以自己用「登录人证件号 → 名下房屋 → 决策范围」解析出 rangeId，前端传不传都行。你的判断对：依赖前端传 `rangeId` 确实是脆弱点（ elect 路径就是这么修的，但 decision 路径漏了）。

**后端现成能力（证据）**
- `APPDecisionServiceImpl.java:1178-1206` `listDecisionRangeId(decisionId)`：取 `SecurityUtils.getCtUserLoginInfo()` 的 `idNumber/realName` → `remoteHouseObligeeService.queryByCertNumber` 查名下 `houseIds` → 匹配 `decisionRange.houseId` → 返回该用户的 `rangeIds`。这正是"根据登录人和房屋信息过滤"。
- `DecisionPlayerServiceImpl.java:52-58` `listByIdNumberAndDecisionId`：另一条路径，从 `t_decision_player` 按证件号+决策 ID 取参与者（含 `decisionRangeId`）。
- `DecisionResponse.java:146` 有 `decisionRangeIds` 字段，`DecisionResponseMapper.xml:155-161` 支持 `decision_range_id IN (...)`，多套房也能一次查。

**建议设计**（后端自洽，去掉前端依赖）
1. `getMaintainResult` 里忽略/覆盖前端的 `decisionRangeId`，用 `SecurityUtils` 的登录人证件号调 `listDecisionRangeId(decisionId)`（或 `listByIdNumberAndDecisionId`）自查范围。
2. 把解析出的范围（可能多个）设到 `DecisionResponse.decisionRangeIds`，再查 `selectTMfDecisionRecordList`，天然覆盖同房屋共有人（35316 初衷）又排除其他业主。
3. huishan 分支另补 `maskPlayerNames`（脱敏），与 `yuanqu-wg` 对齐。

**风险点**：`getMaintainResult` 被 common/optional/sort/elect 四类页面共用（`selectMaintainResult`），后端改一次全覆盖，但需回归这四类；自查范围走 `remoteHouseObligeeService` 远程调用，要确认它在 huishan 环境可用。
**user [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: {"answers":[{"id":"approach","selected":[],"custom":"脱敏先不做，其余的按1处理"}]}
**assistant [peer=gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi0-mobile-shimin-h5-c-unlimited]**: 方案确定：后端自查范围，脱敏暂不做。动手前我先建阶段清单，并查清 huishan 分支的实现细节与落点（这是必查事实，避免计划被打回）。

<!-- MEMORY_FIELDS
{
  "event_name": "range_lookup_decision",
  "goal": "choose range lookup",
  "summary": "On 2026-12-09, the user chose backend self-resolved decision-range lookup for getMaintainResult instead of relying on a front-end decisionRangeId. The confirmed approach was to derive the login user's rangeIds through SecurityUtils and listDecisionRangeId or listByIdNumberAndDecisionId, set them on the decision response, and use them for record filtering.",
  "ranges": "14-16",
  "source_extraction_id": "ba2f8ef889e54b079b0068d9cc36f7ba",
  "version": 1,
  "memory_type": "events"
}
-->