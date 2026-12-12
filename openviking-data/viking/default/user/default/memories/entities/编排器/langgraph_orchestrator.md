# langgraph-orchestrator
DSH 本地 Python/LangGraph 编排器项目，相关模型池、工具、运行与计划审批事实分册保存。

## 基本事实
- 该项目经 dsh-orchestrator 插件的 orchestrate 工具调用，模型调用走本机 magpie 网关 127.0.0.1:3425；2026-12-11 op:list 网关为 `http://127.0.0.1:3425/v1`。
- 2026-11-29T07:52:05+08:00 复核 valid：文件存在、路径吻合、证据齐全、无矛盾，按现状一致。

## 分册索引
- 2026-11-12 实测与 2026-12-11 op:list 模型降级链见 `编排器模型池`。
- 工具能力、禁用范围与专用文本/审查工具说明见 `编排器工具集`。
- 运行模式、成本记录、2026-12-11 op:full 失败与远端 plan_review 兜底见 `编排器运行记录`。
- config.yaml 超时调优、plan_review 实现与 P0/P1/P2 改造见 `编排器计划审批`。


<!-- MEMORY_FIELDS
{
  "category": "编排器",
  "name": "langgraph_orchestrator",
  "source_extraction_id": "96b9c41f0ae749c7b4c05b320b17a242",
  "version": 12,
  "memory_type": "entities"
}
-->