# 禅道缺陷 7188
禅道缺陷 7188 处理业委会选举申请新增页的连点保存验证；2026-12-03 处于 hop=3，HTTP 登录已成功并把 token 注入浏览器进入业委会选举申请页，正继续找「新增」入口做连点保存验证。

## 问题与目标
- 禅道缺陷 7188，链式任务 2026-12-03 处于 hop=3，接续交接文档第 9 节，§4 未完成项仍有效。
- 目标：完成浏览器登录并进入「业委会选举申请新增页」做连点保存验证。
- hop3 开始时加载禅道/浏览器 skill，确认本地环境与路由。

## 登录与验证码排查
- 需要重新登录，按交接文档的验证码管线处理。
- 登录方式可能为 `loginMethod=3`（走短信而非 `code`）；用 eval 检查并尝试直接调用 `userLogin`。
- 登录卡在验证码校验，用窄读查清 `code` 校验规则，并用一次 eval 查看当前 `loginMethod`。
- 验证码 OCR 不清晰，再刷新一次并走 UI 填写后登录。

## HTTP 闭环登录方案
- 为规避浏览器验证码同步问题，hop3 改用 HTTP 闭环登录，先查部署面板 API 基址并取一条 xishan-v2-g local 环境记录
- 查 `captcha-login.mjs` 的调用参数后走 HTTP 登录，再把 token 注入浏览器并进入业委会选举申请页
- `captcha-login` 无输出，改为先打一条 `/code` 请求查看返回结构
- HTTP 登录已成功，token 存于 `sessionStorage`（非 `localStorage`）；修正注入后成功进入业委会选举申请页。
- 继续 hop3：直连详情路由找「新增」入口，再连点保存验证。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7188",
  "source_extraction_id": "ce9aca5dbb0f47ea8eeee5ffe439284c",
  "peer_id": "gitlab.zhi.com-zhi-wuxi-xishan-wuguan-fe-zhi2-web-admin-h5-g-unlimited",
  "version": 3,
  "memory_type": "entities"
}
-->