# dsh-explore
dsh-explore 是只读探索外包技能，把找东西的探索派给只读子代理，主控只收 ≤30 行结论、带 offset/limit 局部读。

## 使用场景
- 未知根/未知层级代码定位（AGENTS.md P0-2：先列目录再 glob）；同类批量对象 ≥3 强制扇出；预估连续试错 ≥2 次（agent-guard·exploration 拦主会话第 3 次同 pattern）。
- 会话首次探索前未派只读子代理会被 explore-outsource 守卫拦截：按 P0-2 找东西的探索应先派 dsh-explore 只读子代理（未知根/跨模块/批量≥3 一律先派），主控直探的精确 read/pwsh 已豁免。

## 用法与约束
- Team Lead：`spawn_teammate`（context: fresh）派只读探索代理，prompt 模板为「只读探索任务，禁止任何写操作与命令执行类工具（read/grep/glob/pwsh 只读）；目标：<业务语义>；根目录：<具体绝对路径，不要全仓>；产出（≤30 行）：命中文件:行号＋每条一句话说明＋推荐下一步窄命令；找不到写「未命中＋已排除关键词」，不继续盲搜」。多对象并行用 workflow 或多个 teammate，主控不串行。
- 编排器（无 Team）：`orchestrate {op:"full"}`，request 写明只检索定位并返回 file:line 与摘要、不修改文件。
- 子代理产出必须 ≤30 行（超长即新一轮上下文污染）；主会话拿到行号后局部读、不再整读（agent-guard·exploration 规则1 拦 >300 行整读）；探索规则对子代理会话（header.parentSession 存在）整体豁免，代理内可放开试错。

<!-- MEMORY_FIELDS
{
  "category": "skill",
  "name": "dsh_explore",
  "source_extraction_id": "61d5fd35df5f477e937e8478f5b5b75a",
  "version": 1,
  "memory_type": "entities"
}
-->