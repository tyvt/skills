# DSH provider registry 加载逻辑
位于 dsh-mnemon-source-memory-spaces 的 lib/index.js，负责从持久化文件恢复 provider 服务、记忆空间连接与断开配置。

## 文件与入口
- 文件路径为 `C:/Users/Administrator/.dsh/profiles/web/node_modules/dsh-mnemon-source-memory-spaces/lib/index.js`。
- 仅在 `this.persistent` 为真且 providerRegistryPath 存在时读取 JSON，解析异常会被静默忽略。

## Provider 服务恢复
- provider registry 只接受 version 为 3 或 PROVIDER_REGISTRY_VERSION，且 `services` 是非 null 对象。
- 遍历 `services` 时要求 providerId 通过 storedProviderId 校验且 settings 是对象，并跳过 catalog 中的 native provider。
- catalog 内 provider 用 `normalizeService` 规整 settings，其余用 `storedProviderConnection` 构造连接；`serviceEnabled` 默认 true，除非 `parsed.enabled[providerId] === true`。

## 记忆空间恢复
- 解析 `bodies` 支持 version 1、2、3 或 PROVIDER_REGISTRY_VERSION，旧版本会标记 migratedProviderRegistry。
- body 过滤条件包括 providerId 通过 storedProviderId、非 native、id 匹配 MEMORY_SPACE_ID_PATTERN，且不与已有 spaces id 重复。
- body 字段包括 id、name、description、active、providerId、externalId、metadataSource、connection、createdAt、updatedAt；name 缺省为 id，description 受长度限制。
- externalId 仅保留非空 trim 字符串，metadataSource 仅接受 provider、manual、ai，connection 兼容 `body.connection ?? body.openViking`。

## 规整与后续加载
- catalog provider 会执行 normalizePlacementDecision，按版本拆分 service/memory，并在需要时补齐 serviceEnabled 后 normalize provider catalog。
- 同一段代码还会在 persistent 且 disconnectsPath 存在时读取 disconnects JSON，要求 version 为 DISCONNECTS_VERSION 且 providers 是非 null 对象。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "代码模块",
  "name": "provider_registry_loader",
  "source_extraction_id": "99e21afa074d48278176ab9c31d69c35",
  "version": 1,
  "memory_type": "entities"
}
-->