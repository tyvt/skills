# Summary
On 2026-12-08, a deploy credential for deploy_env-2334-registration-dev-admin was stored and returned the reference {{ov_privacy:default:viking://~/privacy/credential/deploy_env-2334-registration-dev-admin#/values/password}}; an earlier invalid target_key error was shown before the stored reference.
# 2026-12-08 (Tuesday) ChatLog:
**user [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: Error: INVALID_ARGUMENT: Invalid Privacy target_key: may contain only ASCII letters, digits, '_', '-', '.', and '@'.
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
**assistant [peer=gitlab.zhi.com-zhi-suzhou-taicang-wuguan-fe-zhi1-web-admin-h5-g-unlimited]**: Password stored (reference returned). Now register the `dev` env in the panel using `upsert_env.py`, following the portal/dev precedent (port_base 127 + dev index 1 = 128).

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