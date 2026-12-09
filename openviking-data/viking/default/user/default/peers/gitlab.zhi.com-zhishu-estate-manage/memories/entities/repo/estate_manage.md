# estate-manage
estate-manage is the zhishu GitLab backend repository at http://gitlab.zhi.com/zhishu/estate-manage.
## Ci Environment
- The observed CI runner was gitlab-runner 16.9.0 (656c1943) on zhishu-runner Cazb4xxP with system ID r_F1ksuTk5wX7U.
- The job used the Shell bash executor on host 54c1ea907a93 and fetched git changes with depth 50.
- The build script was /home/gitlab-runner/scripts/maven-v2.0.1-build.sh with PROFILE zs and NEXUS_DEPLOY_ENABLED.
## Build Submodules
- The repository synchronized common-flowable, common-framework, common-gateway, common-utils, data-property, service-expand, zhi2-autonomy, zhi2-benefit-api, zhi2-benefit-server, zhi2-credit, zhi2-evaluation, zhi2-external, zhi2-maintenance, and zhi2-property.
- The submodule workflow ran git checkout develop/v2.6.2 and pull inside each submodule.
- The archive listing included target/lib jars for common-flowable, common-framework, common-gateway, data-property, service-expand, zhi2-autonomy, zhi2-benefit-api, zhi2-benefit-server, zhi2-credit, zhi2-evaluation, zhi2-external, zhi2-maintenance, and zhi2-property.

<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhishu-estate-manage",
  "category": "repo",
  "name": "estate_manage",
  "source_extraction_id": "142f4d21639349729a671cd9d87e7432",
  "version": 1,
  "memory_type": "entities"
}
-->