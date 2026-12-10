# 摘要
- Treat it as globally mandatory to use orchestrate op:"full" for real command execution, builds, searches, and local file reads; it generates the command, applies security_guard, runs pwsh, and returns exit/stdout/stderr.
- Do not use orchestrate op:"tool" for builds, commands, or disk reads; it only performs pure text processing and cannot execute pwsh.
- If a direct narrow command is genuinely needed, first reduce the scope to a single file or single module.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "user": "tiany",
  "topic": "orchestration_workflow",
  "source_extraction_id": "34ab85eaf19346ff946e2dfbeba9d2ce",
  "version": 1,
  "memory_type": "preferences"
}
-->