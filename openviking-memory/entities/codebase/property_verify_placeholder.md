# Property Verify Placeholder（记录）
The propertyVerify.vue property-information form in the Suzhou urban housing lease H5 repository uses uni-app pickers and inputs with certificate, owner, and ID fields.

## Form Fields
- Full path `D:\repository\苏州市区租赁一件事H5\src\pages\leaseContract\propertyVerify.vue` contains a `产权信息` card with pickers for `行政区域` and `产权证类型` and inputs bound to `form.certNo`, `form.ownerName`, and `form.ownerIdNo`.
- Observed placeholder strings were `请输入产权证书编号`, `请输入产权人姓名`, and `请输入18位身份证号`.
- Screenshot evidence was stored at `C:\Users\Administrator\AppData\Local\Temp\propverify-placeholder-20261210-175500.png` as a 1256x928 PNG of 41429 bytes.
- 于 2026-12-11, `placeholderStyle` is `color:#5B606E` at line 14 and is bound with `:placeholder-style` to the three inputs at lines 88, 92, and 96.
- 于 2026-12-11, the certNo and ownerName inputs use `font-body text-body-md`, while the ownerIdNo input uses `font-mono text-mono-md`; all three use `field-row-input` and a right-aligned transparent borderless layout.

## Computed DOM State
- 于 2026-12-10, the three placeholder elements had width 210, height 20, opacity 1, font size 14px, color rgb(91, 96, 110), fill rgb(91, 96, 110), parentTag DIV, transform none, phZ auto, input color rgb(24, 27, 35), and empty input values.
- Their positions were x=584 y=392.5 for certificate number, x=584 y=446.5 for owner name, and x=584 y=500.5 for ID number.
- A CSS search found `.uni-input-placeholder` matches in both `node_modules/@dcloudio/uni-h5/style/vapor/input.css` and `node_modules/@dcloudio/uni-h5/style/input.css`.

## Uni App Styles
- `input.css` defines `.uni-input-placeholder { color: #757575; }`; its dark-mode `uni-input` and `div:where([uni-input])` use `#ffffff` text on `#3b3b3b`.
- `vapor/input.css` defines `.uni-input-placeholder` as `position: absolute`, `top: auto !important`, `left: 0`, `color: gray`, `overflow: hidden`, `pointer-events: none`, and `line-height: inherit`; it also sets `#808080`, dark-mode `#5f5f5f`, `text-overflow: clip`, `white-space: pre`, and `word-break: keep-all`.
- H5 验证 showed uni-app renders placeholders in `.uni-input-placeholder` nodes, so styling `::placeholder` alone is insufficient.

## Project Styles
- 于 2026-12-11, `src/App.vue` globally forces `input::placeholder`, `.uni-input-input::placeholder`, `uni-input input::placeholder`, `.uni-input-placeholder`, and `uni-input .uni-input-placeholder` to `color: #5b606e !important` and `opacity: 1 !important`, and makes `.uni-input-input`/`uni-input .uni-input-input` backgrounds transparent.
- 于 2026-12-11, `propertyVerify.vue` scoped CSS lines 141-153 set `:deep(input.field-row-input)::placeholder` and `:deep(.uni-input-input)::placeholder` to `color: #5b606e; opacity: 1`, `:deep(.uni-input-placeholder)` to `color: #5b606e !important; opacity: 1 !important`, and `:deep(.uni-input-input)` to `background: transparent !important; background-color: transparent !important`.
- 于 2026-12-11, `tailwind.config.js` defines `light-outline` as `#5B606E` and `field-label` as `#999999`; body/label font families are `system-ui`, `-apple-system`, `BlinkMacSystemFont`, `"Segoe UI"`, `sans-serif`, and mono includes `ui-monospace`, `SFMono-Regular`, `Menlo`, `Consolas`.


<!-- MEMORY_FIELDS
{
  "category": "codebase",
  "name": "property_verify_placeholder",
  "source_extraction_id": "68d2a3e096c94efd8c812244dbd56a76",
  "version": 2,
  "memory_type": "entities"
}
-->