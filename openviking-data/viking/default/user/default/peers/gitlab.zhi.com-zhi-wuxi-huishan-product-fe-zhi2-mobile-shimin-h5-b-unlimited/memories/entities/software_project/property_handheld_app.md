# Property Handheld B-end（记录）
The Property Handheld B-end repository is a property management handheld application codebase located at D:\repository\物业手持B端.

## API And Signing
- VITE_APP_API_BASE_URL is /api/v2.0 in development, test, and production; VITE_APP_VCONSOLE is 1 in development/test and 0 in production.
- The request interceptor adds Authorization: Bearer <token> from userStore.token when config.noAuth is false, and adds zhi-project-id from userStore.projectId when present.
- POST data and GET params are cleaned of undefined, null, and empty-string values before signing; string POST data containing "{" is JSON-parsed, otherwise parsed as a query string.
- getHeader sets timestamp and nonce to the first 10 characters of Date.now() and returns sign, nonce, and timestamp headers.
- getSign serializes params through jsLikeJavaParamString(JSON.parse(JSON.stringify(params))) and produces a Base64 HmacSHA256 signature using key WEXL6R2P7S3Q9T4V8Y1U5Z0OAICBHDGE.
- File requests are exempt from signing and call formatDateKey on config.params or config.data; several Vite proxies target env.VITE_APP_API_PROXY, including a /map proxy.

## State And Persistence
- The Pinia user store fields include avatar, token, userId, username, nickname, identityLastFour, hasPassword, phone, email, roles, permissions, organizationId, organizationName, terminalType, projectId, projectName, and selectedComplex.
- setLoginSession stores accessToken or token, derives roleKeys from roleKeys or roles[].roleKey, resets project selection, and restores the last selected project.
- identityLastFour is taken from possible ID-card fields and is used only for page watermarks.
- Last selected projects are stored under last-selected-projects, keyed by id:<userId> or username:<username>, and saveLastSelectedProject uses complexId or projectId.
- The app store holds dictList, location, and qqLocation and returns true from isSuZhuFang; app and user stores persist through uni storage, with H5 app state also in sessionStorage.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-wuxi-huishan-product-fe-zhi2-mobile-shimin-h5-b-unlimited",
  "category": "software_project",
  "name": "property_handheld_app",
  "source_extraction_id": "3509e768a0c34cf1940ff5c78b2c602e",
  "version": 1,
  "memory_type": "entities"
}
-->