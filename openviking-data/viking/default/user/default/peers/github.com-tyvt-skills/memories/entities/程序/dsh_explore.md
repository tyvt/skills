# dsh-explore 探索外包
dsh-explore 是 DSH 的只读探索技能，把定位类搜索外包给子代理，避免主控上下文污染。

## 触发条件
- 未知根/未知层级的代码定位（AGENTS.md P0-2：先列目录再 glob）。
- 同类批量对象≥3 的检索（强制扇出），以及预估连续试错≥2 次的查找。
- 本会话首次探索前必须先派只读子代理；对已知精确路径的 read/pwsh 直探属豁免。

## 用法
- Team Lead 场景：spawn_teammate（context: fresh），prompt 写明目标业务语义、具体根目录、产出≤30 行（命中文件:行号 + 一句说明 + 推荐下一步窄命令），找不到写「未命中+已排除关键词」。
- 多对象并行用 workflow 或多个 teammate 同时派发，主控不串行。
- 编排器场景用 orchestrate {op:"full"}，request 写明只检索定位、返回文件:行号与摘要、不修改文件。

## 约束
- 子代理产出必须≤30 行，超长结论本身即新一轮上下文污染。
- 主控拿到行号后带 offset/limit 局部读，不再整读（agent-guard 拦 >300 行整读、第 3 次同 pattern）。
- agent-guard·exploration 对子代理会话（header.parentSession 存在）整体豁免，代理内可放开试错。
- 基础目录 C:\Users\Administrator\.，相对路径按此解析；引用的资源按需加载。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "程序",
  "name": "dsh_explore",
  "source_extraction_id": "0bad2199b0ec4563a3183922addfb23a",
  "version": 1,
  "memory_type": "entities"
}
-->