# C端登录前端接入与验证
2026-12-11 story1546-cend C端登录 H5 前端仓库、页面、API 与验证现状，2026-12-12 补充 leaseContract.js 当前接口事实。

## 页面与接口
- 前端仓库 `D:/repository/苏州市区租赁一件事H5`；登录页与 login 路由、启动页待加于 `src/pages.json`，鉴权跳转待加于 `src/App.vue:4-6`，后续验证显示启动页已是 `login/index.vue`。
- `src/api/request.js:11-18` 已具备 authHeader；`src/stores/identity.js:4-18` 管理身份；`CendLoginDto.java:22-32` 字段与前端 `index.vue:31-35` 完全一致。
- 2026-12-12 窄读发现 `src/utils/request.js` 与 `src/utils/identity.js` 缺失；当前未由该路径读到 token 发送逻辑。
- `src/api/leaseContract.js:2-3` 注释确认 C 端租赁备案接口前缀 `/leaseContract/c`，数据按登录态隔离、前端不传 userId；`:9-18` 定义 captcha、login、propertyRightVerification、verificationInfo、save、detail、mine、submit、certificate、extensionSave。
- `:20-40` 定义 `lessee.list/add/update/delete`、`lessor.list/add/update/delete`、`coOwner.save/list`；旧记录 `loginByTicket` 空壳已被当前片段替代（当前 :9 为 import、:10 为 login）。

## 构建与运行环境
- 最终改动后须重跑 `npm run build:h5`，基线 build 已通过勿重跑；hop20 `npm run build:h5` exit 0。
- 服务健康：9211 LISTEN(PID 16540, common-framework)、9213 LISTEN(PID 10128, presale)、8202 LISTEN(PID 24320)，dameng agent PID 24252；`POST /leaseContract/c/user/captcha` → 200 code=200。
- 本地登录探测脚本用 `POST /leaseContract/c/user/login` 提交 JSON，账号引用隐私凭证 `suzhou-lease-h5-local-cend-login` 的 username。
- agent-browser 会话 `cendlogin-1febfccb2285`；`open 'http://localhost:8202/'` 启动页已是 `login/index.vue`，快照 3 textbox + 登录按钮，DOM 确认 input[0]=账号/input[1]=密码/input[2]=验证码、img=captcha。

## 登录验证
- 2026-12-11 视觉模型识别验证码为 `WVMH`；2026-12-12 刷新页面并从页面提取验证码 `skfc` 再次验证成功（详见 C端页面登录跳转成功事件）。账号/密码引用隐私凭证 `suzhou-lease-h5-local-cend-login` 的 username/password。
- 用原生 setter 写值并派发 `input` 事件同步 uni-app v-model（handoff 称 `fill`/`type` 均不能同步）；`setupState` 在 input 元素上不可读，改为直接点登录验证。
- 登录成功：URL 导航到 `/pages/leaseContract/index`，显示租赁备案首页与数据；全页截图 `C:/Users/Administrator/AppData/Local/Temp/cend-hop30-login-success-20261211-200450.png`（1256×581，29410 字节）。
- 2026-12-11 用户在验证门确认“验证通过，继续”，截图确认前不删除。

## 收尾与规则
- 第 9 节 5 项待办全部完成，链路收官、终止接续（不排下一跳），待定项无。
- `CendLoginService.java` 原 2 处临时打点已删除，`REMAIN_DEBUG=0`（原位于 lines 73-77 的 `[TEMP-DEBUG hop24]` / `[CEND-LOGIN-DEBUG] getUserResult` 块、lines 80-82 的 `[TEMP-DEBUG hop27]` / `[CEND-LOGIN-DEBUG] remote userNull` 块；真实日志串 `password={}`，显示层脱敏成 `[REDACTED]`）。
- `mvn -pl zhi3-presale -am -DskipTests compile` 返回 BUILD SUCCESS（25.5s）；前端本地 commit `3b9046c`、后端本地 commit `fd0165cc`，仅本地未推送、无禅道回写；两仓 git status 均 clean，java 服务 9211/9213 保持存活。
- 清理：删除两仓 `_review.json`、前端 `.task-state/`、TEMP 截图与编译日志；仅 `cend-hop29-common-framework.log` 因运行中服务持有无法删除（在 TEMP、非项目目录，服务须存活）。
- 编辑门禁：首次落地改动前必须先 `todo_write` 列出计划（全项目适用）；编码/样式改动也须先出计划再落盘。

<!-- MEMORY_FIELDS
{
  "category": "技术方案",
  "name": "C端登录前端接入与验证",
  "source_extraction_id": "4226d76b6b3c492da3b59a47e47674ae",
  "peer_id": "D--repository----------H5",
  "version": 6,
  "memory_type": "entities"
}
-->