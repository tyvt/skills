# stepLeaser暂存弹窗
`src/pages/leaseContract/stepLeaser.vue` 中的「是否暂存当前申请？」确认弹窗由 `showSave` 控制，默认隐藏并通过右上角暂存入口触发。

## 状态与入口
- 第 57 行定义 `const showSave = __ref(false)`，弹窗初始隐藏。
- 第 50 行与第 215 行会把 `showSave.value` / `showSave` 设为 false，用于关闭弹窗。
- 第 51 行的暂存成功提示为 `uni.showToast({ icon: 'success', title: '暂存成功' })`。
- 路由处理中，若目标以 `TAB:` 开头，会先隐藏暂存弹窗，再调用 `uni.switchTab({ url: u.slice(4) })` 并返回。

## 弹窗内容
- 第 202 行注释写明「是否暂存弹窗（默认隐藏，点击右上角暂存弹出）」。
- 第 203 行容器为 `draft-confirm-modal`，使用 `v-if="showSave"`、`role="dialog"`、`aria-modal="true"` 和 `aria-labelledby="draft-modal-title"`。
- 第 209 行标题为「是否暂存当前申请？」。
- 第 211 行说明为「暂存后可在「我的备案申请」待提交列表中随时继续填写与提交。」
- 第 215 行关闭按钮绑定 `@click="showSave = false"`。

## 样式与交互约束
- 弹窗容器阻止 `@touchmove.stop.prevent` 与 `@wheel.stop.prevent`，并使用 `fixed inset-0 z-50 bg-light-scrim/45 flex items-center justify-center px-6`。
- 关闭按钮使用 `h-12 px-4 rounded bg-light-surface-container-low border border-light-outline-variant`，并带 hover/active 过渡态。

<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "技术模式",
  "name": "stepLeaser暂存弹窗",
  "source_extraction_id": "5513776acf204c85860176af494b4f14",
  "version": 1,
  "memory_type": "entities"
}
-->