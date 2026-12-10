# Zhi2 Mobile Shimin H5 Zhishu Watermark Technical Pattern（记录）
This pattern covers root causes, fixes, and verification for the zhi2-mobile-shimin-h5-zhishu-c-unlimited watermark work in Zentao 2920 on 2026-11-26.

## Audit And Scope
- Audit status was valid; last checked 2026-11-28T14:19:47+08:00; verdict note: watermark `previewDataUrl` and `patchPickerThumbDom` hit in 苏住房C `ZsUploader.vue` and `watermark.js`, and although an independent zhishu directory did not exist, code artifacts and the fix chain matched.
- The pattern concerns C-end H5 watermark synthesis, the upload thumbnail display path, and the later 2026-12-02 comma-separated-value regression.

## Root Causes And Fixes
- H5 `canvasToTempFilePath` returning a blob URL was the root cause of watermark synthesis failure; the fix direction was to handle that blob URL, with hop2 in progress on 2026-11-26.
- `uni.createCanvasContext` export failed easily and was silently degraded, so watermark synthesis switched to native Canvas.
- hop2 temporarily opened album image selection for real-device testing; album selection could make `crossOrigin` break `loadHtmlImage`, so loading switched to `File` plus `objectURL`.

## Thumbnail Fixes And Verification
- The upload API worked but the thumbnail still used a placeholder; narrow reading of `ZsUploader.vue` around lines 165-190 led to adding `previewDataUrl` (`canvas.toDataURL`) in the success callback as thumbnail and display source, preventing the server URL from overwriting the local watermark preview; it was rebuilt and re-verified.
- On 2026-11-26 02:57-03:00 the thumbnail did not go through `pickerRef` update, so the fix directly changed the DOM `img.src` to `previewDataUrl` after H5 watermark synthesis.
- On 2026-11-26 02:56-03:03 the thumbnail blob was only 866 B; upload cell count and `savedUuid` matching were checked; `patchPickerThumbDom` existed in source but not dist, so it was repackaged and re-verified.
- Real-device verification checked the browser session, fetched and recognized the captcha image, entered the submit page, injected a test image, and captured a full-page screenshot showing the watermark; the suggested order was to open 8185, inject login state, use one eval to confirm the new bundle, upload the test image, then take the screenshot.
- On 2026-11-26 02:36-02:53 the browser was stuck on old `index-cd253602.js` while the new bundle was `index-a339ff3b.js`, requiring a hard refresh of index; blank-thumbnail troubleshooting used console upload/watermark errors, a narrow grep for `previewDataUrl`, and a narrow read of the `fileUpload` success callback instead of large disk reads, and on 02:53-02:56 injecting on the new bundle still produced a blank thumbnail while one eval confirmed the current bundle and thumbnail `src` prefix.

## Comma Regression 7172
- On 2026-12-02 苏住房C citizen-end H5 repair photo upload showed 1 photo becoming 2: commit `81eb4490` changed the success-branch `url` from `mediaUrl` to base64 `previewDataUrl` containing a comma, the `str` channel joined values with commas, and `uploadedCount` plus `watchEffect` split on commas and counted one item as two.
- The fix changed `ZsUploader.vue:197-228` success-branch `url` back to `mediaUrl`, added an empty-value guard, and kept the watermark preview only in the DOM through `patchPickerThumbDom`; the build passed, the artifact was synced to nginx-served `zhi2-mobile-shimin/dist`, and the compiled artifact was verified to contain the fix.
- Status: real-device verification was blocked by login captcha recognition, no screenshot was produced, the user did not confirm, there was no commit/push or Zentao writeback, and the work was handed off with chain_id=zentao7172-photo-dup, hop1/10; the next hop was schedule-aa0c8206 at 2026-12-02 17:33:57.

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "zhishu_h5_watermark",
  "source_extraction_id": "e5ab8d1b29dd44369ced7084111a6476",
  "version": 12,
  "memory_type": "entities"
}
-->