# DSH 交接链规则
交接链（chain_id 与 hop 递进）的规则以当前 AGENTS.md 为准，旧交接文档中的过时配置和跨会话状态都不继承。

## 时限配置
- 当前 AGENTS.md 规定不设最大跳数、禁带 maxHops；交接文档写 `maxHops=10`（如 story1473-remove-agreement-default 第 37 行）属过时配置，已判定以当前规则为准，后续排下一跳的 schedule prompt 不带 maxHops。

## 跨会话状态
- 后台 job 不跨会话继承：交接文档记录的 `bash-ae09941c78474297` 属 hop2 会话，新会话 `job_list` 查不到，无需 kill，确认无遗留即可。

<!-- MEMORY_FIELDS
{
  "category": "工作流",
  "name": "DSH交接链规则",
  "source_extraction_id": "13ff7145fd5b406a80286831d3949d85",
  "version": 1,
  "memory_type": "entities"
}
-->