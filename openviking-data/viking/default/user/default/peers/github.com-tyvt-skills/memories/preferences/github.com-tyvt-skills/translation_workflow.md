# 摘要
- Set PYTHONIOENCODING=utf-8 and confirm JSON bytes are true Chinese when a GBK console makes Chinese output look like mojibake; verify actual content before trusting translated text.
- For bulk memory-document translation, export only natural-language bodies and strip frontmatter and MEMORY_FIELDS so those parts stay byte-identical, including any mojibake.
- Use the orchestrator code_editor with op:"tool" for pure-text translation, returning idx-to-translation JSON; keep short natural-language batches at 20 or fewer and avoid code-intensive bodies or disputed mojibake-frontmatter items.
- Keep code identifiers, product names, paths, and dates verbatim and translate only natural language.
- Verify writebacks through both API-based reads and direct disk reads; treat the mechanism as end-to-end working only when both land Chinese content.
- When a handoff document conflicts with actual disk evidence, follow the actual evidence; preserving frontmatter verbatim keeps both cases safe.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "user": "github.com-tyvt-skills",
  "topic": "translation_workflow",
  "source_extraction_id": "507df04cdb324b569f9a69fac6662af7",
  "version": 1,
  "memory_type": "preferences"
}
-->