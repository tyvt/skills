# deploy-dashboard-audit 技能
github.com-tyvt-skills 的部署仪表盘审计技能用只读方式检查 conf、网关槽位、凭据登记与非本地网关探活。

## 审计规则
- C1 缺/空 conf：按 `deploy-env/dashboard/api.py:64-93` `conf_path_for` 同口径解析——先 `env-sites\{display_name|project|project_key}-{env}.conf`，再按 listen 端口回退，最后 legacy；missing / empty(0 字节) / mismatch(无 listen) 均记违规；禁止只按 `project_key+.conf` 判缺（中文显示名与 key 不一致会误报）。
- C2 网关槽位错配：以 `local`（含 `local-*`）环境归一化网关为基准（`prune_mismatched_gw_envs.py:18-38` `norm_gw`）；无 local 记 `no_local_baseline`，local 网关冲突记 `ambiguous_local_baseline`，非 local 网关≠基准记 `gateway_mismatch`；另校验 `port = port_base + env_index`（local/dev/test/uat/prod=0/1/2/3/4），不符记 `port_slot_mismatch`。
- C3 凭据登记不规范/密码缺失：`env_registry.login_user` 空记 `login_user_empty`，`secret_ref` 空记 `secret_ref_empty`，非空但不匹配 `^\{\{ov_privacy:([^}]+)\}\}$` 记 `secret_ref_format`；`env_accounts` 同理校验 `username` / `secret_ref`；`password_plain` 非空记 `plaintext_password_in_db`。字段优先级为按环境取 `env_registry.login_user`，多角色才用 `env_accounts.username`；审计只查登记格式，不读明文，真实密码须用 `privacy_tree` / `privacy_resolve` 另行核对（脚本不做，避免泄密）。
- C4 非本地网关不通仍登记：对所有非 local 行 `backend_gateway` 做 TCP 探活（2s 超时、8 并发）；`closed` / `bad-gateway` / `no-gateway` 记违规；即使与 local 基准一致也会被 C4 标记，这类行 `prune_mismatched_gw_envs.py` 不会删，须人工确认后按「不通即清理」处理；探活失败不等于立刻删，要先确认内网不可达还是网关已废弃，确认后走注册治理流程。

## 修复路由
- 改完必须重跑审计至退出码 0。
- C1：跑 `D:\repository\skills\deploy-env\gen_nginx_sites.ps1` 或 `sync.ps1` 重生成片段；禁止手改 `sites-enabled` 冒充多环境。
- C2：`prune_mismatched_gw_envs.py` 先 dry-run → 确认 → `--apply`（自动备份），再 `gen_nginx_sites.ps1` / `sync.ps1` 刷新片段。
- C3：`privacy_upsert` 存真实密码 → 把 `{{ov_privacy:...}}` 引用写入 `secret_ref` → `POST /api/secrets/inject`；用 `upsert_env.py` 补 `login_user`；明文绝不入库。
- C4：确认网关已废弃 → 走注册治理（dry-run→apply）清理该非 local 行并刷新 conf；不可达但仍在用则登记说明并暂缓。

## 只读与安全
- 脚本以 sqlite `mode=ro` 打开注册表，全程仅 SELECT + 文件 stat/文本读取；实测跑前后 `registry.sqlite` SHA-256 一致。
- 不解析、不打印任何明文密码；`secret_ref` 违规详情最多截 60 字符。
- 设 `PYTHONIOENCODING=utf-8` 防 Windows GBK 乱码。

## 已知冲突
- `deploy-env/dashboard/api.py:34-35` 注释称密码明文持久化在 DB(`password_plain`)，与 `deploy-env/SKILL.md:20`「密码绝不入库」冲突；当前实现确有 `password_plain` 列。本 skill 如实报 `plaintext_password_in_db`，但不改 api.py，需专项计划处理。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "工作流",
  "name": "deploy_dashboard_audit",
  "source_extraction_id": "5ce289608dea491e823539714e1228f6",
  "version": 1,
  "memory_type": "entities"
}
-->