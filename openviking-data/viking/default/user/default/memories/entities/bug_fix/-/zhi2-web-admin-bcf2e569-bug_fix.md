---
decision_id: -/zhi2-web-admin-bcf2e569-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: bcf2e569e0c383b8913cf919d6cb1f4a0e37850b
created: 2026-10-13
dedup_key: bug_fix:1972fd0660ada4b3
memory_type: bug_fix
---

# fix(public-portal): repoint design references to hybrid dir and use async python spawn



- Design source dir defaulted to Downloads (now deleted); switch to
  test-results/portal-hybrid-designs (new blue-header designs), with
  PORTAL_DESIGN_DIR override and backup kept at ../portal-designs-backup.
- Node spawnSync is blocked with EBUSY by the current environment while
  async spawn works; convert the two python helper calls (reference
  generation, DPR2 downsample) to async spawn and await them in specs.

Full public-portal suite: 24 passed (14 visual + 10 interactions).

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->