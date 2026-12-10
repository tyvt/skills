- Select verification repositories by memory type: verify tool, preference, and knowledge memories in `skills/` or the OpenViking repository, and verify business memories in the corresponding business repository.
- Verify tool or rule knowledge memories directly in the `skills/` directory and AGENTS files; exclusions for `skills/` apply only to project-code assertions, not to memories whose topic itself is a tool or rule.
- Map repositories from the exact project name in the memory text (for example, "苏州市房地产监测V3项目"); do not guess from local keywords such as "portal", because wrong mapping causes wrong verdicts.
- `git grep` at a repository root can miss submodule content; use filesystem traversal that includes submodules and skips large directories, especially covering submodules such as zhi2-mobile-shimin and zhi2-web-admin.
- A submodule directory existing does not mean its source is initialized; confirm file count and source content before treating no hits as missing evidence.
- When Chinese directory names are garbled on the filesystem, exact Chinese path traversal returns empty; traverse the whole tree and match usable path substrings.
- When verifying current source state, check source files only and exclude `dist/`, build outputs, and archived copies; generated or archived copies cannot prove current source behavior.
- Verify memory claims about Zentao bugs against the Zentao database in one batch query for exact bug IDs, status, and resolution details, rather than relying only on repository code hits.
- If probing excluded `e2e`, run a targeted probe including e2e paths before judging e2e-related memories.
- For real source evidence, exclude memory archives and dump mirrors such as `skills/memory-migration-archive/` and `openviking-data/`; they are circular self-references and cannot count as code evidence.
- When a same-name-file sampling cap (such as only the first 8 same-name files per memory) causes a MISS, do not accept the verdict directly; traverse all real project source, extract all core symbols once with a unified regex, and recheck the MISS.
- Treat memory-cited paths as project-relative, not `D:/repository`-relative; resolve cited file basenames to actual repository paths before using MISS results as evidence.
- No console Windows com codificação GBK, imprimir ou registrar caminhos chineses gera `UnicodeEncodeError: 'gbk' codec can't encode character`; configure E/S UTF-8 ou escape a saída para não abortar a varredura.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_repo_mapping",
  "source_extraction_id": "64f7f32e1151485c9407dec9a587b49c",
  "peer_id": "github.com-tyvt-skills",
  "version": 14,
  "memory_type": "preferences"
}
-->