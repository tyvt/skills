# Context-Mode
Context-mode is a context-management toolkit with 11 tools for executing code, indexing/searching content, and diagnosing installation; invoke a tool by passing tool=<name> and arguments=<object>.

## Execution Tools
- ctx_execute runs code in a sandboxed subprocess (Bun detected, JS/TS 3-5x faster) in javascript, shell, typescript, or python; omitting tool parameters lists the catalog.
- ctx_execute_file reads a file into a sandboxed FILE_CONTENT variable and runs code over it, returning only what is console-logged.
- ctx_batch_execute runs multiple commands in one call with outputs auto-indexed; passing queries returns matching sections.

## Indexing And Search Tools
- ctx_index stores content in a searchable knowledge base using BM25 over FTS5, splitting markdown by headings, keeping code blocks intact, and persisting raw chunks.
- ctx_search queries indexed content with multi-strategy ranking and two parallel matchers including Porter stemming; it is a follow-up tool requiring content indexed first.
- ctx_fetch_and_index fetches a URL, converts HTML to markdown (JSON chunked by key paths, plain text indexed directly), persists it in the knowledge base, and searches.

## Diagnostics And Admin Tools
- ctx_stats returns context consumption statistics including total bytes, per-tool breakdown, call counts, and estimated token usage.
- ctx_doctor diagnoses installation with server-side checks and plain-text [OK]/[FAIL]/[WARN] prefixes.
- ctx_upgrade upgrades to the latest version by returning a shell command that must be executed with a shell tool.
- ctx_purge permanently deletes indexed content; it is destructive and requires confirm:true with exactly one scope.
- ctx_insight opens the context-mode Insight dashboard at https://context-mode.com/insight in the default browser.

## Usage Notes
- To make ctx_search usable, gather and index content first with ctx_batch_execute(commands, queries), ctx_fetch_and_index(url), or ctx_index(content, source).
- On 2026-12-08 the knowledge base was empty and context-mode v1.0.169 was reported outdated with v2.2.9 available, upgrade command /ctx-upgrade.

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "context_mode",
  "source_extraction_id": "aefe91f12cd54674b79c76a1da943211",
  "version": 1,
  "memory_type": "entities"
}
-->