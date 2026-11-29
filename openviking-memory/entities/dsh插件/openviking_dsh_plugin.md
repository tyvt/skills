---
audit_status: valid
last_checked: 2026-11-29T13:44:46+08:00
verdict_note: OpenViking 仓库文档实证 @openviking/dsh-memory-plugin 存在及 DSH 会话镜像链路；插件实体与机制属实，历史数值为带时点观察且未被现状推翻。
---
# @openviking/dsh-memory-plugin
OpenViking 官方 DSH 插件（非社区版 @yadsh），把 DSH 会话实时镜像到 OpenViking，直连 127.0.0.1:1933。

## 基本信息
- 版本 0.5.31；会话 URI：viking://user/default/sessions/dsh-session-<id>
- 2026-11-02 确认会话已写入；与 import-to-ov.mjs 批量导入是实时镜像/历史迁移两条独立链路
- 自动沉淀只产事件型碎片摘要，无带因果与数值的结构化结论实体，需助手主动写 entities 卡（as of 2026-11-14）

## 机制与召回
- pending tokens 由 VLM（hy3）抽取，仅 turn/end 且达 commitTokenThreshold（原 20000，重启后 8000）才提交，非实时
- autoRecall（别名 syncTurns）默认开启：每步前 find，recallLimit=10、scoreThreshold=0.35、recallTokenBudget=2000
- 召回按用户 turn 触发，间隔 2–119 步、均值约 40；profile 索引均 15285 字符/400 文件名；覆盖率 83%（272 会话中 225 含注入）
- 2026-11-05 业务会话每轮注入 <openviking-context> 2-3 次；改 bug 会话主动 MCP=0；写镜像开启 allow_metadata_override:true，注入记入 .recall_log.json（dsh-session-fe39d020 turn 2524 记 10 个 URI）
- 2026-11-05 导入 dsh-session-fe39d020：pending_tokens≈7459、commit_count 42、memories_extracted 29

## 审计与召回质量
- 2026-11-09 审计：recallDedupTurns:8 未抑制重复，5128 次注入仅 1923 唯一 URI（重复率 62.5%，同会话 817 次）；bug_fix、技术模式 等 5 个高频 URI 是目录节点非记忆文件；scoreThreshold=0.40 未过滤任何条目（98.3% 分数 0.7–0.9，min 0.50）
- 18% 显式调 OV 工具、16% 检索/展开；Top1 严格相关 50%、噪声 31.7%，精确 bugID 检索返回全错号

## 已知问题与实测
- 并发 commit 静默丢数据：手动与自动同会话同时提交则后队挂起、extracted 返空 {} 不报错；2026-11-02 确认与「记忆丢失」同根因，全量导入须串行
- pending_tokens 累积不提交：长会话实测 59706；2026-11-05 多会话偏高（如 19009）且 memories_extracted=0，为队列堆积写回滞后
- 重启后 recallPeerScope: actor 生效；短模拟（2 条无工具结果）commit 42s、extracted.total=0；长模拟（24 条≈8500 字）session_commit 卡死约 20 分钟，需 ov-cancel-stuck-commit-tasks 取消
- 产品2.0 仓库根 D:\repository\产品2.0 的会话 peer 由 git origin 推导为 gitlab.zhi.com-zhi-unlimited-unlimited-product-fe-zhi2-web-admin-h5-g-unlimited，与旧 cursor 导入 wuxi-huishan-product 非同一 peer

<!-- MEMORY_FIELDS
{
  "category": "DSH插件",
  "name": "openviking_dsh_plugin",
  "source_extraction_id": "0fce62ecaca14fc299df067e13626c9a",
  "source_extraction_ids": [
    "1f52211a43ac4e03b5e620638ab5f4dc",
    "62f2a1b978c94e3f84a428c770798fa1"
  ],
  "version": 33,
  "memory_type": "entities"
}
-->