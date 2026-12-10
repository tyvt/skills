
# 摘要
2026-12-08，一个 deploy_env-2334-registration-dev-admin 的部署凭据被保存，并返回了引用 {{ov_privacy:default:viking://~/privacy/credential/deploy_env-2334-registration-dev-admin#/values/password}}；在保存该引用之前曾显示过一个无效的 target_key 错误。
# 2026-12-08（星期二）聊天记录：
**user [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: 错误：INVALID_ARGUMENT：无效的隐私 target_key：只能包含 ASCII 字母、数字、'_'、'-'、'.' 和 '@'。
**user [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: {
  "owner_user_id": "default",
  "category": "credential",
  "target_key": "deploy_env-2334-registration-dev-admin",
  "version": 1,
  "fields": [
    {
      "field": "password",
      "configured": true,
      "reference": "{{ov_privacy:default:viking://~/privacy/credential/deploy_env-2334-registration-dev-admin#/values/password}}"
    }
  ]
}
**assistant [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: 密码已保存（已返回引用）。现在用 `dev` 在面板中注册 `upsert_env.py`, 环境，遵循 portal/dev 的先例（port_base 127 + dev 索引 1 = 128）。


<!-- MEMORY_FIELDS
{
  "event_name": "dev_password_stored",
  "goal": "Store deploy credential",
  "summary": "On 2026-12-08, a deploy credential for deploy_env-2334-registration-dev-admin was stored and returned the reference {{ov_privacy:default:viking://~/privacy/credential/deploy_env-2334-registration-dev-admin#/values/password}}; an earlier invalid target_key error was shown before the stored reference.",
  "ranges": "84-87",
  "source_extraction_id": "b33e1d4f9ab64555a891e7647b420398",
  "version": 1,
  "memory_type": "events"
}
-->