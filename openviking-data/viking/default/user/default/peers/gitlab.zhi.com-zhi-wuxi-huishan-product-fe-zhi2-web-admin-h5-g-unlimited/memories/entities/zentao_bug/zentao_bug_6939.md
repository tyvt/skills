# 禅道缺陷 6939
禅道 6939 是惠山物管停车泊位列表审核报错缺陷；其隐藏「审批」按钮的临时修复于 2026-12-07 被要求回退，以恢复审批入口。

## 缺陷与根因
- 禅道 6939「【惠山物管】停车泊位审核报错」，类型 codeerror、状态 resolved，2026-11-24 15:28:55 由 zhoudongdong 提单并指派给 zhoudongdong。
- 根因：社区角色审核后状态仍为「核准中」，导致社区角色可对同一条停车泊位重复审核，审核流程出错。
- 禅道反馈：业务逻辑完善前需先关闭外部审核入口。

## 原修复（待回退）
- 修复提交 `e4430964e fix(parkingSpace): 停车泊位列表隐藏审批按钮(禅道6939)`。
- 改动文件 `src/views/benefit/parkingSpace/index.vue`：从 `operationButtons` 移除「审批」按钮对象，删除仅服务于该按钮的 `isApproveDisabled` 函数。
- 保留 `handleApproval` 与 `batchApprovalDialog`，待业务逻辑完善后恢复。
- 禅道 resolved 备注（2026-11-24 17:20:11，actor tiany）：改动前后构建 exit 0；实机工具栏为「下载模板/导入/导出/提交/新增/删除」，无「审批/审核」按钮，验证截图 fileID=24204。

## 回退请求与定位
- 2026-12-07 用户要求回退该改动（恢复「审批」按钮）。
- 目标文件位于 `D:\repository\惠山二期G\zhi2-web-admin\src\views\benefit\parkingSpace\index.vue`，子模块分支 develop/v2.6.2-huishan，HEAD `3a55e877b`。
- 父仓 `D:\repository\惠山二期G` 近程提交含 `ed530a0 chore: 更新 zhi2-web-admin 子模块指针（#7115 维护表决结果修复）`，但 git log --grep 6939 未命中父仓直接提交。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "zentao_bug",
  "name": "zentao_bug_6939",
  "source_extraction_id": "49adbcd6ac1b46fe854e36bace00bd75",
  "version": 1,
  "memory_type": "entities"
}
-->