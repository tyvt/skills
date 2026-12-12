# tyvt_skills 仓库
位于 D:\repository\skills 的 DSH 技能仓库，README 按用途分组收录多个 skill 及其它目录。

## Token 与成本治理
- dsh-token-policy：DSH 会话 token 与编排器路由阈值细则。
- agent-cost-hygiene：会话 token/成本卫生（读文件、反空转、构建止损）。
- token-frugal：会话 token 用量审计（按未命中/工作流根因）。
- token-optimizer：token/成本降本清单。
- vite-build-profiler：打包慢/包大时先出可视化报告定位真凶。

## 前端交付与工具
- web-deploy：前端本地交付，禁 dev server，构建后用 nginx UI 部署。
- deploy-env：多环境本地端口/网关代理查询，命令 `query_env.py <project> <env>`，端口=port_base+env_index。
- deploy-dashboard-audit：部署看板强制合规审计（缺 conf／网关槽位错配／凭据缺失／网关不通；退出码即门禁）。
- captcha-recognizer：图片验证码 OCR（算术/文本型），用于自动化登录。
- tool-call-hygiene：工具调用失败自愈手册 + 失败率审计。

## 协作与记忆
- zentao-analyzer：禅道 Bug/任务分析与回写、批量查询、周报。
- openviking-autostart：OpenViking 服务不可用时检测并拉起本机服务。

## 其它目录
- dsh/：DSH harness 的 cordis 插件集合（agent-guard、cost-meter、mcp-gateway、orchestrator、orchestrator-gate、plan-gate、token-guard、token-models 等），详见各插件 README.md / DESIGN.md。
- controller-bench/：controller 评测基准（非 skill，含运行/打分脚本）；cursor-model-routing/：Cursor 模型分流测试集与实测矩阵。
- skill-ab-bench/：skill A/B 评测基准目录（非 skill），详见 skill-ab-bench 实体。
- 插件型 skill（无本地 SKILL.md，不纳入本地 skill 范围）：diagnose-windows-sandbox-acl、openviking-memory、openviking-rule-search、openviking-skills、ov-experience-memory、ov-memory-doctor。
- scripts/：OpenViking 记忆快照同步等仓库级脚本。
- openviking-memory/：OpenViking 记忆库文件级快照备份（git 内，随 git 同步，换机拉取即可用/恢复）；openviking-data/：OpenViking data 全量异地备份（含 memories/peers/sessions/skills/resources + vectordb），scripts/snapshot-openviking-data.mjs 每日同步 `--commit --push`，恢复时复制回 `~/.openviking/data/` 并重启服务。
- memory-migration-archive/：历史迁移归档；data/：本地数据。


<!-- MEMORY_FIELDS
{
  "category": "技能仓库",
  "name": "tyvt_skills",
  "source_extraction_id": "fb91e54934624118b403f859f03323a0",
  "peer_id": "github.com-tyvt-skills",
  "version": 4,
  "memory_type": "entities"
}
-->