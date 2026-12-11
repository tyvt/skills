# zentao-analyzer
zentao-analyzer 用于禅道缺陷根因分析、证据收集及受控任务/缺陷回写。

## 定位与入口
- 主 skill 正文只读；base directory 为 `C:\Users\Administrator\.`；相对技能路径 `dsh\skills\zentao-analyzer` 先对 base 解析。
- 细节文件仅在进入对应子场景时读取；token-guard 截断后按已给步骤执行，不整篇重读。
- 工具结果截断时用 `p0_log_read` 窄读，按 2000 字符/40 行控制。
- 附件脚本需在仓库根 `D:\repository\skills` 运行；在 `D:\repository` 运行会找不到脚本。

## 关键入口
- 回写 bug 的推荐脚本为 `D:\repository\skills\zentao-analyzer\zentao-resolve.mjs`；任务回写另有受控流程。脚本只打印 mcp_gateway 序列（8 步）不代执行，需照抄执行且每步必带 `connection_name`+`session_id`。
- 参考材料包括 `references/dbx.md` 与 `references/attach.md`；`dbx.md` 记录回写路径、证据硬门、任务三要素与表结构速查。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "zentao_analyzer",
  "source_extraction_id": "4242abeac8d94afaa47ac36212d41f1b",
  "version": 29,
  "memory_type": "entities"
}
-->