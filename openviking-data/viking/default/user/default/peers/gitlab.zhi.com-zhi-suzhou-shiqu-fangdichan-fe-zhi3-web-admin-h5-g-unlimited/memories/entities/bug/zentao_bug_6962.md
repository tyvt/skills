# Zentao Bug 6962
Zentao Bug 6962 covered approval-dialog width and captcha verification issues in the zhi3 admin frontend.

## Pre-closure Findings
- Port 9002 ran the old remote build, so the dialog was 500px and text was truncated; local dist had 640px.
- Port 8103 used local new dist plus backend 9002, but its account failed; local login also used 8098 with user/institution login tabs and captcha `.login-code`.
- During that check, port 8098 backend returned 502 and the 8103 Kunshan account failed, blocking the new-build login gate.
- hop1 CSS using `.approval-dialog.el-dialog` compiled under scoped CSS as one element with both classes; the real DOM had outer `.approval-dialog` and inner `.el-dialog`, with `sameCount=0`, 0 hits, and still 500px.
- The wrapper data-v was `4e03e3df` while dist CSS hardcoded `719e6092`, also mismatched.

## Fix And Closure
- The correct CSS fix was `.approval-dialog :deep(.el-dialog)`, compiled as a descendant selector hitting the inner `.el-dialog`; on the real device it hit 1 and the second item was complete at 640px.
- The source selector was changed and eslint PASSED.
- The 8103 captcha was a 160x60 JPEG mis-saved as gif; clicking the captcha changed the image and mismatched refs/code; a named archive `.gif` was actually JFIF.
- The `captcha-recognizer` default model failed and needed a cursor model; final submission set the value once in eval.
- Bug 6962 closure status supersedes the earlier unfinished state: it was fully closed on 2026-11-25 with resolved/fixed write-back, attached image, git pushes, and cleanup.


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "bug",
  "name": "zentao_bug_6962",
  "source_extraction_id": "731bf389ddac4df88fb4e5d6f9351370",
  "version": 1,
  "memory_type": "entities"
}
-->