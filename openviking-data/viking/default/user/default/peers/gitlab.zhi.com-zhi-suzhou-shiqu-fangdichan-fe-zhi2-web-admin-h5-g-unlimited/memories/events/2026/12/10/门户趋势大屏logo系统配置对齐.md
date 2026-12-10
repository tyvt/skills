# 摘要
用户要求将新迁移的趋势大屏左上角 logo 改为与「原来的大屏」完全一致：同样从系统配置读取，展示样式（尺寸/容器/object-fit/失败兜底）完全相同，属前端 UI 改动须走计划审批 + 前端验证门。链路 chain_id=门户趋势大屏logo系统配置对齐，hop=2，maxHops=10，完成判定=展示完全一致 + 前端验证门用户确认 + 代码提交推送 + 产物清零；于 2026-12-10 恢复会话。本需求 hop1/hop2 两跳均未改动任何项目文件。后续：新建计划经 plan_reviewer 审核 + 人工确认 → 改 MarketHeader.vue → 前端验证门截图 + 用户确认 → 提交推送 + 产物清零。验证状态：构建/E2E 前链基线通过（exit=0、2 passed/98.22%），本需求因未改代码未执行；提交回写未执行（待计划审批 + 验证门）。
# 2026-12-10 (Thursday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: ...验证门只管「是否允许提交/回写」，不阻止如实交接状态，由新会话据此续接。
8. `## 已知坑与禁止重做` — 已试错失败的路径、不要重复的宽搜/整读。
9. `## 新会话第一步` — ≤3 条带可执行命令的动作，首句指明先回报目标与待办；**第一动作必须是读第 5 节 chain 元信息**：若第 4 节「未完成」为空或 `hop≥maxHops`，回报「链路终止（任务完成/达跳数上限）」且**不排下一跳**；否则才按第 36-50 行排 hop+1。...
...
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: <skill_content name="dsh-explore">
<skill_resources>
Base directory for this skill: C:\Users\Administrator\.dsh\skills\dsh-explore
Resolve relative paths mentioned by this skill against the base directory before using them. Load referenced resources only as needed.
</skill_resources>

<skill_instructions>
# dsh-explore — 探索外包

## 何时用

- 未知根/未知层级的代码定位（AGENTS.md P0-2：先列目录再 glob）；
- 同类批量对象 ≥3 的检索（强制扇出）；
- 预估要连续试错 ≥2 次的查找（agent-guard·exploration 会拦主会话第 3 次同 pattern）。

## 怎么用（Team Lead 场景）

1. `spawn_teammate`（context: fresh）派只读探索代理，prompt 模板：

```
只读探索任务，禁止任何写操作与命令执行类工具（read/grep/glob/pwsh 只读）。
目标：<要找什么，业务语义>
根目录：<具体绝对路径，不要全仓>
产出（≤30 行）：命中文件:行号 + 每条一句话说明 + 推荐的下一步窄命令。
找不到就写「未命中+已排除的关键词」，不要继续盲搜。
```

2. 多对象并行：`workflow` 或多个 teammate 同时派发，主控不串行；
3. 收到结论后再回主会话做局部 read（带 offset/limit）。

## 编排器场景（无 Team）

用 `orchestrate {op:"full"}`，request 写明「只检索定位并返回文件:行号与摘要，不修改文件」。

## 约束

- 子代理产出必须 ≤30 行——超长结论本身就是新一轮上下文污染；...
...
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited]**: Let me read the truncated middle section (未完成 items 3-6 and 关键决策 header) to get the complete picture.


<!-- MEMORY_FIELDS
{
  "event_name": "门户趋势大屏logo系统配置对齐",
  "goal": "明确logo对齐需求",
  "summary": "用户要求将新迁移的趋势大屏左上角 logo 改为与「原来的大屏」完全一致：同样从系统配置读取，展示样式（尺寸/容器/object-fit/失败兜底）完全相同，属前端 UI 改动须走计划审批 + 前端验证门。链路 chain_id=门户趋势大屏logo系统配置对齐，hop=2，maxHops=10，完成判定=展示完全一致 + 前端验证门用户确认 + 代码提交推送 + 产物清零；于 2026-12-10 恢复会话。本需求 hop1/hop2 两跳均未改动任何项目文件。后续：新建计划经 plan_reviewer 审核 + 人工确认 → 改 MarketHeader.vue → 前端验证门截图 + 用户确认 → 提交推送 + 产物清零。验证状态：构建/E2E 前链基线通过（exit=0、2 passed/98.22%），本需求因未改代码未执行；提交回写未执行（待计划审批 + 验证门）。",
  "ranges": "16-17,23-30,73-76",
  "source_extraction_id": "1d86cd60d41c4579bdd765abd47611f2",
  "version": 2,
  "memory_type": "events"
}
-->