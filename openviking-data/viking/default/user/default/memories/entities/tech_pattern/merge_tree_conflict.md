# git merge-tree 只读复现 cherry-pick 冲突
在目标分支 HEAD 上用 `git merge-tree --write-tree --merge-base=<commit>^ HEAD <commit>` 可只读复现某个 cherry-pick 的冲突并提取冲突标记两侧内容，无需改动任何工作树。

## 用法
- 命令形态：`git merge-tree --write-tree --merge-base=<sha>^ HEAD <sha>`，其中 `<sha>` 为待 cherry-pick 的提交，`--merge-base` 取其父提交以对齐三点合并。
- 结果树中冲突文件带冲突标记，可直接提取两侧文本与行号锚点，用于给出手工迁移方案而不落盘。

## 适用条件与验证
- 需 Git 2.56+（支持 `merge-tree --write-tree`）；所有候选提交须先存在于目标分支仓库。
- 2026-12-03 园区修复同步maintain：在 `-maintain` HEAD `6d41333d3` 上复现 11 个冲突项，与 hop1 cherry-pick 结果一致；6980 候选 `7b0c16416` 因修复已由 `34e067379` 进入而显示无冲突。

<!-- MEMORY_FIELDS
{
  "category": "tech_pattern",
  "name": "merge_tree_conflict",
  "source_extraction_id": "9a357603a33842c1b2266a6105920b96",
  "version": 1,
  "memory_type": "entities"
}
-->