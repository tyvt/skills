# 禅道缺陷 7442 修改决策按钮无响应
禅道 bug 7442 是锡山物管 C 端「一般表决」→「我的决策」详情页底部「修改决策」按钮点击无响应、无报错的缺陷；截至 2026-12-10 hop2 已完成代码改动与构建/静态核对，用户已授权提交推送并回写禅道。

## 基本信息
- 链接：`http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7442`；标题：【锡山物管】C端，一般表决，我的决策点进详情，底部的"修改决策"按钮点击无反应。
- type=codeerror、severity=2、pri=2、openedBuild=trunk、project=204、product=22、execution=205、module=602、story=1596。
- status=active（as of 2026-12-10）；打开人 zszhangguojian、指派 tiany（均 2026-12-09 19:49:07）；deadline=2026-12-10；`zt_action` 仅 opened+assigned，无备注。
- 工作仓库 `D:\repository\无锡锡山业主决策H5`，主检出 `main-feature-v2`，HEAD `8e634a1`，开工快照 dirty=1（`?? ({id` junk）；hop1 已清理 `({id`、`.task-state`，无残留后台 job；禅道查询/回写走「新禅道」DBX，老禅道库禁写。

## 证据与根因
- 截图 file 26548、26549（image.png）缓存于 `D:\禅道附件\bug\7442\file26548_image.png`、`file26549_image.png`，勿重下；图1为花海家园「一般表决20261209测试10」表决概览含「我的决策」「修改决策」；图2为「我的决策」详情（最近一次决策=同意、测试业主、2026-12-09 19:45:49、底部「修改决策」）。
- 浏览器复现失败：部署面板 `xishan-owner-h5/local`（8194）停在 `src/pages/common/login`「正在自动登录...」无表单；登录依赖灵犀 SSO（`src/pages/common/login.vue:23-38`）。
- 根因：`src/pages_ownerV2/decision/common/DecisionResult.vue:22-27` 内联 @click 直接拼绝对路径 needToKnow，`:93-100` onLoad 未接 decisionType；入口 `src/pages_ownerV2/decision/index.vue:125-135` 未传 rangeId 致 `rangeId=undefined`，`src/pages/components/AgreementPage.vue:40-47` 已显式过滤 `'undefined'`；`src/utils/index.ts:57-64` goto 仅薄封装无 fail 回调，`src/utils/ui.ts:1-7` showToast 可用。
- ZsButton（`src/components/ZsButton/ZsButton.vue:2-8`）emit click；selectMaintainResult（`src/api/autonomy.ts:36-42`）、getConfigKey（`src/api/system.ts:4-9`）。
- 基线 build 与改动后 build 均 EXITCODE=0（仅既有 svg WARN，无预存在编译错误）；产物 `dist/assets/pages_ownerV2-decision-common-DecisionResult.eae56cc5.js` 含新处理器、undefined 守卫和 fail 回调（console.error+showToast），基线产物 `0760fef1.js` 的 handler 编译为 goto、路由已注册。

## 修复计划、确认与验证
- 计划 `D:\plan\无锡锡山业主决策H5\2baeb7c4bce6.md`：plan_review PASS（approved_sha256=`9050e82a608aa1882639bc3519ec33c5174aad42893c1df1b6d1921771f5c305`，approved_version=1）；2026-12-10 经 ask_user_question 先确认「确认实施」+「先实施+静态核对，暂不提交」，hop1 回填 status: approved、human_confirmed: true、approved_sha256、approved_version: 1。
- hop1 方案已完成：DecisionResult.vue 新增 onUpdateDecision（type 取 `detailInfo.decisionType || entryDecisionType.value`；清理 rangeId/type，undefined/空值不拼 URL；uni.navigateTo 加 fail: console.error+showToast），模板 `:22` 改 @click="onUpdateDecision"，新增 import { showToast } from '@/utils/ui'、const entryDecisionType = ref('')，onLoad 增 entryDecisionType.value = options.decisionType；文件锚点：`:22` 模板、`:28-36` imports、`:66-70` entryDecisionType、`:92-110` onUpdateDecision、`:112-117` onLoad。
- 验收：点击「修改决策」跳 `/pages_ownerV2/decision/needToKnow`，URL 不含 `type=undefined` / `rangeId=undefined`，失败有可见 toast；hop2 又选择「静态核对即终验，直接提交回写」覆盖此前暂不提交，授权提交、推送、回写禅道 7442；实机验证未执行（灵犀 SSO 阻塞），回写注明该原因。

## 交接与约束
- chain_id=禅道7442修改决策按钮无响应；hop=2；不设 maxHops、不标最后一跳；交接文档 `D:\plan\无锡锡山业主决策H5\HANDOFF-CHAIN-禅道7442修改决策按钮无响应-hop2-20261210-085000.md`（hop1 文档为 `D:\plan\无锡锡山业主决策H5\HANDOFF-CHAIN-禅道7442修改决策按钮无响应-hop1-20261210-084306.md`）。
- 链路终止条件只看未完成项是否清空、目标是否达成，不受跳数限制；未完成项：提交+推送代码、回写禅道 7442（comment 必须附验证图/视频，无图不得回写）、清理过程产物。
- 硬约束：`dsh-plan-gate` 禁止未确认前 edit/write 生产代码；前端验证门（P0）无截图/录屏且用户未确认禁止提交/推送/回写；禅道任务免二次问（验证通过后直接提交推送+回写，除非明示暂不提交）；用户指定 worktree/目录是硬约束，不进/不改/不合并他人 worktree。
- 坑：`mcp__openviking__search` 曾因 Ollama Connector closed 失败改本地 grep/read；`ops_inspect_local_file`/`ops_glob` 对 `C:\Users\Administrator\.dsh\skills\...` 报 PATH_RESTRICTED，勿用 shell 绕过；agent-browser 会话 `bug7442-11b603456a1d` 曾漂到 ntp.msn.cn，复现需重开 localhost:8194；勿全仓 grep（已缩到 `src/pages_ownerV2/decision`）。


<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7442",
  "source_extraction_id": "6d3f1ab31a48494195cc8f20877115d4",
  "version": 3,
  "memory_type": "entities"
}
-->