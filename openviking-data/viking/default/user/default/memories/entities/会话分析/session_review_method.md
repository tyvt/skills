# 会话复盘方法
DSH 的只读会话复盘方法：按目标日筛选活跃会话文件，统计消耗、步数与错误，数据来自会话 JSON 元数据。

## 数据源
- 按会话文件 mtime 筛选目标日活跃会话；mtime 可能受批量复制影响，需结合内部 createdAt 判断，createdAt 可早于 mtime。
- 会话文件仅含元数据、无完整消息文本；字段含 createdAt、tokenUsage（未命中/缓存读/输出/cacheWrite）、title/todos/response。
- 2026-11-30 复盘命中 342 个会话：createdAt 为 11-30 新建 122，其余 11-24~29 建立但当日活跃。

## 检索限制
- 2026-11-30 复盘确认 context-mode 知识库为空且无 session_search 工具，无法全文检索会话错误；2026-12-01 复盘确认投影 JSON 不含工具逐步 stderr/门禁拒绝正文，仅有聚合行如 failure: null，无法逐条列出工具失败/stall/构建失败。
- 错误信号只能来自会话 JSON 元数据（title/todos/response）关键词抽样，可能不完整；需区分字段名（如 invalidSeq）与真实错误。

## 统计口径与观察
- token 分未命中/缓存读/输出/cacheWrite；等效成本按 cacheRead×0.1 + uncached + output×4 计算，并用缓存命中率衡量健康度；步数（steps）与轮数（turns）分开统计。
- 2026-11-30：未命中 44,148,755、缓存读 1,127,560,448、输出 12,252,686、cacheWrite 0，等效成本 205,915,544、缓存命中率 96.23%；总 16,079 步/405 轮，均值 47.0 步/1.2 轮。
- 高消耗 TOP3：1afc1eb8、7c84db9e、cb855cf4；高步数 TOP3：b07b2f6a（191）、f37f8e2c（152）、fa8fa774（148），集中在禅道修复验证/交接链。
- 模型分布：hy4flash-free 335、zai_glm-5.3-flash 6、NA 1；缓存命中低于 80% 共 13 个，多为 3~6 步记忆审计短会话。

<!-- MEMORY_FIELDS
{
  "category": "会话分析",
  "name": "session_review_method",
  "source_extraction_id": "8cae1528076d47ebb1b99aee9b74d3a6",
  "version": 2,
  "memory_type": "entities"
}
-->