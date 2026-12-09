# 禅道缺陷 7121 切换区域后房屋未更新
禅道缺陷 7121 于 2026-12-01 hop3 闭环：切换物业区域后报修/报事页「所在房屋」已验证更新到新区域，提交推送、禅道回写与产物清理完成。

## 问题与修复
- 缺陷：A 区切到 B 区后打开「我要报修/我要报事」，提交页「所在房屋」仍显示旧 A 而非 B。
- 根因在 `submit.vue`；四处编辑新增 `loadedComplexId`、`houseReqSeq`/sequence 竞态防护，`onShow` 用 `loadedComplexId` 判断区域变化、清空旧房屋/小区/设施字段并对新区调用 `getHouseList(currentComplexId)`。
- 旧记录行锚点 `submit.vue:533-565`、`submit.vue:290-307`；核对 diff hunk `176-180`、`284-323`、`531-565`。
- 不重跑已完成的禅道取证、附件图片识别、根因定位或构建；计划 `approved + human_confirmed`，基线/改后 `npm run build` 均 `BUILD_EXIT=0`，hop3 另跑基线 `npm run build:h5` 且 `BUILD_EXIT=0`。
- 实际 git：仅 `submit.vue` 改动、`bun.lock` 未跟踪；文档要求 `submit.vue` 加 `user.js:241-244` 但 `user.js` 干净，`$patch/$subscribe` 早于 HEAD `ea6c0be`，HEAD 只改 bug7120 退出登录/import，真实改动仅 `submit.vue`（+37/-2）。

## 环境与验证
- agent-browser 原生 exe 0.43.0 与 token 就绪；临时产物存在；登录态是 localStorage key `user`（整段 state：`token/projectId/selectedComplex`），Pinia 无持久化插件。
- JWT 含 `userId=2070049791839645696`、`userName=601117997`、`terminalType=B`；token 有效，profile API HTTP 200，对应用户李翠萍。
- 账号有 9 个可切换区域；A 区昆山绿城玫瑰园（`projectId=2100839270095360001`）房屋为「绿城玫瑰园-1幢-1-1室（1、2） / 绿城玫瑰园一区1幢」，与禅道附件一致，为确定复现场景。
- 注入式 submit 页生成有效非空全页截图（1256×1676）但「所在房屋」为空（「请选择您所在的房屋」），不是通过证据；原因是 agent-browser open/hash change 不能驱动 uni-app page-stack `onShow`，注入登录态保持房屋列表为空，XHR/fetch hook 未捕获房屋请求。
- 用户建议真实 UI 登录并点击卡片/返回；`ui-login.mjs` 用账号/密码/验证码三个登录输入与 `img[2]` 的 `data:image/jpeg;base64` 验证码图，CLI `node solve-captcha.mjs <image> --json` 可识别；内置识别器报 `Unexpected end of JSON input` 后改用网关 OCR，验证码文本需算术归一（`2*1=?`→2、`9+2=?`→11），uni-app 输入需原生 setter 加 `input` 事件触发 `v-model`，`type`/`fill` 无效。

## 交付与收尾
- 真实 UI 登录到达 `/pages/home/index`，`user` state 长度 42129；导航路径 home → `issue/index?orderType=1|2`（报修/报事）→ add 页 → `submit.vue`。
- 验证通过：A 区显示「绿城玫瑰园-1幢-1-1室」，B 区显示「新江路138号嘉樾时代花园1幢1001室」，切换区域后「所在房屋」正确更新；前端验证门为硬门，无有效证据图和用户确认禁止提交/回写。
- 截图自检非空清晰并 present/内嵌：`C:/Users/ADMINI~1/AppData/Local/Temp/zentao-7121/house-A-20261201-094636.png`、`C:/Users/ADMINI~1/AppData/Local/Temp/zentao-7121/house-B-20261201-094647.png`；虚线时间戳复制为严格 `YYYYMMDD-HHMMSS` 文件名；用户确认「验证通过 + 提交推送 + 禅道回写」，禅道任务免二次问。
- 提交前 eslint 报错 `218:39`、`379:71` 是既有 arrow-parens 问题不在 diff hunk；提交 `fbef270 fix(bug7121)` 仅含 `src/pages_facility/repair/submit.vue`（+37/-2），推送 `origin/main-suzhufang`，本地与远端 SHA 一致，独立仓库非子模块，未提交 `bun.lock`、`env`、`.env`、`public`、`version.json`。
- 禅道 DBX 回写：`zentao-resolve.mjs` 生成 comment 文件与双图 attach 事务，`session/begin`、`UPDATE zt_bug`、`INSERT zt_action`、`UPDATE zt_file` 成功并复核；从 active/assignedTo=tiany/product=36/project=141/execution=142 改为 status=resolved/resolution=fixed/resolvedBy=tiany/resolvedDate 已设置/assignedTo=lichandan，`files=25129,25130`（A=25129、B=25130）；P0 硬交接于 1.01M 超过 1.00M，hop2/hop3 文档分别为 `HANDOFF-CHAIN-bug7121切换区域后所在房屋未更新-hop2-20261201-0920.md` 与 `HANDOFF-CHAIN-bug7121切换区域后所在房屋未更新-hop3-20261201-0947.md`，`$TEMP/zentao-7121` 删除、无项目产物除未跟踪 `bun.lock`、job_list 清理、链路无下一跳。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7121",
  "source_extraction_id": "d7f736293115424eb1da54f9a8fa02e5",
  "version": 8,
  "memory_type": "entities"
}
-->