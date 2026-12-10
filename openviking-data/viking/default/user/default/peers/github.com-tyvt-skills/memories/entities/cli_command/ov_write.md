# 摘要
# ov write
`ov write` is an OpenViking v0.5.5 command that writes text content to a Viking URI.

## Usage
- Syntax is `ov write <uri>` with options such as `--content`, `--from-file`, `--append`, `--wait`, and `--mode <replace|append|create>`.
- Phase0 selected `ov write <uri> --from-file <path> --wait --mode create` for writing memory files.
- `--content` writes inline text, while `--from-file` reads content from a local file.

## Options
- `--processing-mode` accepts `semantic_and_vectors` or `vectors_only`.
- `--edit-source` accepts `manual`, `agent`, or `compile`.
- Retrieval tags use comma-separated `k=v` values with `--tag-mode replace|append|clear`.
- `--acl` accepts ACL JSON such as `{"acl_mode":"restricted","entries":[]}`.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "cli_command",
  "name": "ov_write",
  "source_extraction_id": "aa63d8bb47d640a081028e101065480c",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->