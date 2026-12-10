# PropertyVerify Placeholder And Label 任务
Task to make certificate labels and placeholders follow the selected certificate type and add placeholders to every input field on propertyVerify.vue in `D:/repository/苏州市区租赁一件事H5`.

## Requirements
- On 2026-12-10 the user confirmed that all input fields must have placeholders, following the reference example code.
- The plan targets `src/pages/leaseContract/propertyVerify.vue`: link the certificate-number label and placeholder to the certificate type (不动产权证 vs 房产证) and add placeholders across the form.
- `propertyVerify.vue:9` defines `const certTypes = ['不动产权证', '房产证']`; the certificate-number label (now the computed `certNoLabel`) is at line 85 and a warning about 产权人本人 / 授权委托书 is at lines 56-57.

## Implementation Progress
- On 2026-12-10 the certificate-type linkage was implemented in `src/pages/leaseContract/propertyVerify.vue`: `certNoLabel` and `certNoPlaceholder` are computed properties at lines 11-12 that return the label `房产证号` and placeholder `请输入房产证号` when `form.certType === '房产证'`, otherwise `产权证书编号` and `请输入产权证书编号`; they are bound to the certificate-number input at lines 85-86.
- On 2026-12-10 the build passed after the linkage change, and a mobile screenshot showed the default 不动产权证 state.
- On 2026-12-10 the user reported that all placeholders were still not displaying in the H5 page ("placeholder全部没有展示").
- Investigation on 2026-12-10 compared inputs in `stepLeaser.vue`, `stepHouseInfo.vue`, and `addPersonInfo.vue`: the working `stepHouseInfo.vue` co-owner inputs use inline styles `user-select: text; -webkit-user-select: text; caret-color: #3F51B5;`, while `propertyVerify.vue` inputs rely on Tailwind `placeholder:text-light-outline`.
- The current plan is to align `propertyVerify.vue` input markup with the working `stepHouseInfo.vue` pattern and add styles so placeholders display in H5; completion was not yet confirmed.

## Plan Review
- Plan file: `D:/plan/苏州市区租赁一件事H5/session-f75327cf-76d5-4f96-a27e-d4e0ed6411ab.md`.
- Review verdict PASS on 2026-12-10, score 76/100, 0 P0 issues.
- P1 issues raised: undefined label/placeholder mapping for the two certificate types and the empty/default state; hardcoded 产权证书编号 in validation or error text not yet checked; verification lacked unit tests.

## Reference Code
- Reference HTML `C:/Users/Administrator/Downloads/C端租赁/C端租赁/_2/code.html` shows the 房产证-mode property information form.
- It uses select placeholder 请选择行政区域 with options 姑苏区/工业园区/高新区/吴中区, certificate-type options 不动产权证/房产证, and input placeholder 请输入房产证号 for the 房产证号 field.
- Sibling reference files exist at 1, 3, 4, 5, _1, _3, _4, _5, _6, _7, _8, _9, _10, _11, _12, each with code.html.

<!-- MEMORY_FIELDS
{
  "category": "task",
  "name": "propertyverify_placeholder_task",
  "source_extraction_id": "36c292f0e9bf4cd9a3b62cf83d74e591",
  "version": 2,
  "memory_type": "entities"
}
-->