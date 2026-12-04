# 禅道 Bug 7212
苏住房防汛 C 端移动查询 H5「汛前检查/汛中巡检」现场照片必填校验缺失问题，2026-12-03 完成根因定位、代码修复、构建、实机验证、提交推送与禅道回写，全流程闭环、链路终止。

## 工单与现象
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7212；类型 codeerror；禅道 DB 连接名「新禅道」。
- 缺陷：汛前检查/汛中巡检提交时缺少「现场照片」必填校验，缺照片仍可提交。
- 截图附件 fileID 25515，显示 `#/pages/inspection/index?kind=pre` 页「现场照片」必填字段 0/6。

## 根因与代码
- `src/pages/inspection/index.vue` 的 `buildRemoteValues()` 校验 items 与 post-extra，但不检查 photos。
- `postInspectionValidate.ts` 仅对 `kind==='post'` 强制照片必填，pre/mid 无此校验；store 的 `validatePhotos` 允许空数组。
- 截图字段（「已落实整改隐患数量」等）来自 `Ref8443Inspection.vue`（`isRef8443()`），但测试环境走 `index.vue`（`.env` 无 `VITE_UI_REF8443`）。
- 修复：`buildRemoteValues()` 增照片必填校验 `index.vue:294-296`，`showError` 经 `toastError` 显示「请上传现场照片」，存草稿路径不受影响。

## 验证与提交
- dev 分支 clean tree；AGENTS.md 要求严格 4 段骨架；计划评审 88/100 通过、用户确认后实施。
- 基线构建因 tee 路径问题 exit 1 但 `DONE Build complete.`；修复后构建 exit 0，产物 `pages-inspection-index` chunk 含新校验；nginx 就地提供 dist。
- 实机验证通过（2026-12-03）：本地 8150 汛前检查页；早期本地 API 代理未接、localStorage 播种未生效、`getCurrentPages` 不在 window 导致无法构造物业区域，改用 agent-browser `network route` mock `/plan/complexPage` 返回「测试小区」并经真实 UI 点选注入 complexId；检查项为空、照片 0/6，点提交弹出 toast「请上传现场照片」且 URL 停在 `#/pages/inspection/index?kind=pre` 未跳转。test 8152 因需登录无法 UI 选区。
- 证据图 `C:/Users/Administrator/AppData/Local/Temp/zentao-7212/zentao-7212-toast-20261203-114142.png` 自检通过并内嵌入会话，用户确认验证通过。
- 提交推送：dev 分支 commit `d44fb19`，远端 SHA 核对一致；lint 未执行（项目无 eslint bin）。

## 回写与闭环
- 禅道回写：bug7212 → status=resolved / resolution=fixed / assignedTo=lichandan（创建人），resolvedBy=tiany（执行者），comment 附验证图（fileID 25542，action=resolved，files=25542），事务内复核后 commit。
- 回写字段原值：product=36、project=141、execution=142、openedBy=lichandan。
- P0 交接在 1.02M cost 触发，文档 `D:\plan\苏住房防汛C端\HANDOFF-CHAIN-bug7212-现场照片必填-hop1-20261203-1137.md`；chain_id=bug7212-现场照片必填校验，hop=1/10；提醒所称「第 9 节」不存在，接续指令实为文末「## 新会话第一步」。
- 曾排程下一跳 `schedule-292b0511-f913-4d28-ad64-dfd4cb8d977a`（DTSTART 2026-12-03 11:38:19，new_once），因本跳完成全部待办不再接续。
- 收尾：浏览器会话已关，TEMP 截图、comment 文件与 `.task-state` 已删，`git status` 干净；第 4 节五项未完成项清零、完成判定满足，链路终止不排下一跳。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7212",
  "source_extraction_id": "379a3645ec4645bba4e4590e5b548a8f",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "version": 2,
  "memory_type": "entities"
}
-->