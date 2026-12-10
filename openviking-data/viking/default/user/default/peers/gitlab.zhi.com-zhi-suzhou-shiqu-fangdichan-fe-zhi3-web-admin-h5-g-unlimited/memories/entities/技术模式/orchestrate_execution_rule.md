# orchestrate 编排器执行规则
调用编排器执行真实命令、构建或本地文件检索时必须用 op:"full"；op:"tool" 只做纯文本加工，不会执行 pwsh。

## 模式区别
- op:"full" 会依次执行 generate_command→security_guard→_run_pwsh，真实运行命令并回传 exit/stdout/stderr；构建、命令、读盘、全仓检索都必须走它。
- op:"tool" 只做纯文本加工，模型只会回复"我没有执行能力"；不要用它跑构建、命令或读盘。

## 强制约束
- 该规则全局强制；宿主直跑被 orchestrator-gate 禁止，例如 grep path=deploy 会返回 ORCHESTRATION_REQUIRED。
- 全仓或大目录检索改用 orchestrate {op:"full", request:"在全仓/大目录内检索该模式并返回命中文件与行号"}。
- 确需直跑窄命令时，先缩小到单文件或单模块。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "技术模式",
  "name": "orchestrate_execution_rule",
  "source_extraction_id": "39db1634651d43259d7b4d86a8f08a61",
  "version": 1,
  "memory_type": "entities"
}
-->