
# 部署环境凭据
owner `default` 的隐私树在 `credential` 类别下配置了凭据目标，每个目标以 ov_privacy vault 引用形式存储字段。

## 部署凭据
- 仅密码：`deploy_env-2334-registration-dev-admin`、`deploy_env-fdc-v3-local-admin`、`deploy_env-flood-c-test`、`deploy_env.fangxun-c.dev.admin`、`deploy_env.xiangcheng-g.dev`。
- 密码与用户名：`deploy_env-fdc-v3-test-biz`、`deploy_env-fdc-v3-uat-admin`、`deploy_env-huaian-wuguan-test`、`yuanqu-g-dev-admin`。
- `yuanqu-g-dev-admin` 另有 note 字段；上述所有目标均为版本 1。

## Nacos 凭据
- `nacos-taicang-dev` 为版本 2，配置了 base_url、company_base_url、note、password、purpose 和 username 字段。
- 每个字段均为 `{{ov_privacy:default:viking://~/privacy/credential/<target>#/values/<field>}}` 形式的引用；本次会话未回显任何凭据值。
- 隐私树输出被截断，因此除上述列出的目标外可能还存在其他目标。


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