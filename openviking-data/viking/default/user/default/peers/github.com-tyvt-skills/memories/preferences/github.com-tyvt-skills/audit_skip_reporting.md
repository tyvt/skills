- Star valid but skipped entries caused by URI slug normalization from spaces to underscores, note that original frontmatter was not updated, and explain any count increase as a normalized duplicate file.
- For preference memories whose URIs contain spaces, expect writeback normalization to underscores; skip candidates when required and report them as `valid(skip)` or `invalid(skip)` with the reason.
- Treat a URI-normalization readback miss as skipped as instructed rather than a failure when the audit rule requires skipping that writeback.
- If readback at the underscore-normalized URI confirms the frontmatter landed, count the item as effectively applied and state that there is no omission.
- Verify a skipped memory's state with the MCP read tool when the CLI does not support a content-read option.
- Under a no-delete audit rule, do not delete the normalized duplicate or perform a second writeback automatically; flag the original URI as unaudited and leave it for human attention.
- Before counting an underscore-URI frontmatter hit as effectively applied with no omission, confirm which URI form `select.json` actually audited; the frontmarked underscore node can be a duplicate while the audited space-URI memory itself remains unmarked.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_skip_reporting",
  "source_extraction_id": "ceed5ef500544edf8e72cd9631fce70f",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "preferences"
}
-->