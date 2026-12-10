# Agency Basic Info Detail（记录）
AgencyBasicInfoDetail.vue is a Vue detail component for agency basic information in zhi2-web-admin.

## Toolbar Actions
- `operation-btn-group` hides save, submit, edit, form-info, approval, and attachment controls via false props and sets `form-mode-override="view"`.
- The toolbar uses audit button text "审核流程查看", `bus-code="toolbarAuditBusCode"`, `:id="auditFlowDataId"`, `showAuditFlowBtn`, `bizState`, `showBack`, `@update="loadDetail"`, and renders the `toolbar-actions` slot.
- A `变更` button appears when `resolvedShowChangeBtn`, with `changeLoading`, `changeDisabled`, and `@click="handleChange"`.
- A `下载登记证明` button appears when `showLeaseRegisterCertBtn`, has `data-testid="lease-register-cert-btn"`, and calls `handleDownloadLeaseRegisterCert`.

## Detail Sections
- For lease organizations, the component shows 营业执照信息, 办公信息, 法定代表人信息, 机构管理员信息, and 租赁经营情况 using `DetailTemplate` and data test IDs `lease-basic-section-license`, `lease-basic-section-office`, `lease-basic-section-legal`, `lease-basic-section-admin`, and `lease-basic-section-business`.
- For non-lease organizations, it shows 基本信息 with `DetailTemplate` and a disabled `AgencyBusinessScenarioSection` bound to `form` and `businessScenarioOptions`.

## Change Flow
- `navigateToChangeEdit(infoPath, id)` resolves the edit path, warns "未配置机构基本信息菜单" when absent, sets `backUrl` to the current path when the edit path matches the route and otherwise the full route, then pushes `{ path: infoPath, query: { formMode: 'edit', id, backUrl } }`.
- `handleChange()` warns "当前有审核中的变更，暂不可操作" when `changeDisabled`.
- When `activeChangeId` has display status in `['1', '4', 1, 4]`, `handleChange()` calls `navigateToChangeEdit(activeChangeId)`.
- Otherwise `handleChange()` calls `getLastChangeByLogin()`, shows `response.msg || '发起变更失败'` on non-200 codes, navigates with `resolveChangeId(response.data)` on success, and clears `changeLoading` in `finally`.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "component",
  "name": "basic_info_detail",
  "source_extraction_id": "53504acbd1d3476f97dc81791fce981d",
  "version": 1,
  "memory_type": "entities"
}
-->