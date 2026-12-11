# changed_files_ab.py
scripts/memory-pipeline/changed_files_ab.py 用于对比 OpenViking 记忆检索的 A/B 排序结果。

## 指标与旧记录
- 输出 improved、worse、same 与 anchor_not_in_pool 等指标。
- 早期记录 sort_key=baseline_rank-4*path_bonus；该值已被 hop201 的 `baseline_rank - 10 * path_bonus - 5 * title_overlap` 取代。
- ov find 不支持 frontmatter 过滤，需要在脚本侧处理。

## 当前排序行为
- 2026-12-11 hop201：ov_find 去掉 `cmd` 回显并修复折行 URI。
- zs 锚点使用 entities 全库 limit=30 的宽池。
- rerank 使用 path_bonus 与 title_overlap；缺失锚点的 baseline 记为池尾+1。

## 修改门槛
- 修改该脚本前需满足编排器 gate：项目范围内首次改盘前先制定 todo 计划（如 `D:\plan\skills\hop201-changed-files-ab-scope.md`），并经过 plan review。


<!-- MEMORY_FIELDS
{
  "category": "脚本",
  "name": "changed_files_ab",
  "source_extraction_id": "afa60056817a4265993edac1b932f133",
  "peer_id": "github.com-tyvt-skills",
  "version": 2,
  "memory_type": "entities"
}
-->