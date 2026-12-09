# Summary
On 2026-12-09, a preflight attempt for the worktree-snapshot skill from working directory D:\repository\物业手持B端 returned INVALID_ARGUMENT because manifest glob values were strings instead of sequences: `**/references/*.md` and `*.png`. effectState was none, retry was required after input change, and the response instructed correcting the request or inspecting the manifest.
# 2026-12-09 (Wednesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom=D:\repository\物业手持B端; cwdSource=workingDirectory.]
error: INVALID_ARGUMENT
[Notice: effectState=none; retry=after-input-change; phase=preflight.]
Next: Correct the request or inspect the manifest.
glob: invalid type: string "**/references/*.md", expected a sequence
**user [peer=gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited]**: [cwd: resolvedFrom=D:\repository\物业手持B端; cwdSource=workingDirectory.]
error: INVALID_ARGUMENT
[Notice: effectState=none; retry=after-input-change; phase=preflight.]
Next: Correct the request or inspect the manifest.
glob: invalid type: string "*.png", expected a sequence

<!-- MEMORY_FIELDS
{
  "event_name": "manifest_glob_validation_failed",
  "goal": "Record preflight failure",
  "summary": "On 2026-12-09, a preflight attempt for the worktree-snapshot skill from working directory D:\\repository\\物业手持B端 returned INVALID_ARGUMENT because manifest glob values were strings instead of sequences: `**/references/*.md` and `*.png`. effectState was none, retry was required after input change, and the response instructed correcting the request or inspecting the manifest.",
  "ranges": "6-9",
  "source_extraction_id": "518a2355e642449980b05de28f9f78c2",
  "version": 1,
  "memory_type": "events"
}
-->