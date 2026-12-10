# estate-manage（实体记录）


# estate-manage
estate-manage 是知数（zhishu）GitLab 后端仓库，位于 http://gitlab.zhi.com/zhishu/estate-manage.
## CI 环境
- 观察到的 CI runner 是 zhishu-runner Cazb4xxP 上的 gitlab-runner 16.9.0 (656c1943)，系统 ID 为 r_F1ksuTk5wX7U.
- 该 job 在主机 54c1ea907a93 上使用 Shell bash 执行器，以 depth 50 拉取 git 变更.
- 构建脚本为 /home/gitlab-runner/scripts/maven-v2.0.1-build.sh，PROFILE 为 zs，并启用 NEXUS_DEPLOY_ENABLED.
## 构建子模块
- 仓库同步了 common-flowable, common-framework, common-gateway, common-utils, data-property, service-expand, zhi2-autonomy, zhi2-benefit-api, zhi2-benefit-server, zhi2-credit, zhi2-evaluation, zhi2-external, zhi2-maintenance, 和 zhi2-property。
- 子模块工作流在每个子模块内执行 git checkout develop/v2.6.2 和 pull.
- 归档清单包含以下模块的 target/lib jar： common-flowable, common-framework, common-gateway, data-property, service-expand, zhi2-autonomy, zhi2-benefit-api, zhi2-benefit-server, zhi2-credit, zhi2-evaluation, zhi2-external, zhi2-maintenance, and zhi2-property.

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