
# 会话交接
Session Handoff 是一个本地 skill，用于 AI 会话之间基于成本预算的自动交接。

## 触发
- 在 cost-meter 成本告警、reasoning-watchdog 反复纯推理、步数达到或超过 150、每步未缓存输入 token 超过 10k，或用户显式要求交接/新会话/超预算续做时触发。
- 在提交、构建、测试、前端验证门、待回答提问期间以及工具调用前避免交接。

## 交接载荷
- 在 D:\plan\<workspace>\HANDOFF-CHAIN-<chain_id>-hop<N>-<yyyyMMdd-HHmm>.md 下写九节交接文档。
- 必需的节顺序为：交接原因与阈值证据、原始目标、已完成、未完成、关键决策与约束、文件锚点、验证状态、已知坑、新会话第一步。

## 续做
- 用 schedule_create 排定一次性新会话，DTSTART 取约 10–20 秒后（Asia/Shanghai）。
- 只做交接；不执行下一会话的工作。
- 加载的 skill 目录是 C:\Users\Administrator\.dsh\skills\session-handoff。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "workflow_skill",
  "name": "session_handoff",
  "source_extraction_id": "d83c0ece80de4d93a808042d67461f4d",
  "version": 1,
  "memory_type": "entities"
}
-->