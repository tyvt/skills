# 多仓库记忆提取管道扩仓 batch3
github.com-tyvt-skills 扩仓链 batch3 面向 55 候选仓，用可续跑 runner 先 dry 过滤 written=0 再对 keep 仓正式落库；截至 2026-12-12 15:04 在第38仓淮安涟水存量房V0 的 dry 阶段运行（done-dry=38、done-run=1、writtenTotal=0）。

## Runner 机制
- 脚本 `$env:TEMP\mempipe-expand-batch3.ps1`（62→约90行，Syntax_OK），因原 batch2 模板重启即从头而重写为可续跑版。
- 追加式断点文件（同目录）：`mempipe-expand-batch3.{state.json,log,failed.txt,keep.txt,done-dry.txt,done-run.txt,written.txt}`；out/err 前缀 `mempipe-b3-{d|r}-<idx>`；重启自动跳过已完成仓，勿改断点文件名否则续跑失效。
- 两阶段＝Phase A `--dry-run`（不带 --wait，过滤 written=0）→ Phase B 对 keep 仓 `--wait` 单写进程；每仓 600s taskkill 兜底。
- 改清单＝改 `$repos`（55行）；runner 根目录 `D:\repository\skills`；batch2 已 BATCH_DONE/结案勿查、勿重跑。

## 候选清单与计划
- 55 候选清单（runner 按55，勿信文案54）：estate-manage|estate-manage-v3|i淮安公版|产品2.0|保障房G|兴化物管|园区公共收益|园区物管2.0|城建馆G端|城建馆游客核验|城建馆游客预约|大丰V0|宜兴公共收益|家园区一网通办|宿迁交易平台G|宿迁交易平台移动端|宿迁存量房|宿迁苏服办|建湖G|惠山二期G|惠山二期H5|惠山小程序|惠山物管V1|惠山物管V1后端|扬州存量房|无锡市区G|无锡市区小程序嵌入H5|无锡锡山V2|无锡锡山业主决策H5|昆山G|昆山市民|榆林G|江阴H5|江阴公共收益|泰兴G|泰兴小程序|淮安存量房|淮安涟水存量房V0|淮安物管|物业手持B端|相城G|省协会G|考评子系统G端|考评子系统H5|苏州市区苏服办|苏州市房地产检测V3后端仓库|苏州市房地产监测|苏州市房地产监测V3|苏找房G端|苏找房移动端|通州V0|锡山物管V0|门户|靖江商品房V0|靖江物管。
- chain_id=多仓库记忆提取管道扩仓；hop25 交接、下一跳 hop26；不设 maxHops，终止只看第4节待办清空；第4节 P1＝续跑 batch3，P3＝收尾清理过程产物并停 watchdog job。

## 进度与判活
- 2026-12-12 13:38:29 后台启动 job `pwsh-4024263f28064738`；13:40:58 Phase A【1/55】estate-manage dry written=347 exit=0；【2/55】estate-manage-v3 运行中。
- 2026-12-12 14:41:38 state 与 hop25 末一致：phase=dry、status=running、repo=昆山G、idx=30、total=55、heartbeatAt=2026-12-12T14:33:14.8790855+08:00、writtenTotal=0；done-dry=29 行、done-run=0 行。
- 父 pwsh PID 10472（13:38:29 起，跑 `mempipe-expand-batch3.ps1`）与子 python PID 18572（14:33:14 起，`--only 昆山G --dry-run`）均存活；按存活契约不重跑、不另起写进程，只挂 watchdog 半分钟监听。
- 14:41:38 当前仓 dry 日志 `mempipe-b3-d-30.out` 从 hop25 末 661 行增至 898 行，持续 `[dry-run] ov write` 到 bug_fix（昆山G，issue 17854/17619/17769/17721/17699），属慢路径非挂死；父 python CPU 低但 ov.exe 子进程持续更替时也不要判挂死。
- 2026-12-12 15:03–15:04（TICK 1–2）watchdog 回报：phase=dry、status=running、repo=淮安涟水存量房V0、idx=38/total=55、heartbeatAt=2026-12-12T15:00:13.4721018+08:00、writtenTotal=0，done-dry=38、done-run=1（Phase B 已开始正式落库 1 仓）；父 pwsh 与子 python（`--only 淮安涟水存量房V0 --dry-run`）均存活，助手判为可能慢 dedup 仓并继续守候。
- Phase A dry 约 1–2.5 分/仓（55仓约2h+）；Phase B 对 keep 仓正式落库；长批次须 watchdog 后台+半分钟 state/log 监听，每跳跑一段即交接，无需单跳跑完。

## 约束与坑
- 禁裸跑单仓 `--only <repo> --dry-run --wait`（无 600s taskkill 兜底，逐条 ov dedup 挂死）；必须走 batch runner。
- 批次后台进程可跨会话存活（hop16→hop26 已验证父 pwsh PID 10472 存活）；存活时勿重跑、勿另起并行写进程；若已死再读 state/done 标记后幂等续跑 `pwsh -File $env:TEMP\mempipe-expand-batch3.ps1`。
- heartbeatAt 每仓边界更新、两次边界间静止属正常；`ov search dedup` 卡死判据需父 python CPU 极低但 ov.exe 子进程持续更替且有 `[dry-run] ov write` 产出，批次内 600s taskkill 兜底。
- PowerShell `-like '[dry-run] ov write*'` 报错，用 `-match '^\\[dry-run\\]'`；PowerShell 嵌套 `$()`/`if` 曾触发 ParserError，简化命令；`03:00` 起 python 27560（ov-server）、java 进程属其它会话，勿杀。
- `ov find` 按仓名搜混 peers/* 精编记忆须正文特征词+核对 frontmatter；decision_id 含 `/` 会落畸形目录；勿读 uris.txt（为空）；push 首次 schannel 失败用 `git -c http.version=HTTP/1.1 push origin main`，提交须显式限定单文件，plan 已 24 轮 pass 勿重复送审。

<!-- MEMORY_FIELDS
{
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓batch3",
  "source_extraction_id": "8dba24745f3644f284af2a33b9772380",
  "peer_id": "github.com-tyvt-skills",
  "version": 3,
  "memory_type": "entities"
}
-->