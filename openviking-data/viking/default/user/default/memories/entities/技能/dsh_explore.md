# dsh-explore
dsh-explore 把未知代码库和大范围定位探索外包给只读子代理，让主会话只收浓缩结论。

## 何时用
- 未知根或未知层级的代码定位，先列目录再 glob。
- 同类批量对象检索达到 3 个及以上时强制扇出。
- 预估连续试错至少 2 次的查找；agent-guard·exploration 会拦主会话第 3 次同 pattern。

## 用法
- Team Lead 场景用 `spawn_teammate`（context: fresh）派只读探索代理，禁止写操作与命令执行类工具，只允许 read/grep/glob/pwsh 只读。
- prompt 要写清目标业务语义、具体绝对根目录（不要全仓）、产出不超过 30 行：命中文件:行号 + 每条一句话说明 + 推荐下一步窄命令。
- 找不到就写「未命中+已排除的关键词」，不要继续盲搜；多对象用 workflow 或多个 teammate 并行，主控不串行。
- 收到结论后主会话只做带 offset/limit 的局部 read；编排器场景用 `orchestrate {op:"full"}`，request 写明只检索定位且不修改文件。

## 约束
- 子代理产出必须不超过 30 行，超长结论本身就是新一轮上下文污染。
- 主会话拿到行号后不要整读，agent-guard·exploration 规则会拦超过 300 行的整读。
- 子代理会话存在 header.parentSession 时整体豁免 exploration 规则，代理内可放开试错。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "dsh_explore",
  "source_extraction_id": "8917a184fdeb4e7cb4b0a96283f4c44c",
  "version": 1,
  "memory_type": "entities"
}
-->