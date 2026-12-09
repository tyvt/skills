# 禅道 Bug 7147
禅道缺陷 7147「信息报送备案编辑页/详情页『完成交付所需后续资金』单位统一为万元」：2026-12-01 完成子模块与父仓推送、禅道带图回写 resolved/fixed 及过程清理；根因修复与实机验证在此前跳次完成并获用户确认。chain_id=禅道7147资金单位 hop1 待办全清、链路终止，不排 hop2。

## 问题与修复
- 提单 bug 7147，openedBy=zhunan，产品 72 / 项目 200 / 执行 201；问题为编辑页/详情页「完成交付所需后续资金」单位误用「元」
- 修复 `detail.vue:300` 与 `changeDetail.vue:351` 两处 `unit: 元→万元`
- `:332/:383` 的「元」是面积字段，属另一缺陷，不在本单范围
- plan_review 异常经用户人工确认实施；eslint、build 通过，实机「50.00万元」截图经用户确认通过

## 提交与推送
- 子模块提交 `dc127ac0c` 推送被拒（远端有新提交），`pull --rebase` 后为 `7c02f0f3d`，推送 develop 成功
- 远端并行推送 tip `49a175d3` 是 `7c02f0f3d` 与父仓远端 gitlink `2a66f32a` 的共同后代；按「gitlink 冲突取后代提交」最终父仓 gitlink 取 `49a175d3`
- 父仓 gitlink 提交 `0302abc` → rebase 为 `a5bc053`，推送 `develop/v3.0.0` 成功（ahead=0/behind=0）
- rebase 中 `deploy/nginx.conf` 环境片段 stash→rebase→恢复未丢失；子模块 hooksPath 恢复 `.husky/_`
- 子模块工作区 `public/version.json`、`src/views/presale/leaseContractEntry/detail.vue`（并行任务 WIP/构建产物）未触碰

## 验证与回写
- 验证图上传得 fileID `25254`（png），内嵌 comment 且 `zt_file` 挂到 bug 7147
- 事务回写已提交并复核：status=resolved、resolution=fixed、resolvedBy=tiany、assignedTo=zhunan
- 清理：4 个临时截图/HTML 已删，agent-browser 会话 `task7147-cc910e265cf3` 已关闭，无残留后台 job

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7147",
  "source_extraction_id": "a64772ca026c4beb9a011d5135473dcd",
  "version": 1,
  "memory_type": "entities"
}
-->