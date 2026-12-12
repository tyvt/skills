---
decision_id: -/zhi2-web-admin-be71c1f0-bug_fix
source_repo: 门户/zhi2-web-admin
commit_sha: be71c1f0056da48cdbbb101e9d0256c5385cf0d2
created: 2026-10-27
dedup_key: bug_fix:d91c8b9abe634a37
memory_type: bug_fix
---

# fix(unified-login): restore portal hero animations when reduce-motion is reported



Remove prefers-reduced-motion overrides that disabled drop-in, guide ring, banner intro, and menu hover motion on UnifiedLogin. Some Windows/Chrome setups still match reduce despite system animations being enabled. Revert incidental guide card layout tweaks from debugging.

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->