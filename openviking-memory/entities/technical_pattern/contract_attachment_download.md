# Contract Attachment Download Fix（记录）
The Kunshan citizen H5 contract attachment download fix addressed an attachment URL regression and a mini-program bridge detection crash in the Lutong web-view download flow.

## Source Data
- api/estate/AppDecision/getShareFilesByApp returned code 200 / msg "操作成功"; configName "相关附件", configAppendixId 1397, busCode "080402", fileType "0,3", fileMaxSize 10000000000, fileMaxAmount 10.
- The attachment was "赛格（含住宅、办公楼、商业）.pdf", attachmentId 59778, numbers "1294", createTime 2025-05-09 13:16:18, createUser "6002198", fileType "pdf".
- fileThumbnailSite was "/statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf"; fileSite was null and no fileUrl field was present.

## Root Causes
- The file URL itself was valid: https://kwt.ksjzaq.com/statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf returned HTTP 200, application/pdf, 5.4 MB anonymously; adding an "/app/" prefix returned HTML and was wrong.
- e009e74, the version where desktop mini-program download worked, passed the original relative url to /pages/action/index?action=downloadFile; 0d3ceba changed it to absoluteUrl, causing a regression because the host action prepends the domain itself.
- Mobile web-view UA contained "miniprogram" but window.wx.miniProgram was undefined or not injected, so a UA-only fallback forced navigateTo and produced "文件下载失败(Cannot read properties of undefined (reading 'navigateTo'))".

## Fix and Status
- The code reverted absoluteUrl and restored passing the original relative url, while retaining detailed errMsg / HTTP status error reporting.
- The bridge fix requires window.wx.miniProgram.navigateTo to exist before mini-program detection, waits up to about 2 seconds for bridge readiness, falls back to browser download when unavailable, and guards downloadFileViaMiniProgram against navigateTo crashes.
- Commit 9a23d79 with tag 202612011743 was pushed after the first revert and built successfully; later src/utils/wxJssdk.js bridge-readiness changes built successfully but were still uncommitted at handoff with HEAD=9a23d79.
- Handoff used chain_id "昆山合同附件下载修复", hop=1, maxHops=10; next hop session-68b925d4 was scheduled as new_once for 2026-12-01 18:13:08; document D:\plan\昆山市民\HANDOFF-CHAIN-昆山合同附件下载修复-hop1-20261201-1812.md.
- 2026-12-02 follow-up: after the restoreWeixinWx bridge fix (49f5a36, tag 202612020841) the bridge worked, but the real-device host still reported '保存失败'; the user supplied api/estate/AppDecision/getShareFilesByApp (fileThumbnailSite = relative /statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf) and confirmed the production PDF https://kwt.ksjzaq.com/statics/2025/05/09/0cece5e6-98c6-41f8-ac46-dc3d91a279af.pdf returns HTTP 200 without auth. Unlike the 2026-12-01 PC case where relative URLs worked, the real-device host misassembled relative paths, so the code was changed back to an absolute statics URL in commit 4866110 / tag 202612021002 (absolutizeDownloadUrlForHost) and vConsole now logs [downloadFile] {in, out, type} with out expected to be the production URL. Deployment and real-device verification were requested; if '保存失败' persists, the host action's wx.downloadFile/saveFile must be investigated on the Lulutong side.

<!-- MEMORY_FIELDS
{
  "category": "technical_pattern",
  "name": "contract_attachment_download",
  "source_extraction_id": "1c718712d9104aa48e17bc8a7214a487",
  "version": 2,
  "memory_type": "entities"
}
-->