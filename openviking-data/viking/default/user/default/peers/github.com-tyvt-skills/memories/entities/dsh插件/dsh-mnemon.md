# dsh-mnemon
DSH 的分层上下文插件，包含 Runtime 热记忆、Documents、Memory Spaces 与 Skills；本会话中确认其 Memory Spaces 可接入 OpenViking。

## 描述
- 通过 `dsh-mnemon-provider-openviking` 将“记忆空间”后端接到 OpenViking 的 `viking://user/default/memories`
- 会话中出现 `mnemon_*` 工具即表示 dsh-mnemon 已加载
- Starter 随附九个 provider 包，外部服务仍需显式配置后启用；不捆绑外部后端服务或 CLI

## 与 OpenViking 协同
- @openviking/dsh-memory-plugin 负责会话镜像、自动 commit、profile 注入与语义召回；已在 cordis.patch.yml 启用 endpoint `http://127.0.0.1:1933`、toolSurface "off"
- dsh-mnemon 的 Runtime/Documents 仍在本地热层，只有 Memory Spaces 走 OpenViking
- 建议避免两边都自动写同一类长期记忆：让 Mnemon 只承接明确要沉淀的 insight/decision/preference

## 配置要点
- WebUI 路径：插件 → DSH Mnemon → 记忆空间 → 记忆 Provider；OpenViking 服务字段 `endpoint`、`apiKey`、`account`、可选 `discoveryUser`
- 保存后“重新发现”挂载 `viking://user/default/memories` 并激活；实例字段 `targetUri`/`user`/`actorPeerId`
- Secret 保存在 `<storageRoot>/state/memory-providers.json`，权限 0600，WebUI 只显示掩码

## OpenViking 适配器限制
- 只写文本 Markdown（`.md`），不上传图片/附件，不发送 `content_base64`
- `keyword` 检索走 `POST /api/v1/search/grep`，字面匹配；写入为 create + wait + readback 校验

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "DSH插件",
  "name": "dsh-mnemon",
  "source_extraction_id": "0c116b3f80f3415d8b876cb3e8c8f002",
  "version": 1,
  "memory_type": "entities"
}
-->