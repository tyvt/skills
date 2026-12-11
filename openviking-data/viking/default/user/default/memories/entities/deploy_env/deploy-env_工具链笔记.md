# deploy-env 工具链笔记
deploy-env skill 的脚本和注册表用于在这台 Windows 机器上注册项目并生成 nginx 站点片段。

## 注册表与查询
- `registry.sqlite` 同时存在于 `D:/repository/skills/deploy-env/registry.sqlite` 和 `C:/Users/Administrator/.dsh/skills/deploy-env/registry.sqlite`。
- 2026-12-09 曾用 key `suzhou-lease-h5` 查 local 失败；2026-12-11 确认 `query_env.py <project> <env>` 的 `<project>` 需传中文项目名 `苏州市区租赁一件事H5`，用 key 会报 `未找到 project='suzhou-lease-h5' env='local' 的环境记录`，并非注册缺失或 dashboard/API 故障。

## 片段生成
- `gen_nginx_sites.ps1` 写入 `D:/nginx/conf/env-sites/*.conf` 片段，命名依据是项目的 display_name（中文），而不是注册表 project key。
- 2026-12-11 确认脚本按项目选择 API 模板：portal→$portalApi、项目名含"租赁一件事"→$leaseH5Api、其余→$fdcApi；$leaseH5Api 内含 `location ^~ /leaseContract/` 反代 `http://127.0.0.1:9213`。
- 生成逻辑跳过空 Gateway 的片段；suzhufang-g/local 特例把 /api/v2.0 的 rewrite 改成 /v2.0；以无 BOM 的 UTF8 写文件。
- `nginx -t` 必须带前缀 `D:/nginx` 运行（配置 `D:/nginx/conf/nginx.conf`），否则 nginx 报告 CreateFile 路径错误。

## nginx 进程行为
- 在 Windows 上，从 shell 启动 nginx 会保持前台附着；启动命令转入后台作业 `bash-17dedf0c736b454f`，job_kill 会终止其进程树中的 nginx 守护进程。

<!-- MEMORY_FIELDS
{
  "category": "deploy_env",
  "name": "deploy_env_tooling",
  "source_extraction_id": "652522a9fd7f490c9539c64390880a27",
  "version": 3,
  "memory_type": "entities"
}
-->