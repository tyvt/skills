# deploy-dashboard-audit
deploy-dashboard-audit 是部署看板的强制合规审计 skill，负责在相关改动前后检查并阻止不合规变更。

## 触发场景
- 改 `registry.sqlite` 的 `env_registry`/`env_accounts`（登记、改端口、改网关、改账号密码）必须加载并在改动前后各跑一次审计。
- 改 `D:\nginx\conf\env-sites\*.conf` 或运行 `gen_nginx_sites.ps1`/`sync.ps1` 必须加载并审计。
- 用户反馈看板缺 conf、网关不对、密码缺失或不通没清理，以及提交、推送或回写任何部署看板相关变更前也必须审计。
- 定位上 `deploy-env` 负责查询与治理动作，本 skill 负责强制检查，二者分工互不替代。

## 门禁
- 命令：设置 `$env:PYTHONIOENCODING='utf-8'` 后运行 `'C:\Program Files\Python310\python.exe' 'D:\repository\skills\deploy-dashboard-audit\audit_dashboard.py'`。
- 退出码 0 表示合规，1 表示存在违规并门禁拒绝，2 表示脚本异常；`--json` 输出 counts/violations，`--no-probe` 跳过 C4 探活仅用于 CI 无网环境。
- 退出码非 0 时禁止宣布已合规、提交推送、回写禅道或关闭工单，须按路由修复后重跑到 0。

## 判据
- C1 缺/空 conf 按 `deploy-env/dashboard/api.py:64-93` 的 `conf_path_for` 口径解析：先 `env-sites\{display_name|project|project_key}-{env}.conf`，再按 listen 端口回退，最后 legacy；missing、empty(0 字节)、mismatch(无 listen) 均记违规。
- 禁止只按 `project_key+.conf` 判缺，因为中文显示名与 key 不一致会误报。

<!-- MEMORY_FIELDS
{
  "category": "技能",
  "name": "deploy_dashboard_audit",
  "source_extraction_id": "8917a184fdeb4e7cb4b0a96283f4c44c",
  "version": 1,
  "memory_type": "entities"
}
-->