# 禅道缺陷7254 退款利息计算弹框样式错位
物业 refundNotice 模块禅道缺陷 7254 于 2026-12-04 完成迁移式修复、构建、提交推送与禅道回写，按用户明示跳过实机验证，链路终止。

## 问题与根因
- 禅道链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7254；前端样式缺陷，指派给 tiany。
- 分支 develop/v2.6.2-suzhufang-maintain（父仓与子模块均在此分支，用户 2026-12-04 明确"-maintain分支"）；文件 zhi2-web-admin/src/views/maintenance/refundNotice/components/RefundInterestDialog.vue。
- 现象："退款利息计算"弹框 footer 按钮分散、宽度不均、弹框过宽、确认按钮对比度低。
- 根因：本分支含迁移进来的旧版 RefundInterestDialog.vue，未设 zs-size、无布局样式，被 zs-dialog 的 .dialog-box { display:flex } 拉开；与园区物管 bug6839 同现象。
- 已验证修复 commit 2b61e11d2（bug 6839）未合入本分支，当前文件正是修复前版本。

## 修复与验证
- 修复：cherry-pick 2b61e11d2（逐字 diff，+51/-16），文件 hash 与源提交一致；amend commit message 记录 bug7254 迁移。
- 计划经 plan_review 通过（score 90；首次因跳过 agent-browser 被判 P0，补充显式风险接受后通过），用户确认实施。
- 验证：eslint 通过；npm run build 通过（BUILD_EXIT=0，仅既存 Sass 弃用告警）。
- 按用户 2026-12-04 明示"build 成功直接提交推送回写禅道，不用验证"跳过 agent-browser 实机截图，已在计划与禅道备注记录豁免。

## 提交与禅道回写
- 子模块提交 089b59e61、父仓 gitlink b95ea6e，两端已推送且 git ls-remote SHA 一致。
- 禅道回写：zt_bug:7254 → status=resolved / resolution=fixed / resolvedBy=tiany / assignedTo=zszhangguojian（退回报单人）；DBX 事务 UPDATE + INSERT action 105084，事务内复核后 commit（影响行数均=1）。
- 收尾：过程产物已清理，父仓/子模块工作区干净。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7254",
  "source_extraction_id": "29ec125402c042bf9c07d40e6f445709",
  "version": 1,
  "memory_type": "entities"
}
-->