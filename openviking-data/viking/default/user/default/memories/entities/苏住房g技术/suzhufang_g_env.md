---
audit_status: valid
last_checked: 2026-11-29T17:41:49+08:00
verdict_note: 苏住房G utils/request.js-189 正是 config.headers['Authorization']='Bearer '+getToken()，端口/网关/验证码为环境事实且隐私以 ov_privacy 占位，描述一致
---
# 苏住房G 测试环境与登录
苏住房G（zhi2-web-admin）前端由本机 nginx 8101 提供服务，浏览器实机验证需先走带图形验证码的接口登录、再注入 token。

## 部署与访问
- 验证地址 `http://localhost:8101`，由 nginx 配置 `苏住房G.conf` 服务 dist 根目录 `D:/repository/苏住房G/dist`。
- 部署登记表无苏住房条目，只能靠 nginx 配置与监听端口定位站点（nginx PID 24288 监听多个端口）。
- 项目根目录无 `.env`；测试环境取值来自 nginx 配置引用的 `.env.test` 类示例文件。
- 8101 反代指向 dev 网关 `suzhou.dev.zhi.com`；测试库数据（如防汛大屏险情速报事件）本地看不到，实机验证需临时把代理切到测试网关（备份→改→reload→验证→恢复）。
- 部署面板 test 8167 → 真实 test 网关 `unlimited.g.h5.admin.web.v2.suzhufang.shiqu.suzhou.test.zhi.com`，验证码 200 可用；2026-12-02 本地目标端口 8080/8165/8167/9211/9610 一度全部未监听（hop16 的 LISTENING 为历史状态、环境已重置），nginx.conf include 所有 env-sites conf 且语法正常但 nginx 未运行；nginx 前台启动会阻塞，job_kill 会杀掉其进程树，detached 启动后 8165/8167 稳定监听，浏览器才能连上 8167。

## 登录流程
- 测试登录用户 `{{ov_privacy:ambiguous}}`，密码在 `%TEMP%\e2e_pass.txt`，辅助脚本 `e2e-login-keys.cjs` 描述登录做法。
- 8101 网关 `/v2.0/code` 返回 base64 验证码图片（在 `data`）与顶层 `uuid`，需 OCR；旧 8080 网关直接返回验证码文本。
- 8101 提交登录会跳到测试网关登录页 `https://180.101.184.99:8280/login`：账号与验证码已带过去但密码为空，需再填一次密码和本页验证码；网关登录接口 `POST /api/v2.0/security/auth/userLogin`。
- 验证码是算式题，2026-11-24 实机出现「3+4=7」「9*2=18」「8+7=15」；整页大图 OCR 不稳，可单独取验证码小图（如 `window.__cap2`）解码放大后再识别。
- 2026-12-02 agent-browser 坑：复用会话 `visitlog3014-4382d7d38d88` 不存在，当前活跃 session 是 `ztv2-6dc9db39ac91`，对不存在 session 的 open/snapshot 会静默失败；`timeout`/`head` 管道会吞掉输出（含 `--version`），去掉管道 CLI 正常；Windows shell 会把 URL 中字面 `&` 当命令分隔符，导航需用字符串拼接。

## 鉴权与提示
- 登录相关 el-message 提示约 3 秒自动消失（4 秒后再查已查不到），应一次异步 eval 完成「填码→点登录→等约 1.5s→抓错误提示」。
- 登录成功返回 `data.accessToken`；应用存在 `sessionStorage['Admin-Token']`，注入浏览器即可跳过手工登录进后台。
- 接口调用需带请求头 `Authorization: Bearer <token>`（`request.js:189`）。

## 业务路由
- 隐患处置列表路由 `/safety/electrocar/hazard`，详情路由 `/safety/electrocar/hazard/:id`。
- 路由由后端驱动（SYS_MENU）动态注入，只有 `router.getRoutes()` 能枚举全部路由。

<!-- MEMORY_FIELDS
{
  "category": "苏住房G技术",
  "name": "suzhufang_g_env",
  "source_extraction_id": "bf342007ad29444ea1bda752b5012a26",
  "version": 6,
  "memory_type": "entities"
}
-->