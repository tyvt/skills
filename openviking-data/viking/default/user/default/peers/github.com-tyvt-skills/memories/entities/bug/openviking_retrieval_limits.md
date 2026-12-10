# OpenViking 检索链路限制（v0.5.5）
OpenViking 0.5.5 在消费端存在分层检索门控与关键词检索能力边界，导致新写入的记忆难以被 find/search 召回。

## 分层检索门控
- 2026-12-10 发现：文件级 embedding 已生成并入库，但 find/search 只返回目录级 .abstract.md，不返回文件级结果；根因指向递归搜索阶段父目录 L0/L1 摘要未命中时遍历到不了子文件
- bug_root_cause/ 下新写入的 6 条样本在分类 find 里几乎不出现，多数查询只返回 .overview 和一条旧记忆（删除_ID_不匹配.md）
- 2026-12-10 实测：ov overview 的 bug_root_cause 概览只列出 delete_id_mismatch，而 ov tree 能看到新写入的多个文件（zhi2-web-admin、data-property 等），印证文件在库但概览陈旧
- 若 embedding 模型在写入前后变动或服务波动（如 Ollama 不可用），向量空间一致性也可能受影响，但更可能是目录摘要门控
- 排查：用 ov grep 搜独特 changed_files 值确认文件在库；用 ov overview 查看目录 L1 概览是否反映新条目；概览陈旧时用 reindex 的 semantic_and_vectors 模式刷新子树

## 关键词检索限制
- keywords 搜索报不支持不是配置错误：BM25 目前仅支持云端 VikingDB/volcengine 后端，本地 Ollama + local engine 在请求边界被拒绝
- find 走纯向量语义搜索，不经过 BM25；CLI 层无法做"带/不带 changed_files 过滤"的 A/B
- 离线重排脚本（读 frontmatter 再加权）是当前条件下唯一可行的验证与消费方式

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "bug",
  "name": "openviking_retrieval_limits",
  "source_extraction_id": "4c25876664e84aa69ad0027844493449",
  "version": 1,
  "memory_type": "entities"
}
-->