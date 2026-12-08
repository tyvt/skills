# Deploy Environment Credentials
The privacy tree for owner `default` configures credential targets under category `credential`, each storing fields as ov_privacy vault references.

## Deployment Credentials
- Password only: `deploy_env-2334-registration-dev-admin`, `deploy_env-fdc-v3-local-admin`, `deploy_env-flood-c-test`, `deploy_env.fangxun-c.dev.admin`, `deploy_env.xiangcheng-g.dev`.
- Password and username: `deploy_env-fdc-v3-test-biz`, `deploy_env-fdc-v3-uat-admin`, `deploy_env-huaian-wuguan-test`, `yuanqu-g-dev-admin`.
- `yuanqu-g-dev-admin` also has a note field; all listed targets are version 1.

## Nacos Credential
- `nacos-taicang-dev` is version 2 with fields base_url, company_base_url, note, password, purpose, and username configured.
- Each field is a reference of the form `{{ov_privacy:default:viking://~/privacy/credential/<target>#/values/<field>}}`; credential values were not echoed during this session.
- The privacy tree output was truncated, so additional targets may exist beyond those listed here.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-yuanqu-benefit-fe-zhi2-mobile-shimin-h5-c-unlimited",
  "category": "tech_doc",
  "name": "deploy_env_credentials",
  "source_extraction_id": "13a4eb1fbd8147a7a7f0bf23ca72acc7",
  "version": 1,
  "memory_type": "entities"
}
-->