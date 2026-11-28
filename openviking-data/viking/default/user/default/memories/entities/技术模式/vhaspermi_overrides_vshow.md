---
audit_status: valid
last_checked: 2026-11-28T09:20:49+08:00
verdict_note: ownerDecision/detail.vue 第38行 v-if=isFormDisabled&&bizState==2&&showRevote&&checkPermission([...])，v-hasPermi 覆盖修复属实。
---
# v-hasPermi 覆盖 v-show 致按钮误显
太仓G端按钮混用 `v-show` + `v-hasPermi`，指令直接设 `el.style.display` 覆盖 `v-show` 隐藏，致有权限时忽略业务判断而显示。

## 问题根因
- `v-hasPermi` 指令直接修改 `el.style.display`（见 `hasPermi.js`）
- 状态变更后 `v-show` 隐藏被其覆盖，按钮持续显示，与后端 `decisionState` 无关
- 用户有权限时忽略 `showRevote` 等业务判断而显示按钮

## 修复约定
- 改用 `v-if` 合并权限判断 `checkPermission([...])`，不混用 `v-show` + `v-hasPermi`
- 涉及按钮：撤销（revoke）、「提前开始」、「重新发起表决」等
- ownerDecision/detail.vue、sortDecison/detail.vue 中「重新发起表决」按钮条件：`v-if="isFormDisabled && form.bizState == '2' && showRevote && checkPermission(['estate:ownerDecision:revoke'])"`
- 该按钮仅在维修资金表决且表决已结束（`decisionState === '3'`）并有结果时显示，未开始状态不显示

## 验证与归属
- 验证证据：extracted source=cursor project=太仓G
- 验证证据：会话 149638fc 与 627ed433 用户报按钮误显/仍显示
- 涉及文件：ownerDecision/detail.vue、sortDecison/detail.vue、optionDecision/detail.vue、generalDecision/detail.vue、directives/permission/hasPermi.js、utils/permission.js、maintainDecision/detail.vue、api/estate/ownerDecision.js、repairFunds/usage/publicity/components/StartPublicityBtn.vue、mixins/detailMixins.js
- 所属项目：太仓G；来源会话：149638fc-44a7-4dab-b512-5ab121c6a255、627ed433-0312-4248-8d0c-0ba8b9adafb6；代码基线：none

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "vhaspermi_overrides_vshow",
  "source_extraction_id": "dd32723f05a14b2bb4948bdacf39d9ea",
  "version": 2,
  "memory_type": "entities"
}
-->