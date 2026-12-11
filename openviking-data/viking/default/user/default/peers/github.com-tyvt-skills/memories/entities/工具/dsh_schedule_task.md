# dsh-schedule-task（DSH schedule_* 工具技能）
DSH Web 的 schedule_* 工具技能：用宿主持久化定时任务在到点后恢复原会话并向 agent 投递 prompt。

## 用途与存储
- 以 rrule（RFC 5545 子集）表达指定时刻/每隔 N 秒/每天/每周/复杂日历规则，自动触发 agent 指令；任务出现在 DSH Web 自动化任务列表，可查看/暂停/删除。
- 任务存于 `C:\Users\Administrator\.dsh\storages\schedule.json`，随 Web 重启保留；到点宿主按 target 恢复相关会话并投递 prompt。
- 资源基目录 `C:\Users\Administrator\.`，相对 `dsh\skills\dsh-schedule-task` 解析为 `C:\Users\Administrator\.dsh\skills\dsh-schedule-task`；按需加载资源，token-guard 仅保留正文前 2500 字，按已给步骤执行、不整篇重读。

## 前置条件
- 当前会话须暴露 schedule_create/edit/list/view 四工具；缺失时重启 DSH Web 并新开会话，勿用 schtasks/写文件替代（不进 DSH Web 存储，Web 看不到）。
- 会话工具表创建时冻结，改预设须重启 DSH Web 并新开会话，当前会话不热加载。
- standard 预设须启用 tool-schedule：配置在 `C:\Users\Administrator\.dsh\profiles\web\cordis.patch.yml` 的 preset-standard 插件列表，tool-schedule 下不应有 disabled: true；full-tools 预设亦无此禁用。
- 必须由主 agent 调用，运行时拒绝 delegated subagent（subagent_session）。

## 工具与投递
- 运行时仅 schedule_create/list/edit/view；旧文档六选择器与两个已废弃变更工具不存在，schedule_list/edit/view 详细签名未获取（正文在 schedule_list 处被 token-guard 截断）。
- schedule_create(prompt, title, rrule, target)：prompt 非空；title 非空、去空白 ≤120 字符、不从 prompt 派生、须显式给；返回任务视图含 id（形如 schedule-<uuid>）、scheduledAt（UTC）、scheduledAtLocal（本地）；文档示例为每日复盘。
- rrule 两段式换行分隔：首行 `DTSTART;TZID=Asia/Shanghai:yyyyMMddTHHmmss`（或 UTC 以 Z 结尾），次行 `RRULE`；一次性用 `RRULE:FREQ=DAILY;COUNT=1`。
- 规则：FREQ=DAILY|WEEKLY|MONTHLY|YEARLY|HOURLY|MINUTELY；HOURLY/MINUTELY 不带 BY 部分；BYSETPOS ≤31；COUNT ≤1000，更长用 UNTIL（UTC、Z 结尾）；DTSTART 须为存在的本地时间、可在过去，首次投递取创建后第一个发生时刻；TZID 跨夏令时保持本地钟表时间。
- target 三选一（来自运行时 tool schema 已核对）：this_session 投到创建会话（Web 列表在该会话可见，同会话串行等待上次、只保留期间错过的最后一次）；new_once 首次开新会话、之后都投该会话；new 每次开不同新会话；new_once/new 可在非创建会话产生新会话。"换会话看不到"取决于 target 与涉及会话，不再绝对。

## 未实测与实测
- new_once/new 在 schedule.json 的落库形状仍未实测，勿据此推断字段细节。
- 2026-12-10 观察到 new_once 任务视图中 target 形如 `{kind:"new_once", sessionId:"session-<uuid>", create:{cwd, agentPreset}}`（本次 cwd=`D:\repository\skills`、agentPreset=`standard`）。


<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "dsh_schedule_task",
  "source_extraction_id": "1179f2efa6b24440b08ae42529e631ee",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->