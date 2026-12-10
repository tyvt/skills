
- 控制台因代码页问题中文乱码时，将可读 UTF-8 文本写入缓存文件，并用 UTF-8 文件工具读取，而不要依赖控制台渲染。
- shell 重定向破坏中文输出时，用 Python 显式以 UTF-8 写文件，而不要依赖重定向。
- 重定向输出文件含非 UTF-8 字节时，先用 `errors='ignore'` 读取以 salvage 可读内容，再重新生成干净的 UTF-8 dump。
- 子进程捕获输出有编码问题时，修正子进程解码参数后重跑该批次。
- 输出被截断且省略中间区间时，在定稿前应重读具体区间。
- 候选很多时，先生成紧凑可读 dump 与紧凑索引，补全被截断条目，再按项目、文件与显著符号核验关键证据。
- 记忆展示截断长行或候选内容时，将候选拆到独立文件并保留真实换行，分块读取缺失候选与区间。
- 本环境中 `read` 工具可能不可用；本地文件改走 `ops_inspect_local_file`。
- read 守卫标记无界读取时，使用显式 offset/limit 分页；守卫随后将文件视为已读完。
- grep/glob 工具的 `glob` 参数必须是模式数组，不能是裸字符串；调用被拒时先修正参数形态。
- 终端或记忆展示乱码/截断但 `select.json` 可用时，以 `select.json` 的 `content` 字段作为权威完整记忆文本，不要依赖展示片段。


<!-- MEMORY_FIELDS
{
  "user": "github.com-tyvt-skills",
  "topic": "audit_verification_tooling",
  "source_extraction_id": "100ab76a47d941e1ad8377ccebc25eab",
  "peer_id": "github.com-tyvt-skills",
  "version": 14,
  "memory_type": "preferences"
}
-->