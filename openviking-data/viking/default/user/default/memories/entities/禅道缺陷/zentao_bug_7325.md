# 禅道缺陷 7325 候选人超限提示词优化
锡山业主决策 H5 的禅道缺陷 7325 于 2026-12-07 完成修复、提交推送并回写 resolved/fixed。

## 修复内容
- 用户报告：业委会选举候选人超限 toast 文案改为「最多可选 N 名，如需更换，请先取消已选」。
- 涉及 `StepChoose.vue:209` 与 `StepChooseGroup.vue:239`。
- `StepChooseGroup.vue` 保留组名前缀。

## 交付状态
- 已提交推送 commit `1c44f13` 到 `main-feature-v2`。
- 禅道 7325 已回写 `resolved/fixed`。
- 禅道附件无截图；用户明示接受静态证据：diff、两次 build 通过、编译产物含新文案。

## 验证限制
- 锡山业主决策 H5 为微信自动登录，独立浏览器打开报「初始化失败」，无法实机复现截图。
- 与历史 7248 同类情况一致；相关通用模式见技术模式「微信自动登录H5验收限制」。

<!-- MEMORY_FIELDS
{
  "category": "禅道缺陷",
  "name": "zentao_bug_7325",
  "source_extraction_id": "1603ee5dc7cf43389af2a27f811c4232",
  "version": 1,
  "memory_type": "entities"
}
-->