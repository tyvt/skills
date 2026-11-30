---
audit_status: valid
last_checked: 2026-11-28T03:12:44+08:00
verdict_note: 苏住房防汛C端 dist-mp-weixin/components/flood/StageFilterDialog.js 命中，交接记录完整
---
# 禅道任务 2942
禅道任务 2942 是求援工单填报弹窗开发任务，用于选择物业管理区域与预警事项。

## 需求与决策
- 任务 2942（`http://zentao-biz.zhi.com/index.php?m=task&f=view&id=2942`；标题「求援工单填报弹窗（物业管理区域 + 预警事项）」）要求在填报工单前弹出选择「物业管理区域 + 预警事项」。
- 三条禅道需求：物业用户只看本区域数据；物业区域默认取账号所选区域、仍可改、选项为授权区域；联系人/电话自动填充且可编辑。
- 附件 fileID 24508/24509/24523 显示「请先选择预警事项」，与书面「默认当前登录区域」冲突；2026-11-26 用户澄清没有「当前登录区域」字段：改用下拉框所选物业区域，移除登录字段预填，核心工作变为修复区域下拉数据源。
- 审计：状态 valid，上次检查 2026-11-27T00:51:38+08:00；防汛 C 端命中 StageFilterDialog/RescueFillDialog/common/complex/page，任务进度属实。

## 计划与实现
- 拟定含 todo_write 步骤与计划文件的简明计划，发送编排器，审批通过（82 分，0 P0），2026-11-26 用户确认并更新 frontmatter。
- 基于 StageFilterDialog 编写 RescueFillDialog，修正样式引用，更新 index.vue 与 form.vue，移除 form 的 DEMO_COMPLEX；端口 8150 未监听，故启动本地静态服务并打开浏览器。
- 用户选择继续；补充计划通过三轮评审（82→86→91，均 0 P0）；基线与改后构建均 DONE（job bash-b5b4060862cf4d5f），因编排器结构化通道拒绝而用后台任务加监听。

## 相关文件
- `index.vue:146-147`：物业角色显示填报按钮并打开弹窗；`canFill=false` 时未登录隐藏。
- `form.vue`：query 校验并传真实 complexId/eventId；13-20 行取登录用户 realName/nickName/userName 加电话作为可编辑联系人/电话。

## 验证与交接
- hop1/2 用本地 8150 加 sessionStorage 模拟物业用户 wyqy，点击填报弹出弹窗；截图 `task2942-dialog-20261126-104656.png` 与 `task2942-rescue-20261126-104402.png` 位于 `C:/Users/ADMINI~1/AppData/Local/Temp/`。
- hop2 截图自检通过（1256×581）：弹窗标题「填报工单」，含预警事项与物业区域选择、取消/确认；用户称需求 2、3 未体现；hop3 发现联系人/电话自动填充由 bug7002 逻辑实现，而默认登录区域仍缺失。
- 联系人/电话真机 E2E 受阻：表单页需在列表弹窗确认后正常导航进入（直接访问跳登录），本地后端未配置返回「connection timed out」。
- hop3 mock `/common/complex/page` 返回授权区域（观澜花园、湖畔家园）并注入物业用户；区域下拉在预警选择前打开；选区域观澜花园小区与预警台风蓝色预警后切换预警，区域保持不变；截图自检有效非空。
- 交接：hop1 文档 `D:/plan/苏住房防汛C端/HANDOFF-CHAIN-zentao-2942-rescue-dialog-hop1-20261126-1047.md`；hop2 排定 10:48；hop3 硬交接文档 `HANDOFF-CHAIN-zentao-2942-rescue-dialog-hop3-20261126-1106.md`（9 节，chain_id/hop=3/maxHops=10，剩 4 跳）；下次排程 `schedule-417f9435-a506-431f-a524-01c1acbe4f0c` 11:07:08（+15 秒）new_once；待办：表单联系人/电话截图、验证门确认、提交推送、禅道 #2942 带图回写；默认继续，除非用户说不要提交。

<!-- MEMORY_FIELDS
{
  "category": "zentao_task",
  "name": "zentao_task_2942",
  "source_extraction_id": "7a596b8987fc4e5da069ad202fc82d77",
  "version": 7,
  "memory_type": "entities"
}
-->