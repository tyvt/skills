- Before any coding or style change, call todo_write first to list the plan of files and steps (multi-step changes marked in_progress/pending); edits are rejected until such a plan exists.
- The plan-before-edit gate applies project-wide, in any project and under any cwd, before the first landed change.
- Gates also require a build baseline before edits: run the frontend build and confirm it passes (EXIT=0) before landing changes.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "user": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "topic": "coding_workflow",
  "source_extraction_id": "515d7414b7cb42cf94b12f42492c368e",
  "version": 1,
  "memory_type": "preferences"
}
-->