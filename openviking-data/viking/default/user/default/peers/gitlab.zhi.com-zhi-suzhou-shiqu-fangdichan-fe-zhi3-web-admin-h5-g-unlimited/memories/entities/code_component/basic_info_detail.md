# basic info detail（实体记录）
`src/views/company/companyManagement/components/AgencyBasicInfoDetail.vue` is the company-management component that opens agency basic information changes.

## Navigation
- `navigateToChangeEdit(id)` resolves the configured basic-information page path with `resolveChangeEditPath()` and warns "未配置机构基本信息菜单" when no path is configured.
- `backUrl` is `this.$route.path` when the resolved `infoPath` equals the current route path; otherwise it is `this.$route.fullPath`.
- The component pushes `infoPath` with query values `formMode: 'edit'`, `id`, and `backUrl`.

## Change Start
- `handleChange()` warns "当前有审核中的变更，暂不可操作" when `changeDisabled` is true.
- If `activeChangeId` exists and `activeChangeDisplayStatus` is `'1'`, `'4'`, `1`, or `4`, `handleChange()` navigates directly to that change edit page.
- Otherwise `handleChange()` calls `getLastChangeByLogin()`, shows an error using `response.msg || '发起变更失败'` when `response.code !== 200`, and navigates to `resolveChangeId(response.data)` on success.
- `changeLoading` is cleared in the `finally` block.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_component",
  "name": "basic_info_detail",
  "source_extraction_id": "ee2748f3607c46138df78963bdac38a4",
  "version": 1,
  "memory_type": "entities"
}
-->