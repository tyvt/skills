# DSH 计划模板
DSH 修改文件前使用的计划文档模板，要求先审查并人工确认，且前端任务必须实机验证。

## 文档结构
- frontmatter 包含 status: draft、human_confirmed: false、risk: low、review_override: false、session: <sessionId>、title: <一句话任务名>。
- 正文六节：一、前因后果；二、已核验事实；三、实施方案（分步表格）；四、风险与回滚（表格）；五、验证计划；六、范围。
- 「已核验事实」为硬门：每条必须给出「文件:行」证据（如 `src/api.py:241`），禁止无证据条目。
- 「实施方案」表格列为 步骤/落点文件:函数/改动/验证；「风险与回滚」表格列为 风险/缓解/回滚或开关（如 env、开关、独立 commit）。
- 「范围」列出涉及的插件/文件清单并明确不做什么。

## 验证与提交规则
- 验证计划需写单测命令、selftest、静态检查；未执行的写「未执行」；有量化验收口径则写明。
- 前端任务（UI/页面/样式/交互）必填：agent-browser 实机验证 + 录屏/截图证据，用户确认通过后才提交推送（git 仓）/回写禅道（有链接）。
- 提交类提问不得在计划确认轮弹出。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "dsh_plan_template",
  "source_extraction_id": "583024ba346b4753ab2353f5e7d68980",
  "version": 1,
  "memory_type": "entities"
}
-->