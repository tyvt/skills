# 记忆查找重排（memory rerank）
github.com-tyvt-skills 项目中用于改善锚点记忆 find 排名的重排逻辑，以及 openviking find 工具的检索限制。

## 组件与位置
- 脚本 `scripts\memory-pipeline\memory_rerank_lib.py` 定义 `ov_find_cli` 函数（约第 39 行）。
- 重排排序公式：sort_key = baseline_rank - 10*path_bonus，在基线 find 排名上按路径加成提升锚点。

## 工具限制
- `ov find`（openviking find）不支持 frontmatter 中文，中文 frontmatter 无法被正确检索，是 decision-range 等锚点排名偏低的原因之一。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "脚本",
  "name": "memory_rerank",
  "source_extraction_id": "05472018904249b4a07561f1f97084a9",
  "version": 1,
  "memory_type": "entities"
}
-->