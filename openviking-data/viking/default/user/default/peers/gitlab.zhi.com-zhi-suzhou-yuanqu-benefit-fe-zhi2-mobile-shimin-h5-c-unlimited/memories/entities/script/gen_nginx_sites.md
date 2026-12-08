# gen_nginx_sites.ps1
`gen_nginx_sites.ps1` is a PowerShell script used to generate nginx site conf files for local deployment environments.

## Location
- Script path: `D:\repository\skills\deploy-env\gen_nginx_sites.ps1`.

## Generation Rules
- The script reads rows with `Status`, `Project`, `Env`, `Gateway`, and `Dist` fields.
- It skips rows whose `Status` is not `enabled`.
- It skips enabled rows with an empty `Gateway`.
- It uses the portal API template when `Project` is `portal` and the FDC API template otherwise.
- It has a special `/api/v2.0` rewrite rule for `suzhufang-g` in `local`.
- It writes generated conf files as UTF-8 without BOM to avoid nginx unknown-directive errors.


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