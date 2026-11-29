- When the console garbles Chinese because of code-page issues, write readable UTF-8 text to a cache file and read it with a UTF-8 file tool instead of relying on console rendering.
- When shell redirection breaks Chinese output, write files explicitly as UTF-8 with Python instead of relying on redirection.
- When a redirected output file contains non-UTF-8 bytes, first read it with `errors='ignore'` to salvage readable content, then regenerate a clean UTF-8 dump.
- When captured subprocess output has encoding problems, fix the subprocess decoding parameters and rerun that batch.
- When output is truncated and omitted middle intervals, reread the specific intervals before finalizing verdicts.
- For many candidates, first generate a compact readable dump and compact index, fill truncated entries, and then verify key evidence by project, file, and distinctive symbol.
- When a memory display truncates long lines or candidate content, split candidates into separate files with real line breaks and read missing candidates and intervals in bounded chunks.
- In this environment the `read` tool may be unavailable; switch to `ops_inspect_local_file` for local files.
- When a read guard flags an unbounded read, use explicit offset and limit pagination; the guard then treats the file as fully read.
- grep/glob tool `glob` arguments must be arrays of patterns, not bare strings; if a call is rejected, fix the argument shape first.
- When terminal or memory display garbles or truncates output but `select.json` is available, treat the `content` field in `select.json` as the authoritative complete memory text instead of displayed snippets.

<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_verification_tooling",
  "source_extraction_id": "9bf48861b41849d98e81eecfe00b81a7",
  "peer_id": "github.com-tyvt-skills",
  "version": 13,
  "memory_type": "preferences"
}
-->