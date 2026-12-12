---
decision_id: -V3/zhi2-web-admin-d71a3660-bug_fix
source_repo: 苏州市房地产监测V3/zhi2-web-admin
commit_sha: d71a36607c6aa53f30a3dc0c0c3771eeaadb346e
created: 2026-11-09
dedup_key: bug_fix:4f4635bf97c79922
memory_type: bug_fix
---

# fix(dialog): 修复 v-dialogDrag 拖拽指令吞掉关闭按钮 click，导致预览 X 无法关闭弹窗



el-dialog 关闭按钮(.el-dialog__headerbtn)位于 header 内，其 mousedown 冒泡到
dialogHeaderEl 的拖拽 onmousedown，指令随即把 .el-dialog 重定位为 absolute，
浏览器取消后续 click，X 无法触发 handleClose/closePreview，预览无法关闭（禅道#6373）。
在拖拽 onmousedown 开头拦截来自 .el-dialog__headerbtn 的 mousedown，避免误启动拖拽，
不影响标题栏正常拖拽与缩放手柄(@mousedown.stop.prevent)。

<!-- MEMORY_FIELDS
{
  "version": 1
}
-->