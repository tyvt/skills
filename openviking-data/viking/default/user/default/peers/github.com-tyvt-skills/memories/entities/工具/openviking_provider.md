# dsh-mnemon-provider-openviking
dsh-mnemon-provider-openviking 是 dsh-mnemon 接入 OpenViking 记忆后端的 provider 适配器。

## 配置字段
- endpoint（service 作用域，url）必填，默认 http://127.0.0.1:1933。
- targetUri（memory 作用域，text）必填，默认 viking://user/memories，须匹配 viking://user/.../memories 根路径，自动去掉尾部斜杠。
- apiKey（secret，service）、account（text，service）、discoveryUser（text，service，最长 200，须为安全用户 ID）均可选。
- user（text，memory）、actorPeerId（text，memory）可选，actorPeerId 默认 dsh。
- deletionMode 为 hard。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工具",
  "name": "openviking_provider",
  "source_extraction_id": "20535b6200a04114be3dcd929f0bf30b",
  "version": 1,
  "memory_type": "entities"
}
-->