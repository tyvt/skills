# dsh-mcp-gateway bundle（记录）
DSH MCP gateway bundle，提供 dsh web 启动时使用的 mcp-gateway `servers:` 映射。

## 描述
- 提供启动 dsh web 时加载的 gateway server 配置（dbx、context-mode，以及新增的 openviking）。
- 用于启动 gateway server 的 Node 可执行文件：`D:\nvm\nodejs\node.exe`。

## 部署陷阱
- `~/.dsh/mcp-gateway` 是指向仓库 `D:\repository\skills\dsh\mcp-gateway` 的 **symlink**（重新安装时的真实来源）。
- Profile 声明 `dsh-mcp-gateway: file:../../mcp-gateway`；pnpm 会将这个 `file:` 依赖 **物理复制**（而非 symlink）到 `node_modules/dsh-mcp-gateway`。
- **启动时**使用的副本是 `node_modules/dsh-mcp-gateway/cordis.patch.yml`，而不是 `~/.dsh/mcp-gateway` 的 symlink/仓库副本。
- 对 gateway 配置的修改必须作用于 `node_modules` 副本才会生效；同时保持 repo/symlink 副本同步，以便未来重新安装。

## 验证
- 配置有效性通过 `dsh --dump-config` 检查（会解析完整的组合树）；本地未安装 js-yaml。
- 组合/启动树必须显示 `openviking` server 和 `toolSurface: 'off'`，以确认 S2/S3 已进入启动副本。

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_project",
  "name": "dsh_mcp_gateway",
  "source_extraction_id": "15de70ca8ec14abd94bd32573a139cd0",
  "version": 1,
  "memory_type": "entities"
}
-->

<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "software_project",
  "name": "dsh_mcp_gateway",
  "source_extraction_id": "15de70ca8ec14abd94bd32573a139cd0",
  "version": 1,
  "memory_type": "entities"
}
-->