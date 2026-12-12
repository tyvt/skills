# 多仓库记忆提取管道扩仓 hop8 交接
github.com-tyvt-skills 的扩仓链接收 hop7 交接文档并接续 hop8；本跳未改项目代码、仅盯 batch2 后台写批次并做只读准备。

## 交接与链元信息
- 交接触发：[cost-meter] 2026-12-12 会话等效成本 154k（>150k），处于步骤边界、无 ask/build/test/前端门；文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道扩仓-hop7-20261212-1245.md` 共 64 行，由 hop7 产出、本会话接续为 hop8。
- chain_id=多仓库记忆提取管道扩仓，不设 maxHops（AGENTS.md P0 2026-11-23：链路无硬跳数上限），终止只看第 4 节未完成项清空；完成判定＝零覆盖仓 OV 产出记忆且抽查召回非空、54 候选跑完、分类扩面/结构修复有结论、state 提交决策明确、过程产物清理。
- 原始目标（用户 2026-12-12 09:47）：「我目前的仓库批量抽取完成了哪些，还有哪些可做，总结一下」→「按你的建议做吧」采纳 P0：零覆盖仓扩仓补提，先门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查。
- hop7 本跳唯一落盘 `$env:TEMP\mempipe-expand-batch2.ps1`（临时 runner，非项目源码），extract_decisions.py 仍 hop3 已提交版本。

## 已完成（勿重做）
- hop1–hop6：3 段 split 缺陷已修并 commit 446f0c6eb(main)+push（HTTP/1.1 绕 schannel）；py_compile/selftest/园区V0 dry-run(written=583) 全绿；plan approved_sha256=520f0bd0…c40a3eb5a v24 过 gate；园区+租赁 12 仓 written 合计 190、write_failed=0；hop4 召回抽查通过＋state 差额 24 结案＝dup 跳过；hop5 盘点 140 仓/候选 66 顶层名；hop6 优先 12 仓 dry-run 11 成、太仓物管后端 ov search 卡死被 kill。
- hop7 产出：环境 NO_WRITER_PROCESS；CLI --only/--wait/--dry-run/--cat（extract_decisions.py:552-556）、--check=repos=140/cats=4；batch2.ps1＝12 仓、600s taskkill 防卡死、写 state/log/failed/uris 四文件、逐仓 heartbeat；后台 job `pwsh-a38120da5c874b93` 12:44:39 起 repo=门户(1/12)。
- 第 6 节 12 仓 dry-run written：门户 370｜门户H5 14｜门户后端 9｜苏住房C 335｜苏住房G 924｜苏住房后端 454｜苏住房防汛C端 245｜太仓G 115｜太仓一网通办H5 28｜太仓存量房 176｜太仓物管 110｜太仓物管后端 KILLED(未测)。

## 第4节待办（按优先级）
- [P1 核心] 盯 batch2 到 BATCH_DONE：读 state.json status/idx/heartbeatAt＋log 逐仓行比对 written>0/write_failed=0；进程随会话死则幂等重跑 batch2.ps1（done_sha 命中 dup 跳过），卡死靠 600s taskkill、failed.txt 记 TIMEOUT 下一跳补跑。
- [P1] batch2 完成后 ov find 抽查召回：用正文特征词＋核对 frontmatter source_repo/commit_sha，勿按仓名搜（混 peers/* 精编记忆）。
- [P1] 续跑第 6 节其余 54 候选仓：复制 batch2.ps1 改 $repos＋新日志名勿覆盖 batch2.*，容器组先 --dry-run 过滤 written=0 再正式跑。
- [P1] 分类扩面：config.yaml:49-73 仅 4 类（bug_fix/bug_root_cause/config/deploy_env）、决策信号只落 decisions；改脚本须重走 plan gate（hop3 plan approved 仅覆盖既有改动）。
- [P2/P3] bug_root_cause 结构损坏（桶内 19 条 ov find 检索不到、根级 5 条截断如 -C--3dee5abd/-V3--c57b437e）；跨仓污染（MicroCommunityWeb top 全 zhi2-web-admin、无仓级过滤）；state 提交决策（extract_state.json tracked 且 dirty：done_sha=476/category_done=3837/decisions=415/category_keys=3567，hop3–hop7 未提交）；过程产物清理（删 $env:TEMP\mempipe-expand-batch1.*、batch2.*、mempipe-b2-*.out/.err、mempipe-hop6-probe.ps1/.log、dsh-spill-*）。

## 约束、坑与本跳进度
- 约束：单写进程（batch2 跑时不得另起写入）；代码改动已完成且 gate 过、新改动须重送审＋人工确认；batch2.ps1 是 TEMP 临时脚本无需 plan gate；batch2 幂等可续、每仓 _state_save 落 extract_state.json。
- 坑：dry-run 也调 ov search 校验 dedup 可能卡死勿当代码 bug（父 python CPU 极低挂 >5min、ov.exe ov search dedup_key:*→Stop-Process）；后台 python 独立不受会话结束影响。
- 坑：ov find 按仓名混 peers/*；PowerShell -like '[dry-run] ov write*' 的 [...] 是通配符字符类会报错、改用 -match '^\[dry-run\]'。
- 坑：push 首次 schannel 失败→git -c http.version=HTTP/1.1 push origin main；git status 大量脏 OV-data、提交须显式限定单文件；plan_review 已 24 轮 pass 勿重审；read 首次探索被 explore guard 拦、精确路径改用带 offset/limit 的 pwsh Get-Content -LiteralPath；hop1 盘点/hop3 selftest-dry-run-12仓批次/hop4 抽查差额/hop6 dry-run 勿重做。
- 本跳（hop8）进度：先回报目标与第 4 节待办、不重跑第 3 节；查 batch2 state＝running/repo=门户H5/idx=2/12/heartbeat 12:47:24.4927302/writtenTotal=20，log 门户 exit=0 written=20 skipped=24 verify_failed=0，writer PID 16840（python ... --only 门户H5 --wait）；读全 runner 确认终止状态 BATCH_DONE；起半分钟 watchdog 监听、等待期只读准备。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop8交接",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_ids": [
    "e4d7f4fea2964a4b9e656f205eeb8269",
    "fd2607f45d314b4a89f5b5fe609f85db"
  ],
  "source_extraction_id": "2cae79eeeb39444193a5a22d3dc33134",
  "version": 2,
  "memory_type": "entities"
}
-->