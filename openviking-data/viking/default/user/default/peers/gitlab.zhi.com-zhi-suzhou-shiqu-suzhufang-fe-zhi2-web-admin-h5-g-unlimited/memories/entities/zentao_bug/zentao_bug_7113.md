# 禅道 Bug 7113
防汛指挥大屏无预警事项时误报「部分数据获取失败」的前端修复任务（chain bug7113-防汛大屏无预警误报）；截至 2026-11-30 代码修复与构建通过，实机验证、提交推送与禅道回写待续。

## 问题与根因
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7113，标题「防汛应急指挥大屏：没有预警事项时不要提示部分数据获取失败」，DBX 连接为「新禅道」。
- 现象：无预警事项（预警级别显示「暂无可用预警」）时仍弹出 toast「部分数据获取失败，请刷新重试」，不应弹出。
- 根因：`src/views/flood/screen/index.vue` 的 `loadAll()`（446-449 行）在 `eventId` 为空（无预警事件）时误置 `dataError=true`，属正常「无数据」而非拉取失败；toast 在同文件 :82 由 `dataError` 驱动。
- `screen-motion` worktree（`merge/screen-only` 分支）无该 toast 字符串，修复应落在主子模块 checkout。

## 环境与验证
- 部署面板 project key `suzhufang-g`，含 local（8165）与 test（8167）环境。
- 计划复审 90/100 通过且用户确认放行；应用单行修复（去掉误置 `dataError=true`、保留真失败提示），并在 `docs/flood/common-errors.md` 新增台账条目。
- 编辑前启动基线构建；范围 ESLint exit 0、`npm test`（test 模式构建）exit 0。
- 实机复现受阻：验证码 OCR 不可靠且后端间歇返回「登录时遇到问题」（环境/后端问题，非代码），按规则不阻塞计划，未伪造通过。

## 交接与待办
- 成本触顶触发硬交接，交接文档 `D:/plan/苏住房G/HANDOFF-CHAIN-bug7113-防汛大屏无预警误报-hop1-20261130-155251.md`；新会话已排定 15:53:28 并确认位于列表顶部。
- 待办：实机验证截图+用户确认 → 提交推送 → 禅道 7113 回写附图 → 清理临时产物。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_7113",
  "source_extraction_id": "94a2302475244ed197a5477cfd108667",
  "version": 1,
  "memory_type": "entities"
}
-->