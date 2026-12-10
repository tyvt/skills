# 摘要
# C-End Frontend Build Pitfalls
Verified uni-app, design-file, and modal-scroll rules for story1546 C-end leasing front-end development.

## Uni-App Build
- uni-app@8002 depends internally on uni-push@8002, which was never officially published (vue3 tag=8001), causing ETARGET; in package.json use `overrides: {"@dcloudio/uni-push":"3.0.0-5030920261208001"}` as the single redirection, and do not downgrade the whole major version to 8001.
- Do not `import 'uni-ui/uni.scss'` in main.js: the package root has no such file and Rollup parsing fails; uni-app compiles src/uni.scss automatically and uni-ui component styles are bundled.
- The npm version of @dcloudio/uni-ui has no automatic easycom; add `"^uni-(.*)": "@dcloudio/uni-ui/lib/uni-$1/uni-$1.vue"` to pages.json so `<uni-*>` components work; component sources are in node_modules/@dcloudio/uni-ui/lib/uni-<name>/uni-<name>.vue.

## Design File Handling
- Design code.html files are UTF-8; Chinese garbling in bash output is display-only. Read them with Python encoding='utf-8', remove script/style blocks, and extract text with regex; the _7 file is about 402KB, so do not read its entire body.
- certificate.vue contains a large inline base64 image; broad grep output reached 404596 bytes with 360118 omitted, so use bounded text/hex ranges to inspect partial lines.

## Modal Scroll Rule
- For H5 uni-app modals, blocking background scrolling requires both `@touchmove.stop.prevent` and `@wheel.stop.prevent`; touchmove alone fails with desktop wheel/trackpad scrolling.
- On 2026-12-10, with a modal open, wheel scrolling moved background scrollY from 100 to 353.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "category": "tech_patterns",
  "name": "c_end_frontend",
  "source_extraction_id": "d6feb231dbbe45b683c32518436f79a5",
  "version": 1,
  "memory_type": "entities"
}
-->