# 计划文档模板 TEMPLATE.md
这是位于 `D:\plan\skills\TEMPLATE.md` 的 DSH 计划文档模板，用于规范化任务计划的编写格式。

## 位置与元数据
- 路径：`D:\plan\skills\TEMPLATE.md`，文件共 34 行
- Frontmatter 字段：status（默认 draft）、human_confirmed（默认 false）、risk（默认 low）、review_override（默认 false）、session（sessionId）、title（一句话任务名）
- 正文以 H1 任务标题开头

## 分析与方案章节
- 一、前因后果：任务/Bug 背景、问题现象、根因，一句话说清「为什么要做」
- 二、已核验事实：硬门要求每条必须给「文件:行」证据，禁止无证据条目
- 三、实施方案（分步）：表格含步骤、落点文件:函数、改动、验证四列

## 风险与收尾章节
- 四、风险与回滚：表格含风险、缓解、回滚/开关三列，回滚可用 env/开关/独立 commit
- 五、验证计划：单测命令、selftest、静态检查；未执行写「未执行」；量化验收口径（若有）
- 六、范围：涉及的插件/文件清单；明确不做什么


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "文档模板",
  "name": "plan_template",
  "source_extraction_id": "66852b43a02f43a09e2883ef5ea7f932",
  "version": 1,
  "memory_type": "entities"
}
-->