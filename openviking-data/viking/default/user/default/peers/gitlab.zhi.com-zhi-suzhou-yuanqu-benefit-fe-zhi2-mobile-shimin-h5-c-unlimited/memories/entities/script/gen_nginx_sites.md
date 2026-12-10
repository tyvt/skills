# gen nginx sites.ps1（实体记录）


# gen_nginx_sites.ps1
`gen_nginx_sites.ps1` 是一个 PowerShell 脚本，用于为本地部署环境生成 nginx 站点 conf 文件。

## 位置
- 脚本路径：`D:\repository\skills\deploy-env\gen_nginx_sites.ps1`。

## 生成规则
- 脚本读取带有 `Status`、`Project`、`Env`、`Gateway` 和 `Dist` 字段的行。
- 跳过 `Status` 不为 `enabled` 的行。
- 跳过 `Gateway` 为空的已启用行。
- `Project` 为 `portal` 时使用门户 API 模板，否则使用 FDC API 模板。
- 对 `local` 中的 `suzhufang-g` 有特殊的 `/api/v2.0` 重写规则。
- 生成的 conf 文件以无 BOM 的 UTF-8 写出，避免 nginx unknown-directive 错误。

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "script",
  "name": "gen_nginx_sites",
  "source_extraction_id": "39f605a4a5524764a3c5beb7abd0b292",
  "version": 1,
  "memory_type": "entities"
}
-->