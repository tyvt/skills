（技术记忆摘要。）

- For pilot translation batches, preserve the original frontmatter and `MEMORY_FIELDS` blocks, including mojibake bytes, and replace only the natural-language body text.
- Translate all English prose, the Chinese label `摘要`, and ChatLog label text into Chinese while preserving verbatim: backtick tokens, file paths, URIs, `peer=` identifiers, log lines (`[INFO]`, `===`, `[status:`), timestamps, ANSI escapes, version numbers, commit hashes, commands, branch names, package names, markdown markers, and other English technical items.
- Replacement translation changes only natural language outside tokens; backtick tokens, paths, log lines, ANSI sequences, versions, hashes, commands, branch names, package names, and markdown markers are preserved verbatim with `rep()` assertions guarding fragment mismatch.
- For bulk memory-document translation, export only natural-language bodies and strip frontmatter and `MEMORY_FIELDS` so those parts stay byte-identical, including any mojibake.
- Keep code identifiers, product names, paths, and dates verbatim and translate only natural language; preserve English technical items.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "translation_workflow",
  "source_extraction_id": "b081d105c8944eedbee6da616652b789",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "preferences"
}
-->