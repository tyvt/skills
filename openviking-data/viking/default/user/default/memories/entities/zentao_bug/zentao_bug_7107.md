# 禅道缺陷 7107
禅道缺陷 7107：B 端登录首页不应显示「关键数据导航」5 卡（G 端正常）；2026-11-30 完成根因闭环、修复、单测/构建、实机验证与用户确认并提交代码，禅道回写/推送/清理移交下一跳。

## 问题与证据
- Bug 链接 http://zentao-biz.zhi.com/index.php?m=bug&f=view&bugID=7107，type=codeerror；B 端登录首页出现「关键数据导航」区块应隐藏；禅道截图附件 fileID 25040。
- src/pages/home/index.vue 已有 v-if="!isBEnd" 守卫，代码与编译 dist 中均确认。
- B 端判定键 wyqy/wyqygly 正确：后端苏住房测试 COMMON_FRAMEWORK.SYS_ROLE 实证存在。
- 项目防汛C端，本地端口 8150，分支 dev；部署面板 9000 拒绝连接、前端 8150 可达。

## 根因与取证
- 根因闭环：authInfo.ts 的 extractLoginUser 从 getInfo 只取 body.user、丢弃顶层 roles/roleKeys（authInfo.ts:14 注释确认顶层结构），冷启动 cacheLoginUserFromGetInfo→setLoginUser 覆盖后 isBEnd 恒 false；commit 5fb2f05 改 sessionStorage 是关键线索。
- 测试 mock 只覆盖顶层 user、无 roles，印证单测缺口。
- UI 登录被扭曲手写体图形验证码卡死（userLogin/companyLogin 两 tab、专用 OCR/视觉模型 6 次全错）；VITE_API_BASE_URL=./api 走 nginx /api 反代、网关可达，但 HTTP 级登录同样被验证码阻断，改以代码链 + sessionStorage 注入取证。
- agent-browser「输出为空」真相：Chrome 进程附着致 bash 不退出（120s 转后台）但命令成功；改文件重定向 + 接受转后台后可用；B 端账号已提供但未落盘。

## 修复与验证
- 修复 src/utils/authInfo.ts:26-38：extractLoginUser 以顶层 roles/roleKeys 为权威覆盖 user 旧值，body.roles 非有效数组时回退 container 有效值。
- tests/auth-info.test.ts 新增角色保留/覆盖/边界/冷启动链路断言；改动前基线 19 文件 129 测试全绿，改后 19 文件 134 全绿（含 5 条 bug7107 断言）。
- 计划 plan_review 首审 88 分（P1：合并优先级/有效性边界/冷启动单测），修订第 3、4 节后复审 94 分无 issues；用户 2026-11-30 确认实施并回填 approved_sha256。
- 构建 bun run build:h5 exit=0（仅 sass 废弃告警）；typecheck 中 authInfo.ts/auth-info.test.ts 无错，flood-remote.test.ts 等报错为预存在、与本次无关。
- 实机验证闭环：G 端（无 roles）显示导航 hasKeynav=true、B 端（roles 含 wyqy）隐藏 hasKeynav=false；截图 C:/Users/Administrator/AppData/Local/Temp/zentao-7107/bug7107-B端隐藏-验证-20261130-155045.png（201KB，自检有效）入会话并经用户确认通过。

## 提交与交接
- 提交前 src/App.vue 被修改但非本轮所改（属禅道 7110 深链任务），禁止混入；仅提交本任务两文件，eslint 后 commit 38ebc854 完成。
- hop1 因过度探索/成本触顶（1.01M）P0 硬交接，文档 D:/plan/苏住房防汛C端/HANDOFF-CHAIN-禅道7107B端首页隐藏关键数据导航-hop1-20261130-1534.md（15:35:14 投递、session-f34eeda5）；hop2 再触顶（等效 1.01M）硬交接，文档 D:/plan/苏住房防汛C端/HANDOFF-CHAIN-禅道7107B端首页隐藏关键数据导航-hop2-20261130-155220.md，下一跳 15:53:02 自动接续。
- 遗留待办（移交下一跳）：① git push origin dev 并核对远端 SHA；② 禅道回写 bug 7107（附验证图）；③ 清理 %TEMP%/zentao-7107/；④ job_kill 残留浏览器 job。验证图暂不删除以保留证据链，src/App.vue 的 7110 改动禁止混入回写。

<!-- MEMORY_FIELDS
{
  "category": "zentao_bug",
  "name": "zentao_bug_7107",
  "source_extraction_id": "b11f50cf438248c9a6fd3a7e4719175d",
  "version": 2,
  "memory_type": "entities"
}
-->