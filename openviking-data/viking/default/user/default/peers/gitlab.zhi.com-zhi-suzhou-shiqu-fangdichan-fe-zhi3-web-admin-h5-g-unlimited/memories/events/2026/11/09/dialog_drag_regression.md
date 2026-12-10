
# Summary
ImageViewer 中的 X 按钮调用 el-dialog 的 handleClose（发出 update:visible=false），但某次回归提交中加入的 v-dialogDrag 指令吞掉了关闭按钮的点击。zs-dialog 使用同一指令却能正常关闭，因为它的 visible 是一个普通 data 属性，而 ImageViewer 将 :visible.sync 耦合到了由 store 支撑的 computed。标准的稳妥修复是阻止拖拽从关闭按钮上开始。
# 2026-11-09（周一）聊天记录：
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: 该文件被压缩成了几行很长的代码，因此 grep 会返回整行。我通过定位字符串偏移量来提取 `el-dialog` 关闭处理器的实际上下文。
**assistant [peer=gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited]**: X 按钮调用 `el-dialog` 的 `handleClose`（→ 发出 `update:visible=false`）。关闭逻辑本身没有问题；唯一能拦截头部 `mousedown`/click 的，就是我们在回归提交中添加的 `v-dialogDrag` 指令。`zs-dialog` 使用同一指令却能正常关闭，因为它的 `visible` 是普通 data 属性，而 `ImageViewer` 将 `:visible.sync` 耦合到由 store 支撑的 computed——但更重要的是，这是教科书式的“拖拽指令吞掉关闭按钮点击”回归。标准的稳妥修复是阻止拖拽从关闭按钮上开始。

编辑前，我先确认仓库状态和构建前置条件（worktree 路径 + `node_modules` 位置，因为构建配置使用了 `../` 相对路径）。


<!-- MEMORY_FIELDS
{
  "event_name": "dialog_drag_regression",
  "goal": "Diagnose ImageViewer close bug",
  "summary": "The X button in ImageViewer calls el-dialog's handleClose (emits update:visible=false), but the v-dialogDrag directive added in a regression commit swallows the close-button click. zs-dialog uses the same directive and closes fine because its visible is a plain data prop, while ImageViewer couples :visible.sync to a store-backed computed. The canonical safe fix is to stop the drag from starting on the close button.",
  "ranges": "0-2",
  "source_extraction_id": "433bccefcb4041fdb2a5670372442e62",
  "version": 1,
  "memory_type": "events"
}
-->