# API V3 URL Normalization（记录）
`src/utils/apiV3Normalize.js` converts V2 REST-style URLs to POST requests with body parameters as a project-wide request interceptor fallback.

## Purpose
- The file comment says V3 API URL normalization transforms V2 REST paths into POST + body parameters and is called in the request interceptor as a global fallback.
- `REST_ACTIONS` is a `Set` of known business action suffixes that are treated as actions rather than primary-key IDs.

## Recognized Action Groups
- CRUD and basic actions include `add`, `update`, `delete`, `detail`, `page`, `list`, `export`, `import`, `tree`, `upload`, `download`, `preview`, `sync`, `submit`, `cancel`, `save`, `approve`, `approval`, `reject`, `enable`, and `disable`.
- Tree/list selector and router actions include `listTree`, `listTreeLazy`, `listTreeSelect`, `listTreeSelectHome`, `listRouters`, `listRoutersByPid`, `listQuickNavigationMenu`, `listBusCodeMenuByKeyWord`, and `listTreeSelectByRoleId`.
- Auth, user, and status actions include `login`, `logout`, `loginWithCode`, `loginByPhone`, `register`, `sendCode`, `verifyCode`, `resetPwd`, `updatePwd`, `resetOrgPwd`, `updateStatus`, `updateRoleStatus`, `updateDataScope`, `authUser`, `selectAll`, and user-role deletion actions.
- Domain-specific actions include report/statistics actions such as `listReport`, `accountStatistics`, `getStatisticsByPublicityId`, voucher generation/download actions, bank receipt/account actions, and project/company/house relation actions such as `getProjectBindCompanyByProjectId`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_file",
  "name": "api_v3_normalize",
  "source_extraction_id": "bd00b68faf754600acbed1b09bf7d831",
  "version": 1,
  "memory_type": "entities"
}
-->