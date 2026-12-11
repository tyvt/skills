# DSH 计划模板
`D:\plan\TEMPLATE.md` 是 DSH 计划文档模板，定义计划状态元信息、章节结构、证据与验证要求。

## 文档结构
- 顶部 front matter 字段为 status、human_confirmed、risk、review_override、session、title。
- 章节依次为「一、前因后果」「二、已核验事实」「三、实施方案（分步）」「四、风险与回滚」「五、验证计划」「六、范围」。
- 「三、实施方案（分步）」使用列名为步骤、落点文件:函数、改动、验证的表格。
- 「四、风险与回滚」使用列名为风险、缓解、回滚/开关的表格。

## 硬门要求
- 「二、已核验事实」每条必须给出「文件:行」证据，例如 `src/api.py:241`，禁止无证据条目。
- 「五、验证计划」要求写明单测命令、selftest、静态检查；未执行写「未执行」，有量化验收口径时写出口径。

## 前端与提交
- 前端任务（UI/页面/样式/交互）必须在验证计划中写入 agent-browser 实机验证与录屏/截图证据。
- 前端任务必须用户确认通过后才提交推送（git 仓）或回写禅道（有链接），提交类提问不得在计划确认轮弹出。

## 范围
- 「六、范围」要求列出涉及的插件/文件清单，并明确不做什么。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工作流",
  "name": "dsh_plan_template",
  "source_extraction_id": "99e21afa074d48278176ab9c31d69c35",
  "version": 1,
  "memory_type": "entities"
}
-->