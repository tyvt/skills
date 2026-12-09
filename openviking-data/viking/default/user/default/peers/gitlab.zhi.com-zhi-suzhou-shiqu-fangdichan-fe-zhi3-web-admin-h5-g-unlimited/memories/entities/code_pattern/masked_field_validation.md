# Masked Field Validation
Convention in zhi3-web-admin for handling form fields whose backend values are already desensitized with asterisks.

## Convention
- A field value containing `*` is treated as already desensitized, so strict regex validation should be skipped for it.
- This prevents saves from being blocked when the API returns masked values such as `136****5155`.

## Code Evidence
- `zhi2-web-admin/src/formatters/index.js:17` returns values containing `*` unchanged as already desensitized.
- `zhi2-web-admin/src/utils/maskPersonName.js:11` returns values containing `*` unchanged as already backend-desensitized.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-fangdichan-fe-zhi3-web-admin-h5-g-unlimited",
  "category": "code_pattern",
  "name": "masked_field_validation",
  "source_extraction_id": "c7e99ea4e51d4eecbc2c6b19863c8ed3",
  "version": 1,
  "memory_type": "entities"
}
-->