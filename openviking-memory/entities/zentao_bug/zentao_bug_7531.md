# 禅道 Bug 7531
禅道 7531「详情空历史累计与二级标题行显示」是苏住房防汛C端物业管理信息月报移动端的详情显示缺陷，2026-12-11 已修复并通过 e2e 验证与用户确认。

## 问题表现
- E2E 用例 `tests/e2e/monthly-report-3098.spec.ts:108`（禅道3098 物业管理信息月报移动端 › 禅道7531）失败：`.mr-grid-sub` 首个 `.mr-grid-val` 期望文本 "/" 但元素未找到。
- 首次失败在 spec.ts:157-158（subRow 两个 val 期望 "/"），error-context 显示 DOM 中「在管面积 1 /」；测试改为 `toBeVisible`/`toHaveCount(2)`/`toHaveText(['/', '/'])` 后仍在 spec.ts:158 失败。

## 根因与修复
- 根因：`src/pages/monthly-report/detail.vue` 的 `rows` computed 中 `walk` 用 `depth <= 1`，把 depth=1 的二级标题误标为 `group` 行；模板对 `group` 不渲染数据列，导致二级标题行没有本月新增/历史累计列。
- 修复：判断改为 `depth === 0`（与 `stats.vue` 的 walk 一致），使 depth=1 且有 children 的节点渲染为 `sub` 行；`detail.vue:105-108` 的 `v-else-if (row.type === 'sub')` 分支输出两个 `<text class="mr-grid-cell mr-grid-val">/</text>`。

## 验证与结果
- 2026-12-11 两次 `bun run build:h5` 均成功（EXIT=0），uni-app 5.33（vue3），输出 ./dist；uni-app 更新提示与 Dart Sass legacy-js-api 弃用警告不影响构建。
- 修复后运行单条 e2e：`1 passed (1.2s)`，EXIT=0；截图 `bug7531-verify-20261211-125439.png`（390×844）已出并展示。
- 2026-12-11 用户在验证门选择「确认通过（推荐）」。
- 2026-12-11 修复随提交 `f602be5`（fix(月报): 禅道7531 详情二级标题与空历史累计显示）推送（Everything up-to-date），7 文件变更 169 insertions/23 deletions。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7531",
  "source_extraction_id": "0bd0bf43712741b9874d6496f5fe0691",
  "version": 2,
  "memory_type": "entities"
}
-->