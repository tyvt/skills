- OpenViking read accepts only `viking://` URIs; for local cache files such as `select.json`, use a local file viewer instead.
- When a validation script seems stuck because output is buffered and the repository tree is traversed twice, rewrite it to flush output and perform targeted scanning instead of full-tree traversal.
- When a local reader or terminal truncates a long index, use Python to extract a compact uri/sha/title index, write the full URI list to a temporary cache file, and page through the body by narrow index ranges.
- `ov grep <pattern> -u <uri>`: the pattern is positional and must come first, and the target URI must be supplied with -u/--uri; `--pattern` is invalid.
- `ov tree <uri> -l <levels> -n <count> -L <depth>`: the URI is positional and -u is not supported; for example, `ov tree <uri> -l 128 -n 20 -L 2`.
- `ov overview <directory-uri>` reads the directory L1 overview and supports `-o json` for machine-readable output.
- After a file has already been read in full, avoid rereading it; use grep to locate the specific lines needed.


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "审计_工具_用法",
  "source_extraction_id": "c2199faad5d74e5f812f40fbd8298135",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "774ab5aaba494db7a823e494e0784113",
    "8852451b6dd44992ac1bc011f2991af8"
  ],
  "version": 6,
  "记忆_type": "preferences",
  "memory_type": "preferences"
}
-->