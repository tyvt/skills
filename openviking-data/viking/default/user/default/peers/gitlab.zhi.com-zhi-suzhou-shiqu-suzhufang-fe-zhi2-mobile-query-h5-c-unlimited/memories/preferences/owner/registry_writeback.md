
- 对于非敏感部署字段（地址、账号、环境、端口、网关、项目名），使用 `upsert_env.py` 或本地看板上的 `POST /api/registry/upsert` 回写已验证的更正，看板使用 `dashboard/.token` 中的 `X-Auth-Token`。
- 允许的环境严格限定为 `local`、`dev`、`test`、`uat` 和 `prod`；端口全局唯一，但同一项目/环境可以更新自身。
- 密码只能通过 `privacy_upsert(category=credential, target_key=deploy_env/<project>/<env>/<role>, values={password})` 存储，然后将返回的 `{{ov_privacy:...}}` 引用写入 `env_accounts.secret_ref`，并用 `POST /api/secrets/inject` 注入；绝不存储明文密码。
- 当用户在会话中更正部署信息（端口、网关、账号、环境或项目名）时，应立即回写，不要拖延到下一次会话。
- `upsert_env.py` 是幂等的（SELECT+UPDATE 回退和单事务写锁），没有明文密码参数，测试时应将 `--db` 或 `DEPLOY_ENV_DB` 指向 `%TEMP%` 副本。


<!-- MEMORY_FIELDS
{
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-mobile-query-h5-c-unlimited",
  "user": "Owner",
  "topic": "registry_writeback",
  "source_extraction_id": "4d8aa8ee0e8343f7b01c92abb7a2732b",
  "version": 1,
  "memory_type": "preferences"
}
-->