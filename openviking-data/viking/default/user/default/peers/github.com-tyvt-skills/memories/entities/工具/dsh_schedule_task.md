# dsh-schedule-task（实体记录）
DSH 的 schedule_* 工具技能，用宿主级持久化定时任务在到点时恢复原会话并向 agent 投递 prompt。

## 用途与存储
- 用 rrule 表达指定时刻、每隔 N 秒、每天、每周或复杂日历规则，自动触发一段 agent 指令。
- 任务出现在 DSH Web 自动化任务列表，可在 Web 查看、暂停、删除。
- 任务存于 `C:\Users\Administrator\.dsh\storages\schedule.json`，随 Web 重启保留。
- 技能资源基目录 `C:\Users\Administrator\.`，相对 `dsh\skills\dsh-schedule-task` 解析为 `C:\Users\Administrator\.dsh\skills\dsh-schedule-task`；按需加载资源，token-guard 仅保留正文前 2500 字，按已给步骤执行而不整篇重读。

## 前置条件
- 当前会话须有 schedule_create、schedule_edit、schedule_list、schedule_view；否则不要用 schtasks/写文件替代（不进 DSH Web 存储，Web 看不到）。
- 会话工具表在创建时冻结；改预设须重启 DSH Web 并新开会话才生效，当前会话不热加载。
- standard 预设须启用 tool-schedule：配置在 `C:\Users\Administrator\.dsh\profiles\web\cordis.patch.yml` 的 preset-standard 插件列表，tool-schedule 下不应有 disabled: true；full-tools 预设亦无此禁用。
- 必须由主 agent 调用，运行时显式拒绝 delegated subagent（subagent_session）。
- target 决定投递：this_session 投到创建会话（同会话串行等待上次、只保留期间错过的最后一次）；new_once 首次开新会话、之后都投到该会话；new 每次开不同新会话。"换会话看不到"取决于 target 与涉及会话，不再绝对。

## 四个工具
- 运行时只有 schedule_create/list/edit/view；旧文档六选择器与两个已废弃变更工具不存在。
- schedule_create(prompt, title, rrule, target)：prompt 非空；title 非空、去空白后 ≤120 字符、不从 prompt 派生、必须显式给；返回含 id（形如 schedule-<uuid>）、scheduledAt UTC、scheduledAtLocal 本地的任务视图。
- rrule 两段式、换行分隔：第一行 DTSTART;TZID=Asia/Shanghai:yyyyMMddTHHmmss（或 UTC 以 Z 结尾），第二行 RRULE；一次性用 RRULE:FREQ=DAILY;COUNT=1。
- 规则：FREQ=DAILY|WEEKLY|MONTHLY|YEARLY|HOURLY|MINUTELY；HOURLY/MINUTELY 不带 BY；BYSETPOS ≤31；COUNT ≤1000，更长用 UNTIL（UTC、Z 结尾）；DTSTART 须为存在的本地时间、可在过去，首次投递取创建后第一个发生时刻；TZID 跨夏令时保持本地钟表时间。

## 注意事项
- target 三值来自运行时 tool schema（已核对）；示例为每日复盘这条指令。
- new_once/new 在 schedule.json 的落库形状本次未实测，勿据此推断字段细节。
- 正文在 schedule_list 处被 token-guard 截断，schedule_list/edit/view 的详细签名未获取。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具",
  "name": "dsh_schedule_task",
  "source_extraction_id": "ef3b2fe307a741afb55cb6f89e3b3543",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具",
  "name": "dsh_schedule_task",
  "source_extraction_id": "ef3b2fe307a741afb55cb6f89e3b3543",
  "version": 1,
  "memory_type": "entities"
}
-->