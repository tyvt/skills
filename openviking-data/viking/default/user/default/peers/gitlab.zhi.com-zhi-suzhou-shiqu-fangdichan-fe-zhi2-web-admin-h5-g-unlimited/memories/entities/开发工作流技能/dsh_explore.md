# dsh-explore（实体记录）
dsh-explore 是 DSH 的只读探索外包技能，用于把未知根、跨模块或批量查找从主控会话外包给只读子代理。

## 适用场景
- 未知根或未知层级的代码定位，按 AGENTS.md P0-2 先列目录再 glob。
- 同类批量对象达到3个及以上的检索，强制扇出。
- 预估需要连续试错至少2次的查找，避免主会话第三次同 pattern 被 agent-guard 拦截。

## 使用方式
- 基础目录为 `C:/Users/Administrator/.dsh/skills/dsh-explore`，技能内相对路径按该目录解析，引用资源按需加载。
- Team Lead 场景用 `spawn_teammate`（context: fresh）派只读探索代理，prompt 写明禁止写操作和命令执行类工具，只允许 read/grep/glob/pwsh 只读。
- 子代理 prompt 写明业务语义目标、具体绝对根目录、≤30行产出格式：命中文件:行号+一句话说明+推荐下一步窄命令；未命中写“未命中+已排除的关键词”，不要继续盲搜。
- 多对象用 `workflow` 或多个 teammate 并行派发，主控不串行；收到结论后主会话用带 offset/limit 的局部 read。
- 无 Team 的编排器场景用 `orchestrate {op:"full"}`，request 写明只检索定位并返回文件:行号与摘要，不修改文件。

## 约束
- 子代理结论必须≤30行，避免造成新一轮上下文污染。
- 主会话拿到行号后只做局部读，不再整读；agent-guard·exploration 会拦截超过300行的整读。
- agent-guard 的 exploration 规则对子代理会话整体豁免，子代理内可放开试错。
- 精确 read/pwsh 的已知绝对路径属于主控直探豁免，已派子代理则忽略探索外包提醒。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "开发工作流技能",
  "name": "dsh_explore",
  "source_extraction_id": "9d07583a32bf40a9bdd563eef2987661",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "开发工作流技能",
  "name": "dsh_explore",
  "source_extraction_id": "9d07583a32bf40a9bdd563eef2987661",
  "version": 1,
  "memory_type": "entities"
}
-->