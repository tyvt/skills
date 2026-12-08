# zhi2-web-admin（苏住房G）
苏住房G 后台管理前端。

## 仓库与环境
- 本地仓库根 `D:/repository/苏住房G`（Windows）；本地站点端口 8101；`vite.config.js` 主检出构建输出到仓库根 `dist`，对应本地 nginx 站点（2026-11-14 确认候选站点 HTTP 响应与 worktree 构建一致）。
- 导航栏组件 `src/layout/components/Navbar.vue`；视觉回归用例 `e2e/home-v2/navbar-visual.spec.mjs`，整图验收阈值相似度 99.5%；调整视觉候选时真实 `meta.icon` 优先于标题兜底。
- 子模块主检出在 `develop/v2.6.2-suzhufang`（非 detached）；2026-11-24 起点快照：父仓 dirty=5、子模块 dirty=7 与本任务无关不得触碰，`screen-motion` worktree 不动，behind=1；bug 6941 交付时 behind=5，曾 stash 全部脏文件 `pull --rebase` 后恢复（进入的提交未触及这些文件）。
- 登录接口 `/security/auth/userLogin`（username/password/code/uuid）；管理端账号 {{ov_privacy:default:viking://~/privacy/credential/deploy_env-huishan-g-dev#/values/username}}；图形算术验证码（2026-11-24 为 `6 * 9 = 54`，刷新后 `7 - 7 = 0`）；密码前端加密，用 agent-browser 读图后填账号密码并 JS 点击（按钮被遮罩时改 Enter 提交）；验证码图片 src 曾为 `base64,undefined`，刷新页面即恢复；被拒的验证码是过期图，需先在验证码图上刷新再重试。 Em 2026-12-07 02:52 o captcha era `4*1=4`; o script solve-captcha não produziu saída, então a forma confiável é salvar a data URL base64 em arquivo, decodificar para `/tmp/captcha.jpg` (caminho Windows `C:\Users\Administrator\AppData\Local\Temp\captcha.jpg`) e ler com read_image + modelo de visão (duas análises concordaram). Em eval, use aspas simples por fora e aspas duplas por dentro (o shell remove aspas simples aninhadas); funções de seta causam SyntaxError, use expressões simples.
- 侧栏菜单项点击常被 `.menu-title--text` 遮挡且 `--force` 无效，可直接 navigate 目标 hash 路由。
- 2026-12-07 environment config: project `suzhufang-g` exposes local=8165, dev=8166, test=8167 (all on `http://localhost`); the "gusu test" environment resolves to `suzhufang-g/test` on port 8167, que recusou conexões em uma checagem anterior em 2026-12-07, mas esteve acessível na sessão 02:52-02:55 (login e página de reembolso carregaram).
- On 2026-12-08, http://localhost:8167/#/login?redirect=%2Findex is the workable local frontend entry (page title "ST维修资金-苏住房智慧物业ST", tabs 用户登录/机构登录, username/password/captcha fields).
- On 2026-12-08, the bare `agent-browser` alias intermittently failed with EXIT=126; invoking its `.cmd` wrapper by full path works (it launches `agent-browser-win32-x64.exe`).

## 构建与提交
- 提交必须在隔离 worktree 中完成；基线构建与后续验证在原仓库根用同一套已装依赖运行（隔离 worktree 的依赖布局可能命中不到项目 Vite，基线构建 1 秒内退出不是源码错误）。
- Vite 把父仓库目录当作 `env` 与 `dist` 根，隔离 worktree 必须保留完整父仓结构；构建日志静默 120 秒仍可能在运行并能正常完成，不要重跑。
- ESLint 需在子模块工作目录用相对路径运行，绝对路径会报 `@/` alias 解析失败。
- 候选与正式构建都设绝对 staging `outDir`，staging 全量 E2E 与版本校验通过后才替换正式 `dist`，失败或扫到测试标记时恢复备份；测试模式构建（`npm test`）经 watchdog 后台执行并用临时目录存状态日志。
- E2E 经一次性 watchdog 包装，用 UI helper 在 `finally` 中停用再恢复原配置；验收须覆盖空权限、双向滚动、激活项可见性与测试标记扫描。

## 缺陷交付
- 任务 2468（导航栏视觉改版）细节见 `task2468_navbar_visual` 实体。
- Bug 6899（大屏实时报表 hover 详情卡）：2026-11-24 实机验证通过、截图入会话并经用户确认，禅道回写 resolved/fixed，指派人由 tiany 改为 lichandan，action comment 以真实带图 HTML 开头，附件 fileID=24101，事务已提交。
- Bug 6941（防台防汛隐患列表操作按钮）：2026-11-24 修复、实机验证、提交推送并完成禅道回写（resolved/fixed，resolvedBy=tiany，assignedTo=lichandan，附件 fileID=24190），细节见 `hazard_bug_6941` 实体。
- Bug 5239（业委会选举表决详情页行政区域）：2026-11-25 修复为精确区县（东城区）、实机验证经用户确认，子模块 `1683d89f2` 与父仓 `2b477d0` 已推送，禅道回写 resolved/fixed（附件 fileID=24286），细节见 `zentao_bug_5239` 实体。
- Bug 6953（街道/社区全称置于简称之前）：2026-11-25 改三个 Vue 文件共 6 处字段顺序，ESLint 与基线/改后 build 均通过，实机三页 DOM+截图验证经用户确认并选「提交并推送」，验证图上传禅道 fileID 24298/24299/24300；成本 1.01M 触发 P0 交接，禅道回写、子模块提交推送与清理留待 hop2，细节见 `zentao_bug_6953` 实体。
- 禅道 2788（新增按钮权限字符）交付链见 `zentao_2788` 实体。
- 2026-11-25 ZenTao 2730 (monthly report sticky-header rework): stale dist caused a false double-scroll; rebuilt and redeployed to nginx 8101 with live verification passing all three checks, but the verification gate was aborted so no commit/push/ZenTao write-back was done; handed off to hop3. Details in `zentao_bug_2730` entity.
- 2026-11-30 禅道 7099（巡查记录样式优化）：在 `detail.vue`/`HazardDialog.vue` 实施 4 处改动并经 agent-browser 实机验证，ESLint 与 `npm test` 通过；3 张 1256×2400 全屏图覆盖 5 项诉求并经用户确认通过，P0 成本交接至 hop2 待提交推送、禅道回写与清理，见 `zentao_bug_7099` 实体。
- 2026-11-30 禅道 7097（安全台账页面样式问题，severity=4）：链 bug7097-electrocar-style 在 hop4 完成 resolved/fixed 回写（resolvedBy=tiany，assignedTo=lichandan，附件 fileID 25023/25024/25025，action id=102324）与临时产物清理，链路终止，见 `zentao_bug_7097` 实体。
- 2026-12-07 bug 7300 (refund interest calculation) investigation: the "退款利息计算" button is in `src/views/maintenance/refundNotice/components/RangeTable.vue:5`, rendered when `bizState == '0'`, disabled when `!selection.length`, and clicking it sets `showInterestDialog = true`; `RefundInterestDialog.vue` in the same directory renders the dialog (`header="退款利息计算"`) and receives `refundApplyId` plus `refundIds` mapped from selected rows' `refundId`; the component is named `RefundRangeTable` (module `maintenance`, business `accountRefund`, primaryKey `refundId`). Em 2026-12-07 02:52-02:55 reproduziu-se a condição prévia: após login em `http://localhost:8167/#/`, navegou-se para `http://localhost:8167/#/maintenance/refund/refund/2129752015769251841?formMode=view` (título ST维修资金-苏住房智慧物业ST); ao selecionar linhas de reembolso, o botão 「退款利息计算」 mudou de disabled para enabled; o resultado do clique no botão não foi obtido nesta sessão.
- 2026-12-08 maintenance list blank-page fix: removed `:sort-order` and `:on-sort` bindings from `zs-table-column` in `src/views/maintenance/dispatch/index.vue` and `src/views/maintenance/budget/index.vue`, leaving only `v-bind="column"`; a global grep of `:on-sort=`/handleRemoteSort found only dispatch, budget, and BankAccountTable (which defines its own methods legitimately), so only those two files needed changes. Plan `D:\plan\苏住房G\6f2875f874e9.md` passed review 88/100 (P0=0, approved_sha256=917174b31c4284a50bbe5641da1cef8cd784a4191edb7fcaf6077ced80a64b8f, approved_version=1) and the user confirmed "确认实施 (推荐)"; eslint exit 0 and Vite build exit 0 with only Sass @import deprecation warnings. Real-browser verification stayed blocked (external URL ERR_BLOCKED_BY_CLIENT, captcha/login session unstable), no screenshots were produced, so commit/push and ZenTao writeback remain pending and the reviewer's P1 item to check dispatch remoteSort columns and the sort-click path is unverified.

<!-- MEMORY_FIELDS
{
  "category": "项目",
  "name": "zhi2_web_admin",
  "source_extraction_id": "be08b2412b694b85a681f91dffd3b343",
  "peer_id": "gitlab.zhi.com-zhi-suzhou-shiqu-suzhufang-fe-zhi2-web-admin-h5-g-unlimited",
  "source_extraction_ids": [
    "5d0db96366bc468f84e203438485ba92",
    "707754838db84be486464e18fa56198a"
  ],
  "version": 26,
  "memory_type": "entities"
}
-->