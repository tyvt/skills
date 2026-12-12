# 苏州市区租赁一件事H5本地环境
suzhou-lease-h5 的 local 环境用于在 8202 端口验证 H5 前端，并通过 9213 网关访问后端。

## 连接信息
- 2026-12-11 `query_env.py suzhou-lease-h5 local` 返回 `project=suzhou-lease-h5`、`env=local`、`port=8202`、`port_base=8202`、`status=enabled`。
- `dist_root` 为 `D:/repository/苏州市区租赁一件事H5/dist/build/h5`；`frontend_url` 为 `http://localhost:8202/`；`backend_gateway` 为 `http://127.0.0.1:9213`。
- 2026-12-11 已补录真实账号（role=cend）：`login_user`=`{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/username}}`，`login_selector`=`#account`，`secret_ref`=`{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/password}}`，`secret_ref_path`=`default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/password`；此前四者均为 null、`resolve_note` 为“secret_ref 格式非法，未解析”，已过期。
- 凭据经 privacy_upsert 存入隐私库（target_key=suzhou-lease-h5-local-cend-login）并经看板 POST /api/secrets/inject 注入；`query_env` 的 `password_resolved=false` 仍成立（脚本仅解析隐私路径、不内置明文）。

## 本地站点
- `D:/nginx/conf/env-sites/suzhou-lease-h5-local.conf` 为自动生成配置，监听 8202，root 指向 `dist/build/h5`，并将 `/leaseContract/` 代理到 `http://127.0.0.1:9213`。
- `nginx.conf` 尾部 include `sites-enabled/*.conf`、`D:/nginx/conf/env-sites/*.conf`、`conf.d/*.conf`，并 include `streams-enabled/*.conf`。
- 2026-12-11 nginx 未运行，启动后 PID 为 13796；`nginx -t` 成功，HTTP 探测 8202 返回 `status=200 len=599`。
- nginx 对静态资源配置 `expires 7d`；2026-12-11 浏览器曾因缓存显示旧硬编码附件页，新 `index.html` 资产为 `/assets/uni.35ad72d5.css`、`/assets/index-U2SWKSUE.js`、`/assets/index-DjhCikep.css`。

## 后端工作树与构建
- 2026-12-11 交接确认：后端 dev 主检出为 `D:/repository/苏州市房地产检测V3后端仓库`，分支 dev、dirty=5、commit `0eb59b39e556`；feature worktree 为 `D:/repository/苏州市房地产检测V3后端仓库-wt-story1546-cend`，分支 feature/story1546-cend、dirty=11、commit `ddc2af020f40`，改动落在该 worktree，勿动 dev 主检出。
- JDK21 路径为 `D:\sdk\apps\temurin21-jdk\21.0.13-9.0`，`current` 也指向它，`java -version` 为 21.0.13 LTS；默认 `JAVA_HOME` 是 JDK8 路径 `D:\sdk\apps\temurin8-jdk\current`，重新编译须显式切 JDK21，mvn 为 3.9.16。
- 重编译命令为 `$env:JAVA_HOME='D:\sdk\apps\temurin21-jdk\21.0.13-9.0'; mvn -pl zhi3-presale -am -DskipTests package`（workdir 后端 worktree）；超过 30 秒须走后台运行与任务看护，禁前台直跑；排障日志为空时须捕获 stdout。

## 实机登录验证
- 2026-12-12 用 agent-browser 在 `http://localhost:8202/#/` 做 C 端登录验证：登录页含账号、密码、验证码三个输入框和“登 录”按钮，验证码点图片可刷新。
- 已知坑：uni-app 的 v-model 不会被 agent-browser 的 fill/type 触发，填入账号/密码/验证码后点击登录不会跳转；须用 eval 调原生 setter + input 事件赋值后再点击（handoff 已知坑）。
- 2026-12-12 验证时账号与密码用隐私引用 `{{ov_privacy:default:viking://~/privacy/credential/suzhou-lease-h5-local-cend-login#/values/...}}`，验证码由截图读取；首轮因 v-model 未触发未跳转，改用原生事件方式重试。

<!-- MEMORY_FIELDS
{
  "category": "部署环境",
  "name": "suzhou_lease_local",
  "source_extraction_id": "a8ea26ba72fd42babb8cd8b75676d2c0",
  "peer_id": "D--repository----------H5",
  "version": 4,
  "memory_type": "entities"
}
-->