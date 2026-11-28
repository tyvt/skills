- 回写时若记忆文件名含空格（如 `coluna esquerda com scroll limitado.md`），会导致 URI 漂移、back_status=null 而被 skip；此类条目本轮跳过即可，不强行修复，并在简报中如实说明 skipped 数量与原因。
- 若 apply 因 `ov` 规范化了标题含 `/` 的 URI 而报告某条被 skip，在判定失败前先核实规范化后 URI 的 frontmatter：写入可能已生效（例如已出现 `audit_status: valid`）；此时应报告为实际已应用、无遗漏，而非真正的跳过。
- 当 `ov` 写 API 把含空格的文件名规范化为下划线时，frontmatter 会落到一个新建的下划线命名副本上，而原空格命名文件保持未更新；检查本地 OpenViking 镜像以区分既有重复对与新产生的产物。
- 此类规范化后，不要用 MCP edit 工具修复原空格命名 URI（该编辑可能超时）；按不重试规则，将条目记为跳过并继续，不删除重复副本、不改正文语义。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "URI规范化与跳过处理",
  "source_extraction_id": "267039fe8e76409da14e5930fa11ab0c",
  "version": 1,
  "memory_type": "preferences"
}
-->