# dsh-mnemon
dsh-mnemon 是 DSH 的记忆中间件/插件集合，提供 Memory Spaces 源、策略、OpenViking 等 provider 以及查看与操作记忆的客户端工具。

## 发现与文件
- 2026-12-11 在 C:\Users\Administrator\.dsh\profiles\web\node_modules\dsh-mnemon\lib\client.js 发现客户端注册 /dsh-mnemon-view 与 /dsh-mnemon-view-settings，并定义 viewRoute、viewAction、memory_bodies、recall、related、status、document_search、document_create、document_manage、runtime_memory、remember、link、forget 等工具。
- 同目录 lib 列出 bundle.js、client.js、compaction.js、contracts.js、core.js、definitions-B9dAVvpe.js、extension-sdk.js、index.js、runtime--TKF9MFu.js、snapshot-compaction-FlcQ1B96.js、starter-resolution-Dkqm9XEX.js、starter.js、strategy-configuration-nfOUnbKU.js、testing.js。
- 2026-12-11 C:\Users\Administrator\.mnemon 下有 documents、runtime、skills 三个目录。
- dsh-mnemon-source-memory-spaces 的 contracts 定义 MEMORY_PROVIDER_REGISTRY_FILE 为 "memory-providers.json"；index.js 把 provider registry 放在 effectiveDataDir()/state/memory-providers.json，disconnects 放在 effectiveDataDir()/state/memory-provider-disconnects.json。
- index.js 的 createRunner 用 findMnemonCommand() ?? config.cliPath ?? "mnemon" 解析命令，全局参数以 ["--data-dir", effectiveDataDir()] 开头并可追加 --store；persistedStore 从 active store 文件读取 store id，不符合 MEMORY_SPACE_ID_PATTERN 时回退 "default"。

## 配置
- 2026-12-11 cordis.patch.yml 的 dsh-mnemon/bundle 中，dsh-mnemon 配置为 routingGuidance true、lifecycleEnabled true、recallMode guided、writebackMode guided、idleReviewMs 30000、tabEnabled true、writeEnabled true、remoteAccess read-only、timeoutMs 10000、defaultRecallLimit 10；bundle 的 disabled 表达式按核心插件 disabled 计算。
- 同一配置中 embedding.enabled 为 false，endpoint 为 http://localhost:11434，model 为 nomic-embed-text；recallQuality.policy 为 strict-v1，lowScoreThreshold 0.25、highScoreThreshold 0.6、candidateMultiplier 3、maxMediumResults 4、maxRankedResults 4、maxUnknownResults 2。
- 同一 bundle 的 memory-spaces 源包含 runtime、documents、memory-spaces、skills；memory-spaces providers 为 mnemon-native、openviking、honcho、mem0、hindsight、holographic、retaindb、byterover、supermemory。
- 同一 bundle 列出 mnemon 策略 default-three-tier、general、auto-capture、light-context、scoped；其中 general、auto-capture、light-context、scoped 均 disabled true。
- processEnvironment 仅在 embedding.enabled 时设置 MNEMON_EMBED_ENDPOINT、MNEMON_EMBED_MODEL、MNEMON_EMBED_API_KEY 与非 auto 时的 MNEMON_EMBED_PROTOCOL；launch 在 database 不存在时抛 no-database 错误，按 config.timeoutMs 控制超时并支持 signal 与 maxOutputBytes。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "程序",
  "name": "dsh_mnemon",
  "source_extraction_id": "e179fda3b8994ea59e7fd3b6f0d8c621",
  "version": 1,
  "memory_type": "entities"
}
-->