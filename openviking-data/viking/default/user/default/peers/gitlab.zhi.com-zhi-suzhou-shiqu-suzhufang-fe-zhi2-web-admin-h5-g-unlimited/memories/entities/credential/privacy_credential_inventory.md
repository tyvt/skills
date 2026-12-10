# 摘要
# Privacy Credential Inventory
This card records privacy credential targets whose fields were listed as configured.
## Deployment Admin Credentials
- deploy_env-2334-registration-dev-admin is version 1 and has a configured password reference.
- deploy_env-fdc-v3-local-admin is version 1 and has a configured password reference.
- deploy_env-huaian-wuguan-test is version 1 and has configured password and username references.
- deploy_env.fangxun-c.dev.admin has a configured password reference.
- deploy_env.xiangcheng-g.dev is version 1 and has a configured password reference.
## Test And Uat Credentials
- deploy_env-fdc-v3-test-biz is version 1 and has configured password and username references.
- deploy_env-fdc-v3-uat-admin is version 1 and has configured password and username references.
- deploy_env-flood-c-test is version 1 and has a configured password reference.
## Nacos And Yuanqu Credentials
- nacos-taicang-dev is version 2 with configured base_url, company_base_url, note, password, purpose, and username references.
- yuanqu-g-dev-admin is version 1 with configured note, password, and username references.
## Reference Pattern
- Every listed field uses `{{ov_privacy:default:viking://~/privacy/credential/<target_key>#/values/<field>}}` as its reference format.
- The credential tree has `owner_user_id` set to `default` and includes one `credential` category.



（保留英文技术项。）

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "category": "credential",
  "name": "privacy_credential_inventory",
  "source_extraction_id": "7859455810934fab928e30988a98c722",
  "version": 1,
  "memory_type": "entities"
}
-->