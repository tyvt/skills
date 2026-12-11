# memory pipeline config.yaml（记录）
The `config.yaml` file at `D:/repository/skills/scripts/memory-pipeline/config.yaml` configures the multi-repository memory extraction pipeline.

## Discovery and Defaults
- version=0.1 and pipeline_root=D:/repository/skills.
- Discovery root is D:/repository; resource_parent is `viking://~/resources/repos`; submodule_first=true and import_no_submodule_repo=true.
- exclude_dirs are `.task-state`, `OpenViking`, `skills`, `all`, `fund`, and `homeland-android`; exclude_patterns include `*-wt-*`; ignore_dirs are `node_modules`, `dist`, `build`, `target`, and `__pycache__`; include_ext is null, meaning all extensions.
- `repositories` is an empty whitelist, so discovery covers all repositories.

## Extraction and Writing
- English decision signals include because, instead of, workaround, don't retry, trade-off, decided to, reverted to, and idempotent; Chinese signals include 因为, 改为, 规避, 不要重试, 权衡, 决定, 回退到, and 幂等.
- Skip patterns are `^chore\(version\)`, `^docs?`, and `^(style|format):`.
- Decision writes target `viking://user/default/memories/entities/decisions/` with required frontmatter `decision_id`, `source_repo`, `commit_sha`, and `created`.
- Processing mode is `semantic_and_vectors`; dedup uses topic+conclusion semantic normalization with code hash only as an auxiliary signal.
- Incremental settings use `commit_sha` as idempotency key, `decision_id` as version-chain field, `supersedes` as supersedes field, and 300-second debounce.

## Categories
- Issue ID patterns match `bug #123`, `zentao.zhi.com/(bug|task|story)-view-123`, and `禅道(任务|需求|bug) #123`.
- `bug_fix` writes to `viking://user/default/memories/entities/bug_fix/` with fix/bug/regression/hotfix/crash and 修复/修好/报错/异常/崩溃/缺陷 signals and limit 5.
- `bug_root_cause` writes to `viking://user/default/memories/entities/bug_root_cause/` with root cause/caused by/race/deadlock and 根因/原因是/由于/竞态/死锁 signals and limit 5.
- `config` writes to `viking://user/default/memories/entities/config/` with config/env/nginx/port/网关 and 配置/环境变量/端口/网关/域名 signals and limit 5.
- `deploy_env` writes to `viking://user/default/memories/entities/deploy_env/` with deploy/deployment/release and 部署/上线/发布/环境 signals and limit 5.


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "config_doc",
  "name": "memory_pipeline_config",
  "source_extraction_id": "7f4943599dea488c93ac759754741e92",
  "version": 1,
  "memory_type": "entities"
}
-->