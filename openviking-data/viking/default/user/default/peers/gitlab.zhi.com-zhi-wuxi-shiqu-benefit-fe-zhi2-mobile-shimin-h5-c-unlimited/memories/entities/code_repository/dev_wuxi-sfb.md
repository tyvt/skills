# dev wuxi-sfb（实体记录）


# dev_wuxi-sfb

无锡市民 H5 福利前端的 Git 子模块分支，承载 src/utils/portal.js 模块。

## 描述
- 子模块位于一个父仓库内，其 gitlink 指向该分支。
- 工作树处于 dev_wuxi-sfb；ESLint 可执行文件装在子模块内部，而非父仓库。

## 约定
- 提交信息遵循 type(scope): 中文描述 格式，例如 fix(portal): 灵犀绑定选屋后首页房屋标题不再被占位文案覆盖。
- 只暂存预期的源文件；_review.json 保持未跟踪，临时验证产物（如 mergefix_home.png）用后即删。

## 已知问题
- 第 332 行与 478 行存在两处既有的 ESLint operator-linebreak 错误，与 HEAD 逐字节一致，且不在近期 207–226 的改动范围内，因此保持原样，不用 --fix 改动它们。

## 重要活动
- 2026-11-24：提交 b95e5d5（在 src/utils/portal.js 中 +17/−9，修复灵犀选屋后首页房屋标题被占位文案覆盖的问题）已推送到 origin/dev_wuxi-sfb；远端 SHA 与本地 HEAD 一致，ahead/behind 均为 0。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-shiqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "code_repository",
  "name": "dev_wuxi-sfb",
  "source_extraction_id": "c9f74b394f004cd0a91a86c508e4a5e5",
  "version": 1,
  "memory_type": "entities"
}
-->