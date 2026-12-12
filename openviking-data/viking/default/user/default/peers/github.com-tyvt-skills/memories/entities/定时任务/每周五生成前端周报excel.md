# 每周五生成前端周报Excel
github.com-tyvt-skills 的每周定时任务，生成当周【前端研发周报】Excel（负责人田野，含本人完成的后端任务），自主完成不反复提问。

## 触发与配置
- 每周五 16:00（Asia/Shanghai）触发；rrule `DTSTART;TZID=Asia/Shanghai:20261211T160000 / RRULE:FREQ=WEEKLY;BYDAY=FR`。
- 任务 ID：`schedule-5daa2898-941b-4687-98a8-b60c555f62df`，status=active，updatedAt 2026-12-11T08:00:00.518Z。
- target.kind=new，cwd 为 `C:\Users\Administrator\Documents\deepseek-harness\default-workspace`，agentPreset=standard；下次投递 2026-12-18 16:00（Asia/Shanghai）。

## 模板与结构
- 时间范围本周一至周五，下周计划为下周一至周五；参考工作区最近一份周报（如 `研发-前端-田野-本周工作总结(2026.11.23-11.27).xlsx`），用 openpyxl 沿用表头/列结构/样式/填写口径。
- 两个 sheet：「本周工作总结」「下周工作计划」；各 12 列：序号|负责人|项目名称|分支名称|禅道ID|工作内容|开始时间(yyyy/mm/dd)|结束时间(yyyy/mm/dd)|完成时长(h)/预计时长(h)|任务类型|目前进度|备注。
- 标题行形如「研发部YYYY.MM.DD 至 YYYY.MM.DD 工作总结/工作计划」；任务类型主要为「功能开发」「BUG修复」；禅道ID 形如「任务2604」「Bug6714」；备注常见「功能开发完成并自测通过」「缺陷修复完成并自测通过」。
- 后端任务同样纳入：任务类型填「功能开发」，工作内容保留「后端/【后端】」前缀，备注写「后端开发完成并自测通过」或「后端修复完成并自测通过」。

## 数据来源与输出
- 禅道经 DBX 连接新库（account=tiany，表 zt_effort/zt_task/zt_bug）拉取本周一至周五田野登记记录，work 即标题据此归类，后端口径记录不得剔除；补查本周完成且 finishedBy/closedBy=tiany 的任务（无日志取 consumed 再 estimate）；结合会话历史补漏；负责人统一填「田野」。
- 下周计划必填：拉取 assignedTo=tiany 且 status 未 closed/resolved 的 Bug、未 closed/done/cancel 的任务逐条写入；预计时长任务取 estimate（无则 left）、Bug 填 0.5；进度与备注按禅道状态写。
- 保存到工作区根目录，命名 `研发-前端-田野-本周工作总结(YYYY.MM.DD-MM.DD).xlsx`，完成后用 present 展示文件。
- 本机终端 GBK 解码 UTF-8 会中文乱码：openpyxl 读到的中文先写入 $env:TEMP 的 UTF-8 临时文件再用 read 工具读取，不要据乱码判断内容。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "定时任务",
  "name": "每周五生成前端周报Excel",
  "source_extraction_id": "b017d124df904173957ca79b7c9c5c4f",
  "version": 1,
  "memory_type": "entities"
}
-->