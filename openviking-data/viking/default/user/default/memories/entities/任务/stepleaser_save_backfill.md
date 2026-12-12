# StepLeaser 租赁信息保存与回填改造
2026-12-11 在 `D:/repository/苏州市区租赁一件事H5` 为 `src/pages/leaseContract/stepLeaser.vue` 接入真实保存接口与草稿回填，暂存弹窗确认按钮改为保存。

## 改造前后
- 改造前：`next()` 仅 `draft.patch({ leaseInfo: { ...form } })` 后 `uni.navigateTo` 到 `/pages/leaseContract/stepTenantry`，不调用 save；无草稿回填；暂存确认按钮绑定纯跳转 `go('../home/RentalHome.html')`。
- 改造后（2026-12-11）：新增 `onMounted` 从 `draft.leaseInfo` 回填；`next()` 与 `confirmSave()` 改调真实 save；`confirmSave` 参考 stepHouseInfo（校验 leaseContractId、saving 标志，保存后 patch 草稿、隐藏弹窗、toast「暂存成功」、switchTab 到 `/pages/leaseContract/index`）；暂存弹窗确认按钮改绑 `confirmSave`。
- 三次文件更新均 updated successfully；2026-12-11 hop1 验收称改造生效并通过 `npm run build:h5`。

## 实现依据
- 保存字段映射、save 接口、draft/attachment store 结构与 stepHouseInfo 参考模式见 `代码仓库/suzhou_lease_h5`。

## 待办与观察
- build-gate：改动完成后统一跑 `npm run build:h5` 作验证基线以区分预存错误；两项 P0 完成确认后按交接第 9 节第 3 条启动后台 build 验证本批改动。
- 2026-12-11 orchestrator-gate 连续 5 次 grep（阈值 5）后拦截，提示改用 spawn_teammate 扇出、workflow 编排或 `orchestrate {op:"full"}`。
- 范围决定：右上角暂存入口缺失（模板 header 无 `showSave=true` 触发绑定，stepHouseInfo 同样缺失）属静态稿遗留、非本跳引入，本轮不扩展修复。

## 代码状态与表单细节
- 2026-12-11 04:56 读取前 25 行时 `next()` 仍为 `draft.patch` 后 `uni.navigateTo`，未见 save，与改造记录不一致。
- 2026-12-12 复查前 82 行：已见 `persistLease()` 调 `buildLeaseSavePayload(draft.leaseContractId, identity.applicantType, { ...form })` 与 `saveLeaseContract`；`next()` 先 patch `draft.leaseInfo`，无 `leaseContractId` 时跳 `/pages/leaseContract/stepTenantry`，有 id 时保存后在 `finally` 跳转；`confirmSave()` 有 id 时保存、patch 草稿、toast「暂存成功」并 switchTab 到 `/pages/leaseContract/index`。
- 表单初值含 `signDate`、`startDate`、`months: '12'`、`endDate`、`rent`、`payType: '付3个月 · 押1个月'`、`leaseType: '整租'`、`area`、`remark`；`calcEnd()` 按开始日期加月数计算结束日期。
- 2026-12-11 05:00 搜索仍显示 `showSave`、暂存弹窗与 `go()` 中 `TAB:` 分支隐藏弹窗逻辑；弹窗标题“是否暂存当前申请？”，正文“暂存后可在「我的备案申请」待提交列表中随时继续填写与提交。”


<!-- MEMORY_FIELDS
{
  "category": "任务",
  "name": "stepLeaser_save_backfill",
  "source_extraction_id": "2e713d76ae6c4e4aa561ed95c1e3641b",
  "source_extraction_ids": [
    "497c259d56c941f1bbadfe25919d62e5",
    "566e7c582fdb45de87d458b73c25e254",
    "6151287f8a7d4958b6c10d5d1573418b"
  ],
  "version": 10,
  "memory_type": "entities"
}
-->