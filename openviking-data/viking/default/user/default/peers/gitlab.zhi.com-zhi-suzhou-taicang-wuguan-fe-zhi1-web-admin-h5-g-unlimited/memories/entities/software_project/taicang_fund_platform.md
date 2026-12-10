# Taicang Housing Maintenance Fund Management Platform（记录）
The Taicang city housing maintenance fund management platform is an H5 web admin frontend whose Chinese name is 太仓市维修资金管理服务平台.

## Identity
- Local repository path: D:/repository/太仓G
- Remote dev target host: unlimited.g.h5.admin.web.v1.wuguan.taicang.suzhou.dev.zhi.com
- Login page title: 太仓市维修资金管理服务平台

## Local Testing Setup
- A proxy on 127.0.0.1:8899 serves the remote version; login there reproduced the menu issue.
- A proxy on 127.0.0.1:8900 serves the local build from D:/repository/太仓G/dist.
- The 8900 proxy forwards known API prefixes, including prod-api, to the remote target host.
- The login page at 127.0.0.1:8900/login has username, password, captcha fields and a captcha image.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited",
  "category": "software_project",
  "name": "taicang_fund_platform",
  "source_extraction_id": "025a6f62293444bb99abc0815c709600",
  "version": 1,
  "memory_type": "entities"
}
-->