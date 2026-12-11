# stepLeaser 暂存弹窗入口核查
于 2026-12-11 核查 `D:/repository/苏州市区租赁一件事H5/src/pages/leaseContract/stepLeaser.vue` 的暂存确认弹窗触发入口，未找到打开弹窗的入口。

## 弹窗现状
- `stepLeaser.vue` 暂存弹窗定义在约 202-215 行：`v-if="showSave"`、`id="draft-confirm-modal"`、标题“是否暂存当前申请？”。
- 弹窗说明文案为“暂存后可在「我的备案申请」待提交列表中随时继续填写与提交。”，取消按钮约 215 行为 `@click="showSave = false"`。
- `showSave` 声明为 `const showSave = __ref(false)`（约 57 行）。

## 入口核查
- 2026-12-11 grep 在 `stepLeaser.vue` 只找到 `showSave.value = false`（`confirmSave` 约 50 行、`go` 函数约 63 行）与取消按钮，未找到把 `showSave` 置为 `true` 的入口。
- `go` 函数约 63 行逻辑：跳转 `TAB:` 类路由时先 `showSave.value = false` 再 `uni.switchTab({url:u.slice(4)})`。
- 右上角暂存按钮如何打开弹窗尚未确认，需继续查看模板顶部按钮写法。

## 对比与背景
- `stepHouseInfo.vue` 暂存弹窗定义在约 248-264 行，确认按钮为 `@click="go('../home/RentalHome.html')"` 纯跳转；assistant 记录为 P1 待办且属已完成项，暂不改动。
- 此前读取显示 `stepLeaser.vue` 的 onMounted 回填、`persistLease`、`next`、`confirmSave` 逻辑均就位；`confirmSave` 成功时 `uni.showToast({ icon: 'success', title: '暂存成功' })` 并在 600ms 后 `uni.switchTab` 到 `/pages/leaseContract/index`。


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "task",
  "name": "step_leaser_modal",
  "source_extraction_id": "d5f833a9fa814fa097b9ba94d603eb4d",
  "version": 1,
  "memory_type": "entities"
}
-->