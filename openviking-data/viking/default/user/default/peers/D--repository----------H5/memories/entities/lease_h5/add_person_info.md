# Add Person Info（记录）


# Add Person Info
Vue page component for entering lessee or lessor personal information in the story1546 lease H5.

## Form
- `src/pages/leaseContract/addPersonInfo.vue` asks users to fill a name and valid contact details that match the certificate.
- Inputs include `form.name` with placeholder `请输入承租方姓名`, dropdown fields for certificate information, `form.idNo` with placeholder `请输入证件号码`, and `form.phone` with placeholder `请输入联系电话`.
- The page has a tab button that calls `go('../tenant-add-company/TenantAddCompany.html')`.
- The root view uses `bg-light-surface text-light-on-surface font-body antialiased`, and field labels use font-body text with light outline helper text.

## Uploads
- Upload hints require png, jpg, or jpeg images no larger than 3MB; the visible examples are `身份证正面.jpg` and `身份证反面.jpg`, each shown as uploaded with a check icon and a delete icon.


<!-- MEMORY_FIELDS
{
  "peer_id": "D--repository----------H5",
  "category": "lease_h5",
  "name": "add_person_info",
  "source_extraction_id": "dbad286e927a401f94d965095af406fe",
  "version": 1,
  "memory_type": "entities"
}
-->