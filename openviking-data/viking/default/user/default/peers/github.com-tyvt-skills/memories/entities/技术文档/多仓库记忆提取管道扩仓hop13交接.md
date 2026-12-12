# 多仓库记忆提取管道扩仓 hop13 交接
github.com-tyvt-skills 的扩仓链接收 hop12 交接文档后接续 hop13，按第 9 节回报目标与待办，监控 batch2 至 idx=11/12 后因成本触顶（154k）在干净步骤边界硬交接 hop14，未改项目代码且未起第二个写进程。

## 链信息、目标与判定
- chain_id=多仓库记忆提取管道扩仓，hop=13（由 hop12 交接文档产出，下一跳 hop14）；不设 maxHops（AGENTS.md P0 覆盖 skill 默认 10），终止只看第 4 节待办清空，未完成即继续不停跳。
- 原始目标（用户 2026-12-12 09:47）：「我目前的仓库批量抽取完成了哪些，还有哪些可做，总结一下」→「按你的建议做吧」采纳 P0：对零覆盖仓扩仓补提，先门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓在 OV 产出记忆文件且抽查召回可用。
- 完成判定＝第 4 节全部清空：零覆盖仓 OV 产出记忆且抽查召回非空、54 候选跑完、分类扩面/结构修复有结论、state 提交决策明确、过程产物清理。

## 本跳状态与判活
- state.json（13:16–13:20）：status=running、repo=太仓物管、idx=11/12、writtenTotal=182、heartbeatAt=2026-12-12T13:16:43.7923469+08:00；monitor `pwsh-b88bcc713c824be9` 持续报 idx=11/12/182，13:20 成本触顶后被请求取消。
- log 前 10 仓全部 exit=0、verify_failed=0：门户 written=20/skipped=24、门户H5 written=14/skipped=2、门户后端 written=8/skipped=45、苏住房C written=20/skipped=103、苏住房G written=20/skipped=64、苏住房后端 written=20/skipped=87、苏住房防汛C端 written=20/skipped=4、太仓G written=20/skipped=71、太仓一网通办H5 written=20/skipped=24、太仓存量房 written=20/skipped=404（13:10:05）；written 合计 182、failed.txt 空。
- 太仓物管 writer PID 26764（13:16:43 起，`--only 太仓物管 --wait`）存活；ov 子进程 31524/27036（13:16:51）、28340/39140（13:17:07）均在做 `ov search dedup_key:bug_fix:47572a40b7539418 --limit 3`；monitor 13:17–13:20 无输出是因 heartbeatAt 仅在仓边界更新，判活健康非卡死。
- 剩 2 仓：太仓物管（跑中）与太仓物管后端（历史上 ov search 常卡死，脚本内 600s timeout + taskkill 守卫）。
- 工具坑：PowerShell 计算属性 `'@{n='cmd';e={$_.CommandLine}'}'` 触发 ParserError「Unexpected token '}'」，改用规范查询形式后恢复。

## 交接与硬边界
- 成本触顶 154k，处于干净步骤边界（monitor 已停、无 build/commit/前端验证门/ask 等待）；按 handoff §5 + AGENTS.md P0 本链无 maxHops，写 hop13 交接文档并排程 hop14（DTSTART 现算现用、本地 +10–20 秒、TZID=Asia/Shanghai）。
- writer 为独立 Start-Process python，会话切换不受影响。

## 待办、坑与禁做
- 盯 batch2 到 BATCH_DONE：读 state.json + log 比对 12 仓 written>0/write_failed=0；writer 死/state 停滞则幂等重跑 `$env:TEMP\mempipe-expand-batch2.ps1`，卡死按 600s taskkill 下一跳补跑，新会话自建 watchdog、勿另起第二个写进程。
- BATCH_DONE 后 ov find 抽查召回：用正文特征词 + 核对 frontmatter source_repo/commit_sha，勿按仓名搜（混 peers/* 精编记忆）、勿读空 uris.txt。
- 续跑其余 54 候选仓（estate-manage/i淮安公版/产品2.0/保障房G/宿迁系/无锡系/昆山系等）：复制 batch2.ps1 改 `$repos` + 新日志名勿覆盖 batch2.*，容器组先 `--dry-run` 过滤 written=0 再正式跑。
- 分类扩面：config.yaml:49-73 仅 4 类（bug_fix/bug_root_cause/config/deploy_env），决策信号只落 decisions；改脚本须重走 plan gate（hop3 plan approved 仅覆盖既有改动）。
- [P2] bug_root_cause 结构损坏修复＝清洗 decision_id（去 /、非 ASCII 段重写）后重走 plan gate 并重跑相关仓；[P3] 跨仓污染（MicroCommunityWeb top 结果全为 zhi2-web-admin，未做仓级过滤）；[P3] extract_state.json 提交决策（tracked 且 dirty、git diff 7724 insertions/4 deletions、hop3–hop12 未提交）；[P3] 过程产物清理（删 `$env:TEMP` 下 batch1/batch2 产物、mempipe-b2-*.out/.err、mempipe-hop6-probe.*、dsh-spill-*，停所有 watchdog job）；勿重做 hop1 盘点、hop3 selftest/dry-run/12 仓批次、hop4 抽查与差额核对、hop6 12 仓 dry-run、hop9 P2 根因定位。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop13交接",
  "source_extraction_id": "2e713d76ae6c4e4aa561ed95c1e3641b",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->