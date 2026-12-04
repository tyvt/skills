# ZenTao Bug 7172
ZenTao bug 7172, "repair report uploads one image but shows two", had its fix landed and built by 2026-12-02; hop2 advanced real-device validation from the login captcha blocker to single-image success, then reached the 1.00M handoff threshold and scheduled hop3 without changing code.

## Bug and fix baseline
- Bug title: "报事报修上传1张回显2张" (repair report uploads one image but displays two); chain_id `zentao7172-photo-dup`, hop=2.
- Acceptance criteria: agent-browser real-device image verification, screenshot into the session, user confirmation, commit push plus ZenTao writeback with the verification image embedded in the comment, and artifact cleanup.
- Completed before this session and not to be rerun: root cause found in commit `81eb4490`, where the watermark change changed `url: mediaUrl` to base64 `thumbUrl` and commas split it into two; fix landed in `ZsUploader.vue:197-228`; build passed; artifacts were synced to nginx.
- Conflict noted: handoff documents/reminders said a limit of 10 or terminate at hop≥10, while AGENTS.md P0 dated 2026-11-23 said handoff chains have no maximum hop and work must not stop while unfinished; per document priority the 10-hop handoff convention was still used, but hop=2 was far from the limit.

## Verification work
- Login path: account/password login was used instead of SMS; vision reads first identified captcha 14, then a fresh captcha "6-1=?" was read as 5 and confirmed; after one failed attempt and page reload, clicking login again succeeded and reached the "我的" page.
- Repair form entry: the "报事报修" menu item and 慧物业/马上办 tiles were not directly navigable by accessible clicks, so source inspection found the subpackage root `pages_owner`, `category-repair.vue` flow, and `submit.vue` onLoad reading `repair_category`; using the real category flow loaded "测试报修1202" and opened the repair submit form.
- Upload configuration: `camera-watermark=true` meant `source-type=['camera']`; on H5, clicking the add box dynamically created a hidden `input[type=file][accept=image/*][capture=camera]`; `agent-browser upload` and the tiny captcha JPEG caused `getImageInfo:fail`, a valid 800x600 JPEG still failed with `capture="camera"`, and patching `window.uni.getImageInfo` was ineffective because uni-file-picker used a module-internal `getImageInfo`.
- Working method: injecting a synthetic File into the hidden input's change event in-page worked with a proper blob and the real picker handler; it avoided `getImageInfo:fail`, produced the watermark preview, and became the reliable upload path.
- Single-image verification passed: counter showed `1/9` instead of the buggy `2/9`, exactly one watermarked thumbnail was visible, and the upload API returned 200; an initial `thumbs=2` value was a DOM artifact from a hidden element.
- Delete and re-upload checks passed: deleting the thumbnail changed the counter to `0/9`, and re-uploading one image returned it to `1/9`; evidence `verify-single-20261202-1756.png` was stored and self-checked.

## Open items and handoff
- Multi-image verification remained unresolved: injecting two images displayed `1/9` while `2/9` was expected, so this needed a decision or further test.
- User confirmation, commit push, and ZenTao writeback were not performed because the full verification gate was not complete.
- The hard handoff threshold of 1.00M was reached during multi-image verification; the 9-section handoff document was written as `HANDOFF-CHAIN-zentao7172-photo-dup-hop2-20261202-1756.md` with chain_id, hop=2, and maxHops=10 metadata.
- Hop3 was scheduled as `schedule-7cdb98da-e7b0-42dc-a314-1da362d78fb2` for 2026-12-02 17:57:12 (+15s), new_once, new session `session-2d90b552...`.
- No code was changed in hop2 and no build was rerun; the build baseline from hop1 was reused, and the session stopped per handoff instructions.

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7172",
  "source_extraction_id": "11c604a304ce4d94b7319730c05fd8bf",
  "version": 1,
  "memory_type": "entities"
}
-->