# ov-memory-doctor 技能
用于排查 OpenViking 上下文集成故障的 DSH 技能，也称 OpenViking Context Doctor。

## 定位与命令
- 支持 Claude Code、Codex、Cursor、TRAE、TRAE CN、ZCode、Antigravity、Kimi Code、CodeBuddy Code、Qoder CLI、GitHub Copilot、OpenCode、pi、DeepSeek Harness 等宿主的集成排障。
- 资源基址为 C:\Users\Administrator\.；技能路径 dsh\profiles\web\node_modules\@openviking\dsh-memory-plugin\skills\ov-memory-doctor 按此解析，引用资源按需加载。
- 主命令为 node <技能目录>/../scripts/ov-memory-doctor.mjs；Cursor 使用 ~/.openviking/agent-integrations/cursor/scripts/ov-memory-doctor.mjs。

## 三类故障
- Install：宿主加载的插件、installer 写入的 hooks/MCP server、运行时与技能；出错时无运行且无任何日志。
- Configuration：~/.openviking/ovcli.conf、~/.openviking/ov.conf 与 OPENVIKING_* 环境变量按 env→ovcli.conf→ov.conf→defaults 解析；畸形文件被当作无配置并静默回退到 http://127.0.0.1:1933 且无 key（Claude Code 会禁用自身），游离环境变量会静默覆盖文件。
- Connection：自托管服务 /health 即使 key 错误也返回 200，可能看似可达但真实请求全部 401；OpenViking Cloud 网关会鉴权 /health 与 /ready，无 key 时返回 401 且无法说明 url 问题。

## 服务器健康探测
- 解析出的 url 为 loopback 时增加 Server health 段：端口监听、ov.conf 中导致服务器拒启的 plugin-only key，以及 GET /ready 的分系统判定。
- 远程服务器只探测 /ready；其余服务器侧检查由 openviking-server doctor 在服务器 Python 环境执行。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技能",
  "name": "ov_memory_doctor",
  "source_extraction_id": "f45e22853eca47dab03769d254ecb85c",
  "version": 1,
  "memory_type": "entities"
}
-->