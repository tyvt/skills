# Bug 6972 Fix Verification
This record captures the code fix and real-browser verification for Zentao bug 6972.

## Fix
- The fix added required validation in `detail.vue:414-420`.
- After the change, the field showed a red required star, empty saves displayed "收款账户开户银行不能为空", and saving was blocked.
- eslint passed, and both baseline and post-change `npm run build` exited 0; the handoff document recorded this and the build was not rerun.

## Verification
- Chrome download failed and `agent-browser doctor` reported a missing Chrome binary, so local Edge was used through agent-browser.
- Real-browser verification confirmed the red star, empty-save interception message, and successful build.
- Screenshot `C:/Users/Administrator/AppData/Local/Temp/zentao-6972/bug6972-20261125-121851.png` was uploaded to Zentao as fileID 24341.


<!-- MEMORY_FIELDS
{
  "category": "event_record",
  "name": "bug6972_fix_verification",
  "source_extraction_id": "9fc4bc9c4099418fb3cbee9369aedd7b",
  "version": 1,
  "memory_type": "entities"
}
-->