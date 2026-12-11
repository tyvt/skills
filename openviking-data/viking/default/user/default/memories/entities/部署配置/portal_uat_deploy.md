# 门户 UAT 部署配置（portal_uat_deploy）
门户项目 UAT 环境的部署面板配置，供 agent 执行构建部署与登录验证时使用。

## 环境与端口
- 项目为 portal，环境为 uat，状态 status 为 enabled
- 前端端口 port 为 8093，port_base 为 8090，frontend_url 为 http://localhost:8093
- 产物根目录 dist_root 为 D:/repository/门户/dist

## 网关与登录
- backend_gateway 为 http://58.210.252.230:9001
- login_user 为 admin，login_selector 为空对象 {}

## 凭据处理
- password 不内置明文，password_resolved 为 false
- secret_ref 引用 {{ov_privacy:default:viking://~/privacy/credential/deploy_env-portal-uat#/values/password}}，secret_ref_path 为 default:viking://~/privacy/credential/deploy_env-portal-uat#/values/password
- resolve_note：login_user 已存在，需由 agent 经 OpenViking/ov_privacy 解析该 secret_ref；本脚本不内置任何明文密码

<!-- MEMORY_FIELDS
{
  "category": "部署配置",
  "name": "portal_uat_deploy",
  "source_extraction_id": "19185d93c0aa4383bf0483a19d1cfec0",
  "version": 1,
  "memory_type": "entities"
}
-->