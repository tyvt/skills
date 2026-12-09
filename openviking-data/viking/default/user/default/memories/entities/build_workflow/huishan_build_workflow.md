# Huishan Build and Lint Workflow
The build and lint workflow records stable validation constraints for Huishan Phase II G zhi2-web-admin.

## Build
- Confirm the build baseline before every change.
- `npm run build` exceeded the orchestrator 180-second limit and needed background execution with logged polling.
- The 2026-11-24 baseline and post-change verify-build both exited 0.

## Lint And Diff
- Root-level repository grep was blocked, so grep was scoped to the submodule.
- ESLint ran from the `zhi2-web-admin` cwd using the parent repo's local ESLint because parent cwd produced 16 alias false positives.
- Commit lint-staged still reported existing `@/` alias-resolution errors; Huishan/Suzhufang baseline differences used `git merge-file`, and whole-file conflicts were often CRLF/LF differences resolved by normalizing line endings.

<!-- MEMORY_FIELDS
{
  "category": "build_workflow",
  "name": "huishan_build_workflow",
  "source_extraction_id": "748827b492384189b6c34f2f0a091299",
  "version": 1,
  "memory_type": "entities"
}
-->