# Lease Contract Step Forms（记录）
Repository search output identified form fields and readonly property values in the lease-contract step pages.

## Step Leaser Fields
- In src\pages\leaseContract\stepLeaser.vue, date inputs bind to form.signDate and form.startDate.
- The rent input is a text input with inputmode="numeric", placeholder "请输入月租金", and binding form.rent.
- The area input is a text input with inputmode="decimal", placeholder "请输入出租面积", and binding form.area.
- The remark input binds to form.remark and uses the placeholder "请输入备注（最多200字）".

## Step House Info Fields
- In src\pages\leaseContract\stepHouseInfo.vue, inputs bind to form.coOwners[0].name and form.coOwners[0].idNo.
- The co-owner name placeholder is "请输入共有人姓名"; the ID placeholder is "请输入18位身份证号".
- The co-owner fields use text inputs with right-aligned styling and v-model bindings.
- The co-owner inputs include inline styles `user-select: text; -webkit-user-select: text; caret-color: #3F51B5;` and were treated on 2026-12-10 as the working H5 input pattern whose placeholders render correctly.

## Readonly Property Values
- Readonly inputs show "姑苏区", "不动产权证", and "苏(2022)苏州市不动产权第7025596号".
- Readonly inputs also show address "苏州市姑苏区干将东路128号3幢502室", area "88.88", and owner "张建明".
- The shown search output was truncated on the owner line, so the owner value is the only recoverable detail from that line.

## Property Verify Fields
- In `src\pages\leaseContract\propertyVerify.vue`, `form` initializes `region` to `姑苏区`, `certType` to `不动产权证`, and leaves `certNo`, `ownerName`, and `ownerIdNo` empty; `showSave` starts as `false`.
- Region options are `姑苏区`, `工业园区`, `高新区`, and `吴中区`; certificate type options are `不动产权证` and `房产证`.
- `canNext` requires `certNo`, `ownerName`, and `ownerIdNo`; an incomplete form shows the toast `请填写完整产权信息`.
- `next()` calls `propertyRightVerification(form)`; on success it sets the draft contract ID from `data.leaseContractId` when present, patches `houseInfo` with the form, navigates to `/pages/leaseContract/stepHouseInfo`, and silently catches errors.
- Search output from `C:\Users\Administrator\Downloads\C端租赁\C端租赁\_2\code.html` shows the `房产证号` label, placeholders `请输入房产证号`, `请输入产权人姓名`, and `请输入18位身份证号`, plus an `不动产权证` option.

<!-- MEMORY_FIELDS
{
  "category": "frontend_component",
  "name": "lease_step_forms",
  "source_extraction_id": "36c292f0e9bf4cd9a3b62cf83d74e591",
  "peer_id": "D--repository----------H5",
  "version": 3,
  "memory_type": "entities"
}
-->