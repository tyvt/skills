- 回写前确认 apply 脚本路径位于项目 scripts 目录，工作目录为 D:/repository/skills。
- 回写前对所有候选正文做最终隐私与敏感信息扫描；完成后清理临时校验脚本，仅保留 cache 中间产物；审计中间文件统一放在 ~/.dsh/cache/memory-audit/，不写入项目目录。
- 判定结果字段中 judgment 只用 valid/invalid，note 截断到 500 字符；回写前重读 sha 校验，正文任何改动都必须更新 sha，否则回读校验失败。
- 回写全部完成后再运行 stats 获取准确覆盖率数字，简报中的覆盖率采用 stats 结果。
- 应用判定前确认 result.json 已从正确工作目录重新生成；若错误目录下的兜底 apply 已启动，先终止并按正确路径重跑，避免写回旧结果。
- 审计简报按固定结构给出：覆盖率行（总记忆数、已抽查数与百分比、剩余数、累计 valid/invalid）、本轮结果（抽查数→valid/invalid 计数）、逐条依据（按编号标注 ✅valid/❌invalid，并给出项目/关键符号与命中或未命中证据；至少覆盖无效项的编号、关键符号与不成立的证据）、回写校验行（applied 数、verify=ok 全部通过情况、skipped 数及原因；无跳过则如实声明），以及收尾范围声明（未改记忆正文语义、未删除记忆、未提交 git）。

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "writeback_prechecks_reporting",
  "source_extraction_id": "5d5beebf78c24e34bcdd7b93a68d7afe",
  "peer_id": "github.com-tyvt-skills",
  "version": 21,
  "memory_type": "preferences"
}
-->