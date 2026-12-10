# dsh-explore（实体记录）
dsh-explore 是“探索外包”技能，要求未知根或批量检索先派只读子代理定位，主控只收短结论后做局部读取，避免上下文污染。

## 资源与用途
- 基础目录：`C:\Users\Administrator\.`
- 技能相对路径：`dsh\skills\dsh-explore`；相对路径需先按基础目录解析再使用。
- 引用的资源只按需加载。

## 使用时机
- 未知根/未知层级的代码定位（AGENTS.md P0-2：先列目录再 glob）。
- 同类批量对象 ≥3 的检索，强制扇出。
- 预估要连续试错 ≥2 次的查找（agent-guard·exploration 会拦主会话第 3 次同 pattern）。

## 用法
- Team Lead 场景：`spawn_teammate`（context: fresh）派只读探索代理，prompt 写明只读目标、具体绝对根目录、≤30 行产出（命中文件:行号+一句话说明+下一步窄命令），找不到就写未命中与已排除关键词。
- 多对象并行：用 `workflow` 或多个 teammate 同时派发，主控不串行。
- 编排器场景（无 Team）：用 `orchestrate {op:"full"}`，request 写明只检索定位并返回文件:行号与摘要、不修改文件。

## 约束
- 子代理产出必须 ≤30 行，超长结论会造成新一轮上下文污染。
- 主会话拿到行号后用带 offset/limit 的局部读，不再整读（agent-guard exploration 规则1 拦 >300 行整读）。
- agent-guard 的 exploration 规则对子代理会话（header.parentSession 存在）整体豁免，代理内可放开试错。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技能",
  "name": "dsh_explore",
  "source_extraction_id": "936cfa3924d2496ea3481f1876c64406",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技能",
  "name": "dsh_explore",
  "source_extraction_id": "936cfa3924d2496ea3481f1876c64406",
  "version": 1,
  "memory_type": "entities"
}
-->