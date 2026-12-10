# Property Verify Placeholder（记录）


# Property Verify Placeholder
The propertyVerify.vue property-information form in the Suzhou urban housing lease H5 repository uses uni-app pickers and inputs with certificate, owner, and ID fields.

## Form Fields
- Full path `D:\repository\苏州市区租赁一件事H5\src\pages\leaseContract\propertyVerify.vue` contains a `产权信息` card with pickers for `行政区域` and `产权证类型` and inputs bound to `form.certNo` and `form.ownerName`.
- The observed placeholder strings were `请输入产权证书编号`, `请输入产权人姓名`, and `请输入18位身份证号`.
- Screenshot evidence was stored at `C:\Users\Administrator\AppData\Local\Temp\propverify-placeholder-20261210-175500.png` as a 1256x928 PNG of 41429 bytes.

## Computed DOM State
- 于 2026-12-10, the three placeholder elements had width 210, height 20, opacity 1, font size 14px, color rgb(91, 96, 110), fill rgb(91, 96, 110), parentTag DIV, transform none, phZ auto, input color rgb(24, 27, 35), and empty input values.
- Their positions were x=584 y=392.5 for certificate number, x=584 y=446.5 for owner name, and x=584 y=500.5 for ID number.
- A CSS search found `.uni-input-placeholder` matches in both `node_modules/@dcloudio/uni-h5/style/vapor/input.css` and `node_modules/@dcloudio/uni-h5/style/input.css`.

## Relevant Styles
- `input.css` defines `.uni-input-placeholder { color: #757575; }`; its dark-mode `uni-input` and `div:where([uni-input])` use `#ffffff` text on `#3b3b3b`.
- `vapor/input.css` defines `.uni-input-placeholder` as `position: absolute`, `top: auto !important`, `left: 0`, `color: gray`, `overflow: hidden`, `pointer-events: none`, and `line-height: inherit`.
- The Vapor stylesheet also sets `.uni-input-placeholder` to `#808080`, uses dark-mode `#5f5f5f`, and includes `text-overflow: clip`, `white-space: pre`, and `word-break: keep-all`.


<!-- MEMORY_FIELDS
{
  "category": "codebase",
  "name": "property_verify_placeholder",
  "source_extraction_id": "85b665b00f604d05824922ecd7cf5b50",
  "version": 1,
  "memory_type": "entities"
}
-->