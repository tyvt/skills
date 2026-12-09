# v-dialogDrag
v-dialogDrag is a drag directive in zhi2-web-admin that was fixed to preserve el-dialog close-button clicks.
## Problem
- v-dialogDrag once intercepted el-dialog close-button clicks.
- ImageViewer with :visible.sync bound to a store computed value could not close through the X button, while zs-dialog could because visible is a normal data prop.
## Fix
- bug 6373, commit d71a36607, returns early for .el-dialog__headerbtn in drag.js onmousedown, preserving the click without repositioning the dialog.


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