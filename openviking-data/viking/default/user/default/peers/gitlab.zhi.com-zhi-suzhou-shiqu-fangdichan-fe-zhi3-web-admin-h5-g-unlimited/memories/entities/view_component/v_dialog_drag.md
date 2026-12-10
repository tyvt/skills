# v-dialogDrag（实体记录）


# v-dialogDrag
v-dialogDrag 是 zhi2-web-admin 中的一个拖拽指令，曾被修复以保留 el-dialog 关闭按钮的点击。
## 问题
- v-dialogDrag 曾拦截 el-dialog 关闭按钮的点击。
- 绑定 :visible.sync 到 store 计算值的 ImageViewer 无法通过 X 按钮关闭，而 zs-dialog 可以，因为其 visible 是普通 data prop。
## 修复
- bug 6373，提交 d71a36607，在 drag.js 的 onmousedown 中对 .el-dialog__headerbtn 提前返回，保留点击而不重新定位对话框。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "view_component",
  "name": "v_dialog_drag",
  "source_extraction_id": "e89af3197010451c82e4f951e0c5fd15",
  "version": 1,
  "memory_type": "entities"
}
-->