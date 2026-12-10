- Categorize translation candidates before choosing a strategy: separate title-only, foreign-body, title-and-body, and error-only cases, since most candidates may need only a short title line translated.
- Use deterministic mappings for repeated foreign titles, such as literal "# Summary" to "# 摘要", and handle them with a script instead of LLM translation.
- Preserve mojibake Chinese bodies as-is; they are encoding display artifacts, not English text needing translation.
- Strip MEMORY_FIELDS metadata blocks from translated memory bodies.
- Dry-run deterministic bulk transformations first and confirm clean output with zero remaining metadata blocks before applying.
- Run large deterministic write batches in the background because thousands of writes take minutes.

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "memory_translation",
  "source_extraction_id": "100ab76a47d941e1ad8377ccebc25eab",
  "version": 1,
  "memory_type": "preferences"
}
-->