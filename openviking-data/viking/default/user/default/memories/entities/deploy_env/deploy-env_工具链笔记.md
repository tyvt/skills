# deploy-env 工具链笔记
deploy-env skill 的脚本和注册表用于在这台 Windows 机器上注册项目并生成 nginx 站点片段。

## 注册表与查询
- `registry.sqlite` 同时存在于 `D:/repository/skills/deploy-env/registry.sqlite` 和 `C:/Users/Administrator/.dsh/skills/deploy-env/registry.sqlite`。
- 2026-12-09 曾用 key `suzhou-lease-h5` 查 local 失败；2026-12-11 确认 `query_env.py <project> <env>` 的 `<project>` 需传中文项目名 `苏州市区租赁一件事H5`，用 key 会报 `未找到 project='suzhou-lease-h5' env='local' 的环境记录`，并非注册缺失或 dashboard/API 故障。

## 片段生成
- `gen_nginx_sites.ps1` 写入 `D:/nginx/conf/env-sites/*.conf` 片段，命名依据是项目的 display_name（中文），而不是注册表 project key。
- 2026-12-11 确认脚本按项目选择 API 模板：portal→$portalApi；项目名含"租赁一件事"或 project 精确等于 `suzhou-lease-h5`→$leaseH5Api；其余→$fdcApi（此前英文 key `suzhou-lease-h5` 会误用 fdcApi 并丢失 /file/，已修正）。
- $leaseH5Api 含 `location ^~ /leaseContract/` 与 `location ^~ /file/`，二者均反代 `http://127.0.0.1:9213`；/file/ 为 2026-12-11 新增，避免手工覆盖被重生成冲掉。
- 生成逻辑跳过空 Gateway 的片段；suzhufang-g/local 特例把 /api/v2.0 的 rewrite 改成 /v2.0；以无 BOM 的 UTF8 写文件。
- server 模板清空 X-Forwarded-For：网关 WAF 拒绝 XFF=127.0.0.1（本地访问会 502），清空该头由网关按直连 IP 处理。
- `nginx -t` 必须带前缀 `D:/nginx` 运行（配置 `D:/nginx/conf/nginx.conf`），否则 nginx 报告 CreateFile 路径错误。
- 2026-12-11 脚本须用 pwsh 7（默认 UTF-8）执行；Windows PowerShell 5.1 下 UTF-8 无 BOM 中文 here-string 解析失败并报 `Unexpected token '}'`，改用 pwsh 7 后成功生成 34 个 env-sites 片段（空 gateway 的 靖江商品房/local 被跳过）。
- 2026-12-11 重生成后 `suzhou-lease-h5-local.conf`（port 8202）确认含 `/file/` location 且 gateway=9213；`nginx -t` 语法 OK、reload 成功；经 8202 请求 `/file/appendixConfig/listByBusCode` 返回后端 400，证明已同源反代到 9213（非 nginx 405/SPA 回退）。

## nginx 进程行为
- 在 Windows 上，从 shell 启动 nginx 会保持前台附着；启动命令转入后台作业 `bash-17dedf0c736b454f`，job_kill 会终止其进程树中的 nginx 守护进程。

<!-- MEMORY_FIELDS
{
  "category": "deploy_env",
  "name": "deploy_env_tooling",
  "source_extraction_id": "639c666370cb4f7297379a89dda7b6ad",
  "version": 5,
  "memory_type": "entities"
}
-->