# dsh-mnemon-source-memory-spaces
dsh-mnemon-source-memory-spaces 是 dsh-mnemon 的 Memory Spaces 源包，管理记忆空间与 provider 注册。

## 文件常量
- contracts.js 定义：Memory Space registry 文件为 .dsh-memory-bodies.json，数据库文件为 mnemon.db，active 存储文件为 active，provider registry 文件为 memory-providers.json。
- Memory Space registry version 为 1；id 正则为 /^[a-zA-Z0-9][a-zA-Z0-9_-]*$/；name 最长 100 字符，description 最长 1000 字符。
- provider registry 写到 <effectiveDataDir>/state/memory-providers.json；PROVIDER_REGISTRY_VERSION 为 4，兼容读取 version 1/2/3。

## 目录结构
- lib 目录包含 adapter、client、contracts、definitions、index、native-cli、plugin、provider-sdk、space-identity、testing 等 js 与 d.ts 文件。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具",
  "name": "dsh_memory_spaces",
  "source_extraction_id": "20535b6200a04114be3dcd929f0bf30b",
  "version": 1,
  "memory_type": "entities"
}
-->