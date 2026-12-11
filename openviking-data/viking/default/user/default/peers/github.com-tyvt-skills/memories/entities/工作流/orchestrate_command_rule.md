# 本地命令编排规则
这是 github.com-tyvt-skills 会话中执行本地命令、构建和文件检索时的编排约束。

## 触发条件
- 在 `D:/plan/skills` 等全仓或大目录内按模式检索时，必须由 orchestrate 编排器执行，禁止宿主直跑。
- 需要真实执行 pwsh、Select-String、rg、构建、命令或本地文件检索时，使用 `orchestrate {op:"full", request:"..."}`。

## 执行方式
- `op:"full"` 会真实生成命令、安全校验、运行 pwsh，并回传 exit/stdout/stderr。
- `op:"tool"` 只做纯文本加工，不会执行 pwsh。
- 该规则为全局强制规则；遇到编排器门禁时不得改用宿主直跑绕过。

## 例外
- 确需直跑窄命令时，先缩小到单文件或单模块。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工作流",
  "name": "orchestrate_command_rule",
  "source_extraction_id": "bbd8107f31c745c1bbf7f806affa2bdf",
  "version": 1,
  "memory_type": "entities"
}
-->