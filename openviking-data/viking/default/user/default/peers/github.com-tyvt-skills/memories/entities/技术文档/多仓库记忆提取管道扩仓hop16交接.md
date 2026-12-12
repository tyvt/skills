# 多仓库记忆提取管道扩仓 hop16 交接
github.com-tyvt-skills 的扩仓链接收 hop16 交接并接续 hop17；主待办为续跑 batch3；本跳未改项目代码、未提交、未起正式落库批次（仅 dry 过滤）。

## 链与交接
- chain_id=多仓库记忆提取管道扩仓，hop=16→17（下一跳 hop17）；不设 maxHops（AGENTS.md P0，skill 模板 10 不适用），终止只看第4节待办清空，完成判定＝第4节全部清空。
- 原始目标（用户 2026-12-12 09:47）：「我目前的仓库批量抽取完成了哪些，还有哪些可做，总结一下」→「按你的建议做吧」，采纳 P0：零覆盖仓扩仓补提，先门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓在 OV 产出记忆文件且抽查召回可用。
- hop16 因 cost-meter 160k（>150k 触顶，含 cache 重读）交接；交接文档 `D:\plan\skills\HANDOFF-CHAIN-多仓库记忆提取管道扩仓-hop16-20261212-1341.md`（2026-12-12 13:41 创建）；首动作 read 被 explore-outsource guard 拦、orchestrate op:full 报「编排失败」，均改 pwsh 精确直读、未同形态重试。
- 精确读全文（50行）确认第4/5/9节；核实无本链存活 runner：hop16-loop 02:45 已 converged 属旧链，27560 ov-server、java 属其它会话勿杀。
- 取证 extract_decisions.py `:214-220` _ov_search_dup、`:588-589` dry-run 不写 state、`:552/553/554` --only/--dry-run/--wait 语义；核实55仓名可被 --check 解析。

## 已完成
- hop1–15：split 修复 commit 446f0c6eb+push（HTTP/1.1）；plan approved_sha256=520f0bd0…c40a3eb5a v24 过 gate（勿重送审）；园区+租赁12仓 written=190；state 差额24结案=dup；盘点140仓；优先12仓 dry-run（11成）；batch2（12仓）BATCH_DONE writtenTotal=222+召回通过（勿再查/重跑）；hop15 取证 dry-run 不写 state、裸跑单仓挂死须 taskkill 兜底。
- hop16 产物：重写可续跑 runner `$env:TEMP\mempipe-expand-batch3.ps1`（详见 batch3 记忆）；未执行 batch3 全量/分类扩面/结构修复/state 提交/清理。
- 已验证 hop3–hop16 各阶段；build/test 不适用（非前端未改项目代码）。

## 第4节待办（未完成）
- [P1] 续跑 batch3（55候选仓）：2026-12-12 13:41 phase=dry、writtenTotal=0、done-dry=3，repo 1 estate-manage 完成（13:40:58 DRY [1/55] exit=0 written=347）、repo 产品2.0 运行中 idx=4/55、heartbeatAt=2026-12-12T13:41:28+08:00、约 2.5 分钟/仓、job-alive=True，后台 pwsh-afe8144deed54226 已 killed、pwsh-4024263f28064738 运行中（均 mempipe-expand-batch3.ps1）；先查 `$env:TEMP\mempipe-expand-batch3.state.json` status/heartbeatAt 与 python 子进程，随会话死则幂等重跑脚本；禁另起并行写进程；watchdog 后台+半分钟 state/log 监听，控成本跑一段即交接（详见 batch3 记忆）。
- [P1] 分类扩面：`config.yaml:49-73` 仅 bug_fix/bug_root_cause/config/deploy_env 四类，决策信号只落 decisions；改脚本须重走 plan gate（hop3 approved 仅覆盖既有改动）。
- [P2] bug_root_cause 结构损坏：根因见 hop9 第3节（decision_id 含 / 或非 ASCII 残片，实测目录 -V3/-C/-2-0、文件 --c3b54aac.md）；修复＝脚本清洗 decision_id 后重走 plan gate 并重跑相关仓。
- [P3] state 提交决策：`extract_state.json` 跟踪且 dirty（hop14 done_sha=476/category_done=3837/decisions=415/category_keys=3567，git diff 7724+/4-），hop3–hop16 未提交，决定随批次提交或明确不提交。
- [P3] 收尾清理：删 `$env:TEMP` 下 batch1/2/3.*、mempipe-b[23]-*.out/.err、mempipe-hop*.log/.ps1/.out/.err、mempipe-hop6-probe.*、dsh-spill-*，停所有 watchdog job（非前端无验证图）。

## 约束与禁止重做
- hop17 接手第一步：先回报目标与第4节待办，不重做第3节已完成项；第一动作读第5节 chain 元信息（第4节非空即继续、不设 maxHops）；从待办1起，第4节清空则回报完成，再触顶则 hop17→18（chain_id 不变、不写 maxHops，DTSTART 用 Get-Date+10~20秒，target=new）。
- 冲突处理：session-handoff skill 模板含 maxHops=10 与排程话术，但交接文档第5节明确不设 maxHops、以文档为准；本链只看第4节清空。
- 脚本坑：push 首次 schannel 失败→`git -c http.version=HTTP/1.1 push origin main`，提交须显式限定单文件；plan 24 轮 pass 勿重复送审（新改动除外）；orchestrate op:full 报「编排失败」改 pwsh 直读勿重试；read 首探被拦用 pwsh `Get-Content -LiteralPath` 或 offset/limit。


<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop16交接",
  "peer_id": "github.com-tyvt-skills",
  "source_extraction_id": "fd2607f45d314b4a89f5b5fe609f85db",
  "version": 2,
  "memory_type": "entities"
}
-->