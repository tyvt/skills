# 多仓库记忆提取管道扩仓 hop15 交接
github.com-tyvt-skills 的扩仓链于 2026-12-12 接续 hop14 交接进入 hop15，读完交接文档与 batch2 模板后，单仓 dry-run 命中 ov dedup 卡死坑，强杀卡死进程后转入诊断，尚未构建 54 仓 runner、未改项目代码、未起新写进程。

## 链元信息与待办
- chain_id=多仓库记忆提取管道扩仓，hop=15（由 hop14 交接文档接续，下一跳 hop16）；不设 maxHops，终止只看第 4 节待办清空。
- 原始目标（交接文档记用户 2026-12-12 09:47）：「我目前的仓库批量抽取完成了哪些，还有哪些可做，总结一下」→「按你的建议做吧」采纳 P0：对零覆盖仓扩仓补提，先门户/苏住房/园区/太仓系，复用现成命令、单写进程、每批抽查；验收＝零覆盖仓在 OV 产出记忆文件且抽查召回可用。
- 待办：[P1] 续跑 54 候选仓（复制 batch2.ps1 改 repos+新日志名、先 dry-run 过滤 written=0、单写进程正式跑、watchdog+半分钟监听）；[P1] 分类扩面（config.yaml:49-73 仅 4 类 bug_fix/bug_root_cause/config/deploy_env，须重走 plan gate）。
- 其余待办：[P2] bug_root_cause 结构损坏修 decision_id 清洗（去 /、非 ASCII 段重写）后重走 plan gate 重跑相关仓；[P3] state 提交决策；[P3] 过程产物清理。
- 勿重做 hop1–14；batch2（12 仓）已 BATCH_DONE、writtenTotal=222、召回抽查已通过，不再查状态或重跑；plan 已 24 轮 pass（approved_sha256=520f0bd0…c40a3eb5a v24）勿重复送审（新改动除外）。

## batch2 模板与单仓 dry-run
- batch2.ps1（$env:TEMP，62 行）结构：Set-State 心跳、$repos 12 仓、Start-Process python --only <repo> --wait、600s Wait-Process + taskkill、state/log/failed/uris 四文件、单写进程；太仓物管后端置最后（曾 ov search 卡死）。
- 按第 9 节在正式批量前做单仓 dry-run 确认命令与 XML 解析口径；裸跑 >90s 转后台 job pwsh-a54846c937fc45f6，命中已知坑 ov dedup 卡死（父 python CPU 0.38 极低、ov 子进程挂起），裸跑无 600s taskkill 保护。

## 进程处置与诊断
- 查进程时 PowerShell 计算属性 '@{n=...;e={...}}' 触发 ParserError「Unexpected token '}'」（可能是 ConstrainedLanguage 限制），改简单圆括号格式恢复。
- 进程快照：ov 11252/13572（13:29:45）、python 11624（13:28:04）/20872（13:29:45）属本跳卡死进程；python 27560（3:00:13 起、CPU 3851）属其它会话，不动。
- 强杀 11624 及 ov 子进程 11252/13572（随 job pwsh-a54846c937fc45f6 终止），exit 1 是 taskkill 对已消失进程报错、符合预期。
- 结论：构建 54 仓 runner 前须先搞清单仓 dry-run 为何挂 ov，否则 54 仓会集体卡 600s 不可行；转入并行诊断脚本 dedup 逻辑 + OV 服务健康，结果未出、本会话在此中断。


<!-- MEMORY_FIELDS
{
  "peer_id": "github.com-tyvt-skills",
  "category": "技术文档",
  "name": "多仓库记忆提取管道扩仓hop15交接",
  "source_extraction_id": "4e0c8fcb1e464e878a297e1723240a8b",
  "version": 1,
  "memory_type": "entities"
}
-->