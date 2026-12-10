# gen nginx sites.ps1（实体记录）


# gen_nginx_sites.ps1
从部署注册表为每个项目/环境生成 nginx 站点片段的 PowerShell 脚本。

## 用途
- 从 D:\repository\skills\deploy-env\registry.sqlite 读取 env_registry，并为每个启用的项目/环境写入一个 .conf 文件到 D:\nginx\conf\env-sites。
- 跳过 status 不是 enabled 的行，以及后端网关为空的行。
- 仅对项目 portal 使用 portal API 代理模板；其他所有项目使用 fdc 模板。

## 要求
- 必须使用 PowerShell 7（pwsh）运行，位于 C:/Program Files/PowerShell/7/pwsh.exe，版本 7.6.9。
- PowerShell 5.1 会把无 BOM 的 UTF-8 文件按 GBK 读取，导致中文注释乱码并破坏 here-string，从而引发解析错误。
- 生成的 conf 文件名为 <project>-<env>.conf，并在重新生成前删除旧的 *.conf 文件。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-v3-szfc-mgmt-be",
  "category": "tool",
  "name": "gen_nginx_sites",
  "source_extraction_id": "752720d57d624a019a1b2f92abcf25ba",
  "version": 1,
  "memory_type": "entities"
}
-->