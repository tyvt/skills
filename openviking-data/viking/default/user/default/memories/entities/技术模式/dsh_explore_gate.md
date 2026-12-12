# dsh-explore 探索门禁
本工作区按 AGENTS.md P0-2 规则，找东西的探索必须先派 dsh-explore 只读子代理，主控只收局部结论，避免全仓扫描污染上下文。

## 触发条件
- 未知根/未知层级的目录定位、跨模块检索、同类批量对象 ≥3、预估连续试错 ≥2 次，一律先派只读子代理。
- 已知路径的精确 read/pwsh 局部读取属豁免，可由主控直接执行。

## 派发方式
- Team Lead 场景用 spawn_teammate（context: fresh），prompt 写明业务语义目标、具体绝对根目录、产出 ≤30 行（文件:行号 + 一句话说明 + 推荐下一步窄命令）；未命中要写已排除关键词，不盲搜。
- 无 Team 的编排器场景用 orchestrate {op:"full"}，request 写明只检索定位返回文件:行号与摘要、不修改文件。
- 子代理会话（header.parentSession 存在）整体豁免 agent-guard exploration 规则，可放开试错。

## 主控收尾与门禁
- 拿到行号后用带 offset/limit 的局部 read，不再整读（>300 行会被 agent-guard 拦截）。
- agent-guard 拒绝指向工作区根的 glob，以及裸 -Recurse/-r/-s 的 pwsh 全树列举；路径须先缩到具体子目录。

<!-- MEMORY_FIELDS
{
  "category": "技术模式",
  "name": "dsh_explore_gate",
  "source_extraction_id": "7ca188d781974f75b5c6f4ab873dd283",
  "version": 1,
  "memory_type": "entities"
}
-->