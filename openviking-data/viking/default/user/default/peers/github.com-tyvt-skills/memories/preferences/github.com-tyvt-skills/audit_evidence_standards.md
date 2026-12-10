# 摘要
- When extracting verification symbols, cover all technical identifiers and Chinese terms, not only backtick content; filter out session IDs, hashes, and generic words.
- Broad substring hits in generic symbols, aggregate repositories, and cache directories do not count as evidence; only precise hits in real business source code for specific filenames, API paths, long unique identifiers, and distinctive assertions count as evidence.
- Use progressive narrowing for evidence checks: first build a project-repository map and confirm that referenced files and key identifiers exist, then search the whole repository for distinctive assertions such as function names, constants, APIs, CSS classes, and Chinese phrases, then filter noise like `package-lock`, bundles, `assets`, `docs`, `e2e`, `worktrees`, archives, AGENTS.md notes, and dist output to keep only real source hits in source trees such as `src/`, and finally confirm borderline items.
- A basename/filename index alone is insufficient: generic filenames such as detail.vue appear across many repositories, so the claimed project repository must be cross-checked with distinctive symbols before counting a hit as evidence.
- If a broad token scan produces noisy generic matches across repositories, stop it immediately and switch to a compact verifier restricted to each memory's own repository using distinctive tokens and exact source files.
- Treat archived memory and tooling directories, such as `skills/memory-migration-archive`, as circular evidence and exclude them from real-code evidence scans.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_evidence_standards",
  "source_extraction_id": "4ae9e5502a994dd1b4145b772a69ab33",
  "peer_id": "github.com-tyvt-skills",
  "version": 15,
  "memory_type": "preferences"
}
-->