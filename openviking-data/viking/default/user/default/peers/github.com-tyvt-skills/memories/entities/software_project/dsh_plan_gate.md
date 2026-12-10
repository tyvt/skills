# 摘要
# dsh plan_gate
DSH plan-approval gate plugin created on 2026-11-12 to validate plan file state before edit, write, or apply_patch.

## Original gate
- It validates .plan/<sessionId>.md for status:approved plus human_confirmed:true and rejects execution otherwise.
- It includes TEMPLATE.md with cause/effect, current evidence, staged implementation, risk rollback, and verification plan, plus README.md.
- package.json main points to lib/index.js, and cordis.patch.yml is a bundle patch that must be referenced by a profile to take effect.
- End-to-end tests showed an incomplete plan returning reject/46 with 5 specific rejection suggestions and a complete plan returning pass/78.
- It works with orchestrator op:plan_review (reviewer primary cursor/grok-4.7@256k) to implement review rejection; the new plugin needs a Web restart to load through the bundle patch plus profile reference mechanism.

## Git-write guard (2026-11-14 plan)
- plan-gate is a zero-dependency Node package in the dsh/ tree beside orchestrator-gate and includes selftest.mjs and cordis.patch.yml; baseline selftest.mjs had 21 passed.
- The guard reimplements compute_content_sha in JS byte-identically to Python verify.py: sorted paths, path\x1f content_normalized \x1e per entry, sha256, _review.json excluded, unreadable entries mapped to the DELETED sentinel; it reuses splitSegments/tokenize from orchestrator-gate/lib/index.js.
- isGitWriteCommand has three states: write requires credential check and hash match to pass, not-git returns null, and unknown/missing command or exception rejects fail-closed.
- It intercepts git write subcommands reset/clean/restore/switch/checkout etc.; unknown subcommands default to unknown, non-git pwsh returns null, and it reads root workdir/_review.json, not .plan/_review.json, recomputing content_sha for fixed paths so git write is allowed only when verified and hashes match.
- selftest must cover git.exe/git -C/git -c, write-vs-unknown precedence, _review.json self-exclusion, and args.cwd vs repoRoot consistency; hash equality must call real Python through python -c from src.verify import compute_content_sha rather than copying by hand.

## Validation
- The guard plan passed plan_review on 2026-11-14 (76/100, 0 P0), awaited user confirmation, and set commit disposition to commit only with no push or rebuild.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_project",
  "name": "dsh_plan_gate",
  "source_extraction_id": "126e610f4e3542618cf613d408628d6e",
  "version": 2,
  "source_extraction_ids": [
    "332e369bf5ca4911a5443bdf9f79858a",
    "59ba77e834ba48e29c1af7eb9003e38a"
  ],
  "memory_type": "entities"
}
-->