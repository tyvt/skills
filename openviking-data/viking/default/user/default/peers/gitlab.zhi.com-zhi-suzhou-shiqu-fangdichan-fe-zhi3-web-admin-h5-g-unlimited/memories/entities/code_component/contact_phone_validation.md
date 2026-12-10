# 摘要
# contact_phone_validation
`contactPhoneValidator` is the zhi2_web_admin phone-format validation behavior used for institution basic information and change forms.

## Known Behavior
- Commit `7091cce9a` in the 2026-12-09 submodule log made masked institution change numbers skip phone-format validation.
- The 2026-12-10 plan review flagged that masked-number allowance needs to document an original-value snapshot; without it, an unchanged masked number cannot be distinguished from a newly entered invalid number.

## Verification Constraints
- Validation cases should include unchanged masked number accepted, valid changed number accepted, invalid changed number blocked, and `legalPersonPhone` and `officePhone` tested separately.
- Success and failure cases should leave screenshots; the plan review flagged missing case coverage as a P1 issue.


（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_component",
  "name": "contact_phone_validation",
  "source_extraction_id": "ee2748f3607c46138df78963bdac38a4",
  "version": 1,
  "memory_type": "entities"
}
-->