# dsh-mnemon
dsh-mnemon 是安装在 DSH Web 中的记忆系统框架，通过各类 provider 适配器对接不同记忆后端；已通过 dsh-mnemon-provider-openviking 适配器接入 OpenViking。

## 安装状态
- 已安装在 C:\Users\Administrator\.dsh\profiles\web\node_modules\dsh-mnemon。
- 在 DSH Mnemon 页面 Plugins 下启用并配置服务，可查看同步的 Memory Spaces。
- OpenViking Provider：endpoint `http://127.0.0.1:1933`、account `default`、空间 `viking://user/default/memories`，active=true，状态 healthy（1/1）；实施中移除了 discoveryUser=default（需 user API key），本机 dev 模式空 apiKey 可用。

## 已安装组件
- 核心包：dsh-mnemon。
- provider：byterover、hindsight、holographic、honcho、mem0、mnemon-native、openviking、retaindb、supermemory。
- source：documents、memory-spaces、runtime、skills。
- strategy：auto-capture、default-three-tier、general、light-context、scoped。

## 存储与配置
- storageDirectory 支持四种 storageScope：global（全局根，默认 ~/.mnemon，可用 MNEMON_DATA_DIR 覆盖）、custom（config.dataDir）、workspace（工作区/.mnemon）、workspaces（dataDir/workspaces/<workspaceStorageId>）。
- memoryGenerationOptions 传入 storageScope、workspaceId（来自 agent.session.header.cwd）、sessionId、agentId；strategyFallback 固定为 sole-strategy。
- writeEnabled=false 时 sourceCapabilities 过滤掉 write、archive、link、forget、maintain、import 能力。
- excludedWorkspaces 可禁用某工作区的记忆参与，提示移除该工作区即可恢复，已有数据保留。

## 本地数据与备份
- 本地根 `C:/Users/Administrator/.mnemon/`；未观察到 native memory spaces 数据库/目录。
- Runtime 热记忆：`.mnemon/runtime/MEMORY.md`、`.mnemon/runtime/USER.md`、`.mnemon/runtime/memories.json`（当前空/极小，容量满自动归档到 Memory Spaces）；Skills 市场缓存：`.mnemon/skills/market/cache/official.json`（可重新拉取）。
- Documents 项目档案：`.mnemon/documents/index.json` + `.mnemon/documents/active/*.md`（当前 8 个）；由 agent 显式用工具写入，是项目级长期知识档案（结论/方案/复盘），靠 `document_search` 按需检索、跨会话复用，不每轮自动注入。
- Memory Spaces 连接：`.mnemon/state/memory-providers.json`；备份价值上 Documents 是四类中唯一不能自动重建、无自动镜像/备份机制者，最该备份，缓存可重拉、热记忆会归档、连接配置可按步骤重配。
- 长期洞察不在本地：经 Provider 写到 OpenViking `viking://user/default/memories`，本地不再另存同类长期记忆；OpenViking 有长程记忆（`preferences/entities/events` 自动抽取、每轮开头注入）、`resources/` 资料库与 `skills/` 技能包，没有 Documents 同类物，两者内容不重叠。

<!-- MEMORY_FIELDS
{
  "category": "工具",
  "name": "dsh_mnemon",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "5046360d0bf74e72945f71014d66b08b",
  "version": 3,
  "memory_type": "entities"
}
-->