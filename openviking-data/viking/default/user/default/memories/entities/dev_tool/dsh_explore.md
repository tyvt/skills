# dsh-explore（实体记录）
dsh-explore 是只读代码探索技能，把未知根和批量检索外包给子代理，返回文件:行号命中且不修改文件。

## 描述
- 于 2026-11-13 在提交 5ff47355 中加入，位于技能仓库 dsh-explore/，用于把主控探索步骤外包给只读子代理，结论不超过 30 行。
- 与 agent-guard exploration drift 拦截（M1）和 AGENTS.md 探索纪律更新共同组成探索规范；未知根处理先用 pwsh 列目录，再用 glob。

## 使用场景
- 用于未知根或未知目录层级；AGENTS.md P0-2 要求先列目录再 glob。
- 用于三个或更多同类对象的批量检索，必须扇出。
- 用于预计至少两次试错才能找到目标的检索；agent-guard exploration 会拦截主会话第三次同 pattern 尝试。
- 派发多个对象时优先使用并行 workflow 或多个 teammate，而不是主控串行处理。

## 使用方式
- 基准目录是 C:\Users\Administrator\.；相对路径需先解析，例如 dsh\skills\dsh-explore，并按需加载引用资源。
- Team Lead 场景使用 spawn_teammate(context: fresh) 派只读代理，只允许 read/grep/glob/pwsh 只读，不得写文件或执行命令类工具。
- 子代理 prompt 必须写明业务目标、非整仓的绝对根目录和最多 30 行输出。
- 要求输出文件:行号命中、每条一句话说明、推荐的下一步窄命令；未命中则写“未命中+已排除的关键词”并停止盲搜。
- 无 Team 的编排器场景使用 orchestrate {op: "full"} 定位，只返回文件:行号和摘要，不修改文件。

## 约束
- 子代理结论限制为 30 行，因为更长结果会成为新一轮上下文污染。
- 收到行号后主控使用 offset/limit 局部读取；agent-guard exploration 会拦截超过 300 行的整读。
- 带 header.parentSession 的子代理会话整体豁免 agent-guard exploration 规则，可在代理内自由试错。
- 2026-12-11 [explore-outsource]：会话首次探索前必须先派只读子代理，未知根/跨模块/批量≥3 一律先派；主控只收 ≤30 行结论并用 offset/limit 局部读；确需主控直探的精确 read/pwsh 已豁免，已派子代理则忽略本条。

<!-- MEMORY_FIELDS
{
  "category": "dev_tool",
  "name": "dsh_explore",
  "source_extraction_id": "6805e8433bd9465ba0cc780b1c37aa8e",
  "version": 5,
  "source_extraction_ids": [
    "39ba59233ebd4327ab9d0b4f3e677380",
    "42e1814582e74a54ae10bac5d841d934"
  ],
  "memory_type": "entities"
}
-->