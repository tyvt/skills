# 禅道缺陷 7194 权数更新批量保存失败
禅道缺陷 7194：业委会选举表决详情页点「权数更新」弹窗报「该表决权数更新异常异常：java.lang.RuntimeException: 批量保存失败，请确认」，根因在后端 estate-manage，前端无逻辑错误，最终定因待用户提供日志或库连接。

## 问题与现象
- 链接 `http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7194`；禅道备注栏无 commented，仅 opened/assigned；已核对截图与前后端代码。
- 现象：表决详情页点「权数更新」弹窗报错（截图已确认），页面 `/autonomy/ywhgl/ownerElection/vote/2128083461511606272`。
- 前端 `owner/vote/detail.vue:686` 的 `updateWeight()` 仅 `POST /autonomy/decision/updateDecisionPlayerAndWeight {decisionId}` 并原样展示后端 msg，无 bug。

## 根因与异常链
- 根因在后端 estate-manage；"异常异常"系三层包装叠加：`DMSqlSessionUtil.batchSave:49` 抛 RuntimeException("批量保存失败，请确认") → `DecisionServiceImpl:1799` 包"异常：" → `DecisionServiceImpl:2923` 包"该表决权数更新异常"。
- 调用链：`DecisionServiceImpl:2917` → 私有方法依次执行 `initializePlayer`（`:1795` 批量 batchSave 决策参与人）、`decisionWeightRangeService.initialize`、`updateWeight`；任一 batchSave 失败即报错。
- 缺陷一：`DMSqlSessionUtil:48-49` 仅 `log.error("批量保存失败:" + 原始异常)` 后抛笼统异常，原始错误只留在后端日志，前端无法判定。
- 缺陷二（高嫌疑）：`DecisionServiceImpl:2943-2946` 的 `deleteByDecisionId`（清空旧参与人）被注释，重复「权数更新」时旧参与人残留可能撞唯一键，需数据/日志证实。

## 阻塞与下一步
- 定因阻塞：原始异常（唯一键冲突/字段超长/数据格式？）只在后端日志「批量保存失败:」行；DBX 现有连接无锡山业务库（仅惠山/苏住房/榆林等），无法查决策 `2128083461511606272` 是否重复参与人。
- 已请用户提供其一：决策 `2128083461511606272` 约 `2026-12-02 20:00` 前后含「批量保存失败:」的后端日志，或锡山业务库 DBX 连接（查 `decision_player` / `decision_weight_range` 重复记录）。
- 拿到后即可确认根因并给精确修复，不盲目改代码；当前工作区是前端仓库，后端修复需切到 estate-manage（其下多个子模块已有未提交改动）。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7194",
  "source_extraction_id": "54f48e4b92a2439cb874bbc9acea0b66",
  "version": 1,
  "memory_type": "entities"
}
-->