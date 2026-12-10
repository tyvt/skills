# deploy-env 工具链笔记
deploy-env skill 的脚本和注册表用于在这台 Windows 机器上注册项目并生成 nginx 站点片段。

## 注册表与查询
- `registry.sqlite` 同时存在于 `D:/repository/skills/deploy-env/registry.sqlite` 和 `C:/Users/Administrator/.dsh/skills/deploy-env/registry.sqlite`。
- 2026-12-09，`query_env.py` 找不到已注册的 `suzhou-lease-h5/local` 条目，即使它存在于 registry.sqlite；查找失败是 dashboard/API 层问题，不是注册缺失。

## 片段生成
- `gen_nginx_sites.ps1` 写入 `D:/nginx/conf/env-sites/*.conf` 片段，命名依据是项目的 display_name（中文），而不是注册表 project key。
- `nginx -t` 必须带前缀 `D:/nginx` 运行（配置 `D:/nginx/conf/nginx.conf`），否则 nginx 报告 CreateFile 路径错误。

## nginx 进程行为
- 在 Windows 上，从 shell 启动 nginx 会保持前台附着；启动命令转入后台作业 `bash-17dedf0c736b454f`，job_kill 会终止其进程树中的 nginx 守护进程。

<!-- MEMORY_FIELDS
{
  "category": "deploy_env",
  "name": "deploy_env_tooling",
  "source_extraction_id": "2299892cd3154f37a0b41152e525e147",
  "version": 1,
  "memory_type": "entities"
}
-->