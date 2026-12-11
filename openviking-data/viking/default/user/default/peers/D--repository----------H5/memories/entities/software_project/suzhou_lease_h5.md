# 苏州市区租赁一件事H5（记录）
苏州市区租赁房源与租赁合同备案登记的 H5 前端项目，配合后端与 nginx 本地部署使用，仓库位于 D:\repository\苏州市区租赁一件事H5。

## 项目与构建
- 部署注册键 `suzhou-lease-h5`，显示名 `苏州市区租赁一件事H5`，仓库路径 `D:\repository\苏州市区租赁一件事H5`，房源页 `src\pages\leaseContract\stepHouseInfo.vue`；`dev:h5` 执行 `uni -p h5`，`build:h5` 与 `build` 执行 `uni build -p h5`。
- 2026-12-10 master HEAD 为 `2698c46`，有提交但无 remote/upstream，push 受阻，任务开始时工作区几乎所有文件未跟踪。
- 2026-12-10 验证构建通过，dist 独立服务于 `http://127.0.0.1:8123/#/pages/leaseContract/stepHouseInfo`。
- dist 于 2026-12-09 15:48 带 G1 注入重建（index.html 中 5 处匹配）。

## 部署与路由
- 本地部署端口 8202，前端 `http://localhost:8202/`，网关 `http://127.0.0.1:8080`，dist 根目录 `D:/repository/苏州市区租赁一件事H5/dist/build/h5`。
- nginx 片段 `D:/nginx/conf/env-sites/苏州市区租赁一件事H5-local.conf` 由 `gen_nginx_sites.ps1` 按显示名生成，在 8202 提供 dist 并将 API 路径代理到网关；`nginx -t` 以 prefix `D:/nginx`、配置 `D:/nginx/conf/nginx.conf` 通过。
- 因 WAF 拒绝 XFF=127.0.0.1 返回 502，配置清除 `X-Forwarded-For`；`/api/v2.0/` 与 `/api/v3.0/` 身份重写保留前缀（去除会返回 405）；`/zhi2/`、`/zhi2-dev/`、`/zhi2-test/` 代理到网关；SPA 回退用 `try_files $uri $uri/ /index.html`。
- 2026-12-09 nginx 曾宕机（curl 8202 HTTP=000），重启后 HTTP=200 且标题正确；8090 端口不属于本仓库。
- `src/pages.json` 第 9-20 行注册 12 个 leaseContract 页面：index、selectIdentity、propertyVerify、stepHouseInfo、stepLeaser、stepTenantry、stepAnnex、detailLeaser、detailTenantry、certificate、addPersonInfo、repeatRecord；房源路由 `/pages/leaseContract/stepHouseInfo`，仓库无登录守卫，`src/api/leaseContract.js:3` 前缀 `/leaseContract/c`，按登录态隔离且前端无 userId。

## 接口与表单
- 房源信息页 `房屋用途` 默认 `住宅`；`共有人信息` 默认 `否`，隐藏 `产权核验信息` 卡片。
- 共有人选择器是 `uni-picker`，选项为 `是` 和 `否`。
- 房源信息页保存确认弹窗按钮为 `继续填写` 和 `确认`；`确认` 跳转到 `../home/RentalHome.html`。
- propertyVerify 页步骤为 `产权核验`、`房源信息`、`租赁信息`、`双方信息`、`附件提交`，并有可点击的 `下一步：房源信息`。
- propertyVerify 产权信息卡片含 `行政区域`、`产权证类型`、`产权证书编号`、`产权人姓名`、`产权人证件号`；观察默认值为 `姑苏区` 和 `不动产权证`，占位符为 `请输入产权证书编号`、`请输入产权人姓名`、`请输入18位身份证号`；提示文案为 `出租人须为不动产权证书记载的产权人本人；代为出租的，需另行上传授权委托书` 和 `校验后全程加密传输、页面脱敏展示`。

## 样式与布局
- 2026-12-10 起 Tailwind 已从 CDN 内联配置迁移为独立的 `tailwind.config.js`、`postcss.config.js`、`src/styles/tailwind.css`（详见租赁H5环境/tailwind_setup）；间距令牌 page-margin=12px、card-gap=12px、card-padding=16px 保持有效。
- index.html 加载 Google 字体 Mulish、Instrument Sans、Source Code Pro，并设置 `input, textarea { caret-color: transparent; }`；Material Icons 已由本地 `AppIcon.vue` 组件替换。
- App.vue `.app-root` 为透明块容器；各页面根元素自行控制布局与背景 `max-w-[390px] mx-auto`；备案首页卡片使用 `px-page-margin`、`rounded-md`、`border border-light-outline-variant/50`、`p-card-padding`，`发起备案申请` 按钮打开身份选择弹窗。

<!-- MEMORY_FIELDS
{
  "category": "software_project",
  "name": "suzhou_lease_h5",
  "source_extraction_id": "f4d2e56671bc4083bee0377e6e5cb377",
  "peer_id": "D--repository----------H5",
  "version": 10,
  "memory_type": "entities"
}
-->