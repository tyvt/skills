# Summary
On 2026-12-08, .env was found to contain VITE_APP_BASE_API, VITE_APP_PROXY_ADDRESS, VITE_APP_H5_ADDRESS, VITE_APP_CITY_NAME, VITE_APP_PROJECT_EXCLUDE_LIST, and VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY; .env.production contained VITE_APP_H5_ADDRESS, .env.test contained NODE_ENV, VITE_APP_MOBILE_URL, VITE_APP_PROXY_ADDRESS, and VITE_APP_H5_ADDRESS, and the main dist had one RSA key of length 1624 plus baseURL:"api/v2.0".
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited]**: [cwd: resolvedFrom="D:\\repository\\苏住房G"; cwdSource="workingDirectory"]
.env LF ['VITE_APP_BASE_API', 'VITE_APP_PROXY_ADDRESS', 'VITE_APP_H5_ADDRESS', 'VITE_APP_CITY_NAME', 'VITE_APP_PROJECT_EXCLUDE_LIST', 'VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY']
.env.production LF ['VITE_APP_H5_ADDRESS']
.env.test LF ['NODE_ENV', 'VITE_APP_MOBILE_URL', 'VITE_APP_PROXY_ADDRESS', 'VITE_APP_H5_ADDRESS']
RSA_KEYS_IN_DIST 1 [1624]
BASEURLS ['baseURL:"api/v2.0"']

[exit code: 0]

<!-- MEMORY_FIELDS
{
  "event_name": "env_variables_inspected",
  "goal": "Inspect env variables",
  "summary": "On 2026-12-08, .env was found to contain VITE_APP_BASE_API, VITE_APP_PROXY_ADDRESS, VITE_APP_H5_ADDRESS, VITE_APP_CITY_NAME, VITE_APP_PROJECT_EXCLUDE_LIST, and VITE_APP_EXPAND_ENCRYPT_PRIVATE_KEY; .env.production contained VITE_APP_H5_ADDRESS, .env.test contained NODE_ENV, VITE_APP_MOBILE_URL, VITE_APP_PROXY_ADDRESS, and VITE_APP_H5_ADDRESS, and the main dist had one RSA key of length 1624 plus baseURL:\"api/v2.0\".",
  "ranges": "14-15",
  "source_extraction_id": "50bf77b1717f4eb397f0b6295e3f6e55",
  "version": 1,
  "memory_type": "events"
}
-->