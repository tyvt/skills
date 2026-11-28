- When candidate URIs are garbled in select.json, infer the intended URIs but verify the verbatim URIs and SHAs against actual OpenViking records before applying, to avoid apply skips.
- URI space-to-underscore normalization can make readback verification fail and produce an apply 'skipped' result; treat this as a non-concurrent change, keep the original judgment, and report the skip with its exact reason.
- After an apply skip caused by URI space-to-underscore path normalization, verify the skipped item's side effect: check whether the write landed at the normalized path and whether the original file was actually changed, before reporting that no memory content was modified.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "apply_skip_handling",
  "source_extraction_id": "5d5beebf78c24e34bcdd7b93a68d7afe",
  "version": 1,
  "memory_type": "preferences"
}
-->