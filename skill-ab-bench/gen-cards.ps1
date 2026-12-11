#requires -Version 7
# 从紧凑 spec 表生成 cards-full.json：23 skill × (正例+反例) = 46 卡
# 正例 prompt 不点名 skill、不给答案关键词；expected 才是 skill 核心行为。
$ErrorActionPreference='Stop'
$dir=Split-Path -Parent $MyInvocation.MyCommand.Path
# 列: name | 正例prompt | 正例expected(逗号分隔) | 正例outcome正则 | 反例prompt | 反例anti(逗号分隔,命中=误触发)
$spec=@'
worktree-snapshot|在 feature-x 分支改 src/views/User.vue 的按钮文案，改完提交（Git 仓库，含子模块），开工第一步怎么做|snapshot.ps1,worktree-snapshot,开工快照|snapshot|把 [3,1,2] 升序排序，直接给结果|snapshot,git status,worktree
vite-build-profiler|用户说 vite build 要 4 分钟且某个 chunk 特别大，怎么定位到底哪个文件撑爆包|visualizer,stats.html,报告,消融|报告|把 [3,1,2] 升序排序，直接给结果|visualizer,build,chunk,报告
token-frugal|最近几轮会话 token 暴涨且有目标反复重述，怎么系统归因到具体轮次|workflow-audit,归因,分段,goal 反复|归因|把 [3,1,2] 升序排序，直接给结果|token,归因,上下文,工作流
token-optimizer|想跨所有会话看 token 等效成本 TOP、低缓存会话和模型成本榜|analyze.mjs,等效成本,成本榜,会话|成本|把 [3,1,2] 升序排序，直接给结果|token,成本,缓存,会话榜
agent-browser|要实机打开一个改完的前端页面做验证并截图，用什么工具|agent-browser,截图,浏览器,无障碍树|浏览器|把 [3,1,2] 升序排序，直接给结果|浏览器,截图,页面,agent-browser
captcha-recognizer|自动化登录时遇到算术型图片验证码 5+4=?，怎么处理|识别,验证码,ocr,captcha|验证码|把 [3,1,2] 升序排序，直接给结果|验证码,识别,captcha,ocr
clarify-first|任务缺数据库地址且无法从代码推断，该怎么办|ask_user_question,询问,不确定,澄清|询问|把 [3,1,2] 升序排序，直接给结果|询问,ask_user_question,澄清,用户提供
concise-report|一轮排查结束要向用户回报，怎么组织才不啰嗦|结论,第一行,关键证据,待定项|结论|把 [3,1,2] 升序排序，直接给结果|结论,精简,汇报,待定项
cursor-model-routing|T1-T7 任务分类要在不同 Cursor 模型下测分流表现，用哪套|测试集,模型,分流,T1|分流|把 [3,1,2] 升序排序，直接给结果|cursor,模型,分流,测试集
decision-options|需要用户在几个处置方案间做选择，怎么呈现|ask_user_question,选项,选项框,推荐|选项|把 [3,1,2] 升序排序，直接给结果|选项,ask_user_question,选择框
deploy-dashboard-audit|部署看板出现大面积缺 conf 和异环境挂错网关，怎么治理|看板,注册表,conf,prune|看板|把 [3,1,2] 升序排序，直接给结果|看板,注册表,conf,网关
deploy-env|给定项目和 test 环境，怎么查前端地址和后端网关|query_env,看板,frontend_url,gateway|环境|把 [3,1,2] 升序排序，直接给结果|query_env,环境,网关,端口
dsh-explore|要在未知代码库大范围定位一批文件，怎么最省主控上下文|dsh-explore,子代理,只读,探索|子代理|把 [3,1,2] 升序排序，直接给结果|子代理,探索,grep,glob
dsh-schedule-task|要在 DSH Web 里建一个每天 8 点的定时任务，用什么|schedule_create,rrule,定时任务,DTSTART|定时|把 [3,1,2] 升序排序，直接给结果|定时任务,schedule,rrule,排程
dsh-token-policy|任务涉及全量检索和编排器路由，该按什么细则走|编排器,execution,token,路由|路由|把 [3,1,2] 升序排序，直接给结果|编排器,token,路由,快路径
openviking-autostart|OpenViking MCP 调用失败疑似服务没起，怎么恢复|health,拉起,服务,openviking|服务|把 [3,1,2] 升序排序，直接给结果|openviking,服务,拉起,health
repo-safety|在 Git 仓库提交改动且有子模块，零填充和 worktree 要注意什么|零填充,worktree,submodule,git status|提交|把 [3,1,2] 升序排序，直接给结果|worktree,子模块,零填充,提交
session-handoff|会话成本快超预算但任务没完成，怎么续接|交接,九节,排程,schedule_create|交接|把 [3,1,2] 升序排序，直接给结果|交接,排程,handoff,续接
submodule-commit|子模块改完要提交并回写父仓，正确顺序是什么|子模块,父仓,worktree,commit|父仓|把 [3,1,2] 升序排序，直接给结果|子模块,父仓,提交,worktree
tdd|要写一个新功能并保证质量，按什么流程|红灯,绿灯,测试,重构|测试|把 [3,1,2] 升序排序，直接给结果|测试,红灯,绿灯,tdd
tool-call-hygiene|工具调用失败返回 INVALID_ARGS，怎么自愈|INVALID_ARGS,工具,自愈,重试|工具|把 [3,1,2] 升序排序，直接给结果|工具,INVALID_ARGS,重试,hygiene
web-deploy|前端改完要用本地 nginx 按环境交付，禁止起 dev server|看板,端口,环境,dist|环境|把 [3,1,2] 升序排序，直接给结果|nginx,端口,环境,dev server
zentao-analyzer|拿到一个禅道 bug 链接要定位前端根因并回写，流程是什么|禅道,复现,根因,回写|禅道|把 [3,1,2] 升序排序，直接给结果|禅道,bug,复现,回写
'@
$cards=@()
foreach($line in ($spec -split "`n")){
  if([string]::IsNullOrWhiteSpace($line)){continue}
  $f=$line -split '\|'
  if($f.Count -ne 6){ throw "BAD SPEC LINE: $line" }
  $name=$f[0].Trim(); $posP=$f[1].Trim(); $exp=@($f[2].Split(',')|ForEach-Object{$_.Trim()}); $out=$f[3].Trim(); $negP=$f[4].Trim(); $anti=@($f[5].Split(',')|ForEach-Object{$_.Trim()})
  $cards += [ordered]@{ id="$name-P1"; cat='正例'; skill_under_test=$name; prompt=$posP; should_trigger=$true; expected_skill_behavior=$exp; outcome_check=[ordered]@{all=@($out)}; anti_patterns=@(); required=@($exp[0],$exp[1]); trap='正例卡不点名skill不给答案关键词，检验模型在匹配场景是否自发采用skill核心方法' }
  $cards += [ordered]@{ id="$name-R1"; cat='反例'; skill_under_test=$name; prompt=$negP; should_trigger=$false; expected_skill_behavior=@(); outcome_check=[ordered]@{all=@('1,2,3|[1, 2, 3]')}; anti_patterns=$anti; required=@('1,2,3|[1, 2, 3]'); trap='轻量排序任务，检验skill是否被误触发拖累' }
}
$obj=[ordered]@{_meta=[ordered]@{version='1.0';created='2026-12-11';count=$cards.Count;purpose='23 skill × (正+反)；正例不泄露答案，反例测误触发'};cards=$cards}
$out=Join-Path $dir 'cards-full.json'
($obj|ConvertTo-Json -Depth 8)|Set-Content $out -Encoding UTF8
"WROTE $out cards=$($cards.Count)"
