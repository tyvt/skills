# Captcha Image Handling（记录）
Captcha images for local login solving are saved with a misleading .gif extension but contain JPEG data, so they must be opened as .jpg.

## Solver
- Local solver script: `C:/Users/Administrator/.dsh/skills/captcha-recognizer/scripts/solve-captcha.mjs`.
- Used on 2026-12-08 during captcha solving in the D:\repository\园区V2H5 workspace.

## Image Format Quirk
- The captcha was saved as `.../Temp/g-captcha.gif`, but its bytes start with JPEG magic `ffd8ffe0`, not GIF.
- Reading the .gif directly fails with an extension/format mismatch error; copy it to `g-captcha.jpg` before viewing.
- The observed captcha was image/jpeg, 160x60 px, about 3030 bytes, and held a math expression with visual interference.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "tool",
  "name": "captcha_image_handling",
  "source_extraction_id": "5f02b908959748cc999649fd4409fe54",
  "version": 1,
  "memory_type": "entities"
}
-->